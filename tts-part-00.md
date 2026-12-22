/*
 * Copyright (C) 2015 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of
 * the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations under
 * the License.
 */

package com.google.android.accessibility.utils.output;

import static android.speech.tts.TextToSpeech.LANG_AVAILABLE;
import static android.speech.tts.TextToSpeech.LANG_COUNTRY_AVAILABLE;
import static android.speech.tts.TextToSpeech.LANG_COUNTRY_VAR_AVAILABLE;
import static android.speech.tts.TextToSpeech.QUEUE_ADD;
import static androidx.core.content.ContextCompat.RECEIVER_EXPORTED;
import static com.google.android.accessibility.utils.output.SpeechCacheManager.CACHE_UTTERANCE_ID_PREFIX;
import static java.util.Locale.forLanguageTag;

import android.content.ComponentCallbacks;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.PowerManager.WakeLock;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings.Secure;
import android.speech.tts.TextToSpeech;
import android.speech.tts.TextToSpeech.Engine;
import android.speech.tts.TextToSpeech.OnInitListener;
import android.speech.tts.UtteranceProgressListener;
import android.speech.tts.Voice;
import android.telephony.TelephonyManager;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.LocaleSpan;
import android.text.style.TtsSpan;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.core.content.ContextCompat;
import com.google.android.accessibility.utils.BuildVersionUtils;
import com.google.android.accessibility.utils.Logger;
import com.google.android.accessibility.utils.Performance;
import com.google.android.accessibility.utils.Performance.ChangeLocaleAction;
import com.google.android.accessibility.utils.Performance.EventId;
import com.google.android.accessibility.utils.SpannableUtils.IdentifierSpan;
import com.google.android.accessibility.utils.WeakReferenceHandler;
import com.google.android.accessibility.utils.broadcast.SameThreadBroadcastReceiver;
import com.google.android.accessibility.utils.compat.provider.SettingsCompatUtils.SecureCompatUtils;
import com.google.android.accessibility.utils.compat.speech.tts.TextToSpeechCompatUtils;
import com.google.android.accessibility.utils.output.SpeechCacheManager.LoadSpeechResultNotifier;
import com.google.android.accessibility.utils.output.SpeechCachePlayer.PlaybackStateListener;
import com.google.android.accessibility.utils.output.SpeechCachePlayer.SpeechInfo;
import com.google.android.libraries.accessibility.utils.log.LogUtils;
import com.google.auto.value.AutoValue;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import org.checkerframework.checker.nullness.qual.Nullable;

/**
 * Wrapper for {@link TextToSpeech} that handles fail-over when a specific engine does not work.
 *
 * <p>Does <strong>NOT</strong> implement queuing! Every call to {@link #speak} flushes the global
 * speech queue.
 *
 * <p>This wrapper handles the following:
 *
 * <ul>
 *   <li>Fail-over from a failing TTS to a working one
 *   <li>Splitting utterances into &lt;4k character chunks
 *   <li>Switching to the system TTS when media is unmounted
 *   <li>Utterance-specific pitch and rate changes
 *   <li>Pitch and rate changes relative to the user preference
 * </ul>
 */
@SuppressWarnings("deprecation")
public class FailoverTextToSpeech {
  private static final String TAG = "FailoverTextToSpeech";

  /** The package name for the Google TTS engine. */
  private static final String PACKAGE_GOOGLE_TTS = "com.google.android.tts";

  /** Number of times a TTS engine can fail before switching. */
  private static final int MAX_TTS_FAILURES = 3;

  /** Maximum number of TTS error messages to print to the log. */
  private static final int MAX_LOG_MESSAGES = 10;

  public static final String AGGRESSIVE_CHUNK = "AggressiveChunk";

  public static final int VALUE_ON = 1;

  // Some apps have their own rate setting and send the absolute rate
  // Others have rate increase/decrease controls and just send the multiplier
  public static final String RATE_PARAMETER_TYPE = "RateParameterType";
  public static final int MULTIPLIER = 0; // This is the default
  public static final int ABSOLUTE = 1;

  /**
   * Ensure the consecutive manipulation is thread safe. For example, to synthesize file with give
   * locale, we need to invoke {@link TextToSpeech#setLanguage(Locale)} and {@link
   * TextToSpeech#synthesizeToFile(CharSequence, Bundle, File, String)}.
   */
  private final Object ttsLock = new Object();

  /** Removes the speech from the speech cache with the given {@link SpeechInfo}. */
  void removeSpeech(SpeechInfo speechInfo) {
    if (speechCacheManager != null) {
      speechCacheManager.removeSpeech(speechInfo);
    }
  }

  /** Clears the entire in-memory speech cache. */
  void cleanCache() {
    if (speechCacheManager != null) {
      speechCacheManager.cleanCache();
    }
  }

  /**
   * Sets the voice for the TTS engine.
   *
   * @param voice The voice to set.
   */
  public void setVoice(Voice voice) {
    if (isReady()) {
      synchronized (ttsLock) {
        tts.setVoice(voice);
      }
    }
  }

  public long getCacheSizeMb() {
    if (speechCacheManager != null) {
      return speechCacheManager.getCacheSizeMb();
    }
    return -1;
  }

  /** Class defining constants used for describing speech parameters. */
  public static final class SpeechParam {
    /** Float parameter for controlling speech volume. Range is {0 ... 2}. */
    public static final String VOLUME = Engine.KEY_PARAM_VOLUME;

    /** Float parameter for controlling speech rate. Range is {0 ... 2}. */
    public static final String RATE = "rate";

    /** Float parameter for controlling speech pitch. Range is {0 ... 2}. */
    public static final String PITCH = "pitch";

    public static final String FALLBACK_LOCALE =
        "com.google.android.tts:EnableEnUsVoiceSelectionFallback";

    private SpeechParam() {}
  }

  /**
   * Constant to flush speech globally. The constant corresponds to the non-public API {@link
   * TextToSpeech#QUEUE_DESTROY}. To avoid a bug, we always need to use {@link
   * TextToSpeech#QUEUE_FLUSH} before using {@link #SPEECH_FLUSH_ALL} -- on Android version M only.
   */
  static final int SPEECH_FLUSH_ALL = 2;

  /**
   * What fraction of the volume seekbar corresponds to a doubling of audio volume.
   *
   * <p>During a phone call, TalkBack speech is redirected from STREAM_MUSIC to STREAM_VOICE_CALL,
   * causing an unexpected change in TalkBack speech volume. During a phone call, we reduce the
   * TalkBack speech volume based on the volume difference between STREAM_MUSIC and
   * STREAM_VOICE_CALL. VOLUME_FRAC_PER_DOUBLING controls the amount of volume reduction per
