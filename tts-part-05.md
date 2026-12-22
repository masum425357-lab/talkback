    tts = tempTts;
    tts.setOnUtteranceProgressListener(utteranceProgressCallback);

    if (tempTtsEngine == null) {
      ttsEngine = TextToSpeechCompatUtils.getCurrentEngine(tts);
    } else {
      ttsEngine = tempTtsEngine;
    }

    updateDefaultLocale();

    tts.setAudioAttributes(
        new AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_ASSISTANCE_ACCESSIBILITY)
            .setFlags(AudioAttributes.FLAG_LOW_LATENCY)
            .build());

    LogUtils.i(TAG, "Switched to TTS engine: %s", tempTtsEngine);

    for (FailoverTtsListener mListener : listeners) {
      mListener.onTtsInitialized(isSwitchingEngines, tempTtsEngine);
    }
  }

  /**
   * Adds a speech to the speech cache.
   *
   * @param text the text to be spoken
   * @param pitch the pitch of the utterance
   * @param rate the speech rate of the utterance
   * @param resultNotifier the callback to notify whether the speech cache is loaded or failed.
   * @param eventId the event id triggering this action, used for logging
   */
  void addSpeech(
      CharSequence text,
      LoadSpeechResultNotifier resultNotifier,
      float pitch,
      float rate,
      @Nullable EventId eventId) {
    if (!isReady()) {
      LogUtils.e(TAG, "addSpeech TTS is not ready: text=" + text);
      resultNotifier.onFinished(
          new SpeechInfo(text, /* utteranceId= */ null, /* locale= */ null, pitch, rate), false);
      return;
    }
    if (speechCacheManager == null) {
      return;
    }
    Locale locale = null;
    if (text instanceof Spannable spannable) {
      TtsSpan[] ttsSpans = spannable.getSpans(0, text.length(), TtsSpan.class);
      if (ttsSpans.length > 0) {
        resultNotifier.onFinished(null, false);
        return;
      }
      LocaleSpan[] spans = spannable.getSpans(0, text.length(), LocaleSpan.class);
      if (spans.length > 1) {
        return;
      }
      if (spans.length == 1) {
        locale = spans[0].getLocale();
      }
    }
    if (locale == null) {
      locale = getUsedLocale();
    }

    Bundle bundle = new Bundle();
    float effectiveRate = rate * defaultRate;
    float effectivePitch = pitch * defaultPitch;
    bundle.putInt(FailoverTextToSpeech.SpeechParam.PITCH, (int) (effectivePitch * 100));
    bundle.putInt(FailoverTextToSpeech.SpeechParam.RATE, (int) (effectiveRate * 100));
    bundle.putFloat(FailoverTextToSpeech.SpeechParam.VOLUME, 1.0f);
    speechCacheManager.addSpeechCache(this, text, locale, resultNotifier, bundle, ttsEngine);
  }

  /**
   * Method that's called by TTS whenever an utterance starts.
   *
   * @param utteranceId The utteranceId from the onUtteranceStarted callback - we expect this to
   *     consist of UTTERANCE_ID_PREFIX followed by the utterance index.
   * @param delay The time in milliseconds elapsed between {@link
   *     UtteranceProgressListener#onStart(String)} invoked and the callback dispatched by {@link
   *     SpeechHandler}.
   */
  private void handleUtteranceStarted(String utteranceId, long delay) {
    for (FailoverTtsListener mListener : listeners) {
      mListener.onUtteranceStarted(utteranceId, delay);
    }
  }

  /**
   * Method that's called by TTS to update the range of utterance being spoken.
   *
   * @param utteranceId The utteranceId from the onUtteranceStarted callback - we expect this to
   *     consist of UTTERANCE_ID_PREFIX followed by the utterance index.
   * @param start The start index of the range in the utterance text.
   * @param end The end index of the range in the utterance text.
   */
  private void handleUtteranceRangeStarted(String utteranceId, int start, int end) {
    for (FailoverTtsListener mListener : listeners) {
      mListener.onUtteranceRangeStarted(utteranceId, start, end);
    }
  }

  /**
   * Method that's called by TTS whenever an utterance is completed. Do common tasks and execute any
   * UtteranceCompleteActions associate with this utterance index (or an earlier index, in case one
   * was accidentally dropped).
   *
   * @param utteranceId The utteranceId from the onUtteranceCompleted callback - we expect this to
   *     consist of UTTERANCE_ID_PREFIX followed by the utterance index.
   * @param success {@code true} if the utterance was spoken successfully.
   */
  private void handleUtteranceCompleted(String utteranceId, boolean success) {
    if (success) {
      ttsFailures = 0;
    }
    allowDeviceSleep(utteranceId);
    for (FailoverTtsListener mListener : listeners) {
      mListener.onUtteranceCompleted(utteranceId, success);
    }
  }

  /**
   * Handles media state changes.
   *
   * @param action The current media state.
   */
  private void handleMediaStateChanged(String action) {
    if (Intent.ACTION_MEDIA_UNMOUNTED.equals(action)) {
      if (!TextUtils.equals(systemTtsEngine, ttsEngine)) {
        // Temporarily switch to the system TTS engine.
        LogUtils.v(TAG, "Saw media unmount");
        setTtsEngine(systemTtsEngine, true);
      }
    }

    if (Intent.ACTION_MEDIA_MOUNTED.equals(action)) {
      if (!TextUtils.equals(defaultTtsEngine, ttsEngine)) {
        // Try to switch back to the default engine.
        LogUtils.v(TAG, "Saw media mount");
        setTtsEngine(defaultTtsEngine, true);
      }
    }
  }

  public void updateDefaultEngine() {
    final ContentResolver resolver = context.getContentResolver();

    // Always refresh the list of available engines, since the user may have
    // installed a new TTS and then switched to it.
    installedTtsEngines.clear();
    systemTtsEngine =
        TextToSpeechUtils.reloadInstalledTtsEngines(
            context.getPackageManager(), installedTtsEngines);

    // This may be null if the user hasn't specified an engine.
    defaultTtsEngine = Secure.getString(resolver, Secure.TTS_DEFAULT_SYNTH);

    // Switch engines when the system default changes and it's not the current engine.
    if (ttsEngine == null || !ttsEngine.equals(defaultTtsEngine)) {
      if (installedTtsEngines.contains(defaultTtsEngine)) {
        // Can load the default engine.
        setTtsEngine(defaultTtsEngine, true);
      } else if (!installedTtsEngines.isEmpty()) {
        // We'll take whatever TTS we can get.
        setTtsEngine(installedTtsEngines.getFirst(), true);
      }
    }
  }

  /**
   * Loads the default pitch adjustment from {@link Secure#TTS_DEFAULT_PITCH}. This will take effect
   * during the next call to {@link #trySpeak}.
   */
  private void updateDefaultPitch() {
    defaultPitch = (Secure.getInt(resolver, Secure.TTS_DEFAULT_PITCH, 100) / 100.0f);
    for (FailoverTtsListener listener : listeners) {
      listener.onDefaultPitchChanged(defaultPitch);
    }
  }

  /**
   * Loads the default rate adjustment from {@link Secure#TTS_DEFAULT_RATE}. This will take effect
   * during the next call to {@link #trySpeak}.
   */
  private void updateDefaultRate() {
    defaultRate = (Secure.getInt(resolver, Secure.TTS_DEFAULT_RATE, 100) / 100.0f);
    for (FailoverTtsListener listener : listeners) {
      listener.onDefaultRateChanged(defaultRate);
    }
  }

  /** Preferred locale for fallback language. */
  private static final Locale PREFERRED_FALLBACK_LOCALE = Locale.US;

  /** The system's default locale. */
  private Locale mSystemLocale = Locale.getDefault();

