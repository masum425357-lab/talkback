package com.google.android.accessibility.talkback;

import android.accessibilityservice.AccessibilityService;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityEvent;

/** Captures physical phone keys without using TalkBackService key handling. */
public class MasumKeyFilterService extends AccessibilityService {
  private static final String TAG = "MasumKeyFilter";
  private static final String PREFS_NAME = "phone_button_shortcuts";
  private static final String ENABLED_KEY = "phone_button_shortcuts_enabled";
  private static final String[] ACTION_KEYS = {
    "phone_button_next",
    "phone_button_previous",
    "phone_button_scroll_down",
    "phone_button_scroll_forward",
    "phone_button_activate",
    "phone_button_suspend_resume"
  };

  private int handledKeyCode = KeyEvent.KEYCODE_UNKNOWN;

  @Override
  public void onAccessibilityEvent(AccessibilityEvent event) {}

  @Override
  public void onInterrupt() {}

  @Override
  protected boolean onKeyEvent(KeyEvent event) {
    int keyCode = event.getKeyCode();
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
      if (prefs.getInt(actionKey, KeyEvent.KEYCODE_UNKNOWN) == keyCode) {
        boolean handled = screenReader.performExternalShortcut(actionKey);
        if (handled) {
          handledKeyCode = keyCode;
          Log.d(TAG, "Handled " + actionKey + " for " + KeyEvent.keyCodeToString(keyCode));
          return true;
        }
        Log.w(TAG, "Could not perform " + actionKey);
        return false;
      }
    }
    return false;
  }
}
