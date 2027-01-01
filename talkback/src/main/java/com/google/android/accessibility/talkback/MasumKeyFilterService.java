package com.google.android.accessibility.talkback;

import android.accessibilityservice.AccessibilityService;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityEvent;

/** Captures physical phone keys without using TalkBackService key handling. */
public class MasumKeyFilterService extends AccessibilityService {
  private static final String TAG = "MasumKeyFilter";
  private static final String PREFS_NAME = "phone_button_shortcuts";
  private static final String ENABLED_KEY = "phone_button_shortcuts_enabled";
  private static final String TOGGLE_KEY = "phone_button_suspend_resume";
  private static final long HOLD_DURATION_MS = 800L;
  private static final String[] ACTION_KEYS = {
    "phone_button_next",
    "phone_button_previous",
    "phone_button_scroll_down",
    "phone_button_scroll_forward",
    "phone_button_activate",
    TOGGLE_KEY
  };

  private final Handler handler = new Handler(Looper.getMainLooper());
  private int handledKeyCode = KeyEvent.KEYCODE_UNKNOWN;
  private int holdKeyCode = KeyEvent.KEYCODE_UNKNOWN;
  private int holdDeviceId;
  private final Runnable toggleReader = this::toggleReaderIfStillMapped;

  @Override
  public void onAccessibilityEvent(AccessibilityEvent event) {}

  @Override
  public void onInterrupt() {
    cancelHold();
  }

  @Override
  public void onDestroy() {
    cancelHold();
    super.onDestroy();
  }

  private void cancelHold() {
    handler.removeCallbacks(toggleReader);
    holdKeyCode = KeyEvent.KEYCODE_UNKNOWN;
  }

  private void toggleReaderIfStillMapped() {
    SharedPreferences prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    if (holdKeyCode == KeyEvent.KEYCODE_UNKNOWN
        || !prefs.getBoolean(ENABLED_KEY, false)
        || prefs.getInt(TOGGLE_KEY, KeyEvent.KEYCODE_UNKNOWN) != holdKeyCode) {
      return;
    }
    MasumTalkBackService screenReader = MasumTalkBackService.getInstance();
    if (screenReader != null) {
      screenReader.performExternalShortcut(TOGGLE_KEY);
    }
  }

  @Override
  protected boolean onKeyEvent(KeyEvent event) {
    int keyCode = event.getKeyCode();
    if (keyCode == KeyEvent.KEYCODE_UNKNOWN) {
      return false;
    }
    if (keyCode == holdKeyCode && event.getDeviceId() == holdDeviceId) {
      if (event.getAction() == KeyEvent.ACTION_UP) {
        cancelHold();
        return false;
      }
      if (event.getAction() == KeyEvent.ACTION_DOWN) {
        return false;
      }
    }
    if (event.getAction() == KeyEvent.ACTION_UP && keyCode == handledKeyCode) {
      handledKeyCode = KeyEvent.KEYCODE_UNKNOWN;
      return true;
    }
    if (event.getAction() != KeyEvent.ACTION_DOWN || event.getRepeatCount() != 0) {
      return false;
    }

    SharedPreferences prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    if (!prefs.getBoolean(ENABLED_KEY, false)) {
      return false;
    }

    MasumTalkBackService screenReader = MasumTalkBackService.getInstance();
    if (screenReader == null) {
      Log.d(TAG, "Screen reader service is not connected");
      return false;
    }

    for (String actionKey : ACTION_KEYS) {
      if (prefs.getInt(actionKey, KeyEvent.KEYCODE_UNKNOWN) != keyCode) {
        continue;
      }
      if (TOGGLE_KEY.equals(actionKey)) {
        handler.removeCallbacks(toggleReader);
        holdKeyCode = keyCode;
        holdDeviceId = event.getDeviceId();
        handler.postDelayed(toggleReader, HOLD_DURATION_MS);
        return false;
      }
      if (screenReader.performExternalShortcut(actionKey)) {
        handledKeyCode = keyCode;
        Log.d(TAG, "Handled " + actionKey + " for " + KeyEvent.keyCodeToString(keyCode));
        return true;
      }
      Log.w(TAG, "Could not perform " + actionKey);
      return false;
    }
    return false;
  }
}
