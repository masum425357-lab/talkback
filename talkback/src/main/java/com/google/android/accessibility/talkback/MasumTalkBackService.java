package com.google.android.accessibility.talkback;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.SharedPreferences;
import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.Nullable;
import androidx.preference.PreferenceManager;

/** TalkBack service with physical phone-button shortcuts. */
public class MasumTalkBackService extends TalkBackService {
  private static final String PREFS = "com.google.android.accessibility.talkback_preferences";
  private static final String ENABLED_KEY = "phone_button_shortcuts_enabled";
  private static final String[] ACTION_KEYS = {
    "phone_button_next",
    "phone_button_previous",
    "phone_button_scroll_down",
    "phone_button_scroll_forward",
    "phone_button_activate",
    "phone_button_suspend_resume"
  };

  private boolean suspended;
  private int handledKeyCode = KeyEvent.KEYCODE_UNKNOWN;

  @Override
  protected boolean onKeyEventInternal(KeyEvent event) {
    if (handlePhoneButton(event)) {
      return true;
    }
    return super.onKeyEventInternal(event);
  }

  @Override
  public void onAccessibilityEvent(AccessibilityEvent event) {
    if (suspended) {
      return;
    }
    super.onAccessibilityEvent(event);
  }

  private boolean handlePhoneButton(KeyEvent event) {
    int keyCode = event.getKeyCode();
    if (event.getAction() == KeyEvent.ACTION_UP && keyCode == handledKeyCode) {
      handledKeyCode = KeyEvent.KEYCODE_UNKNOWN;
      return true;
    }
    if (event.getAction() != KeyEvent.ACTION_DOWN || event.getRepeatCount() != 0) {
      return false;
    }

    SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
    if (!prefs.getBoolean(ENABLED_KEY, false)) {
      return false;
    }

    for (String actionKey : ACTION_KEYS) {
      if (prefs.getInt(actionKey, KeyEvent.KEYCODE_UNKNOWN) == keyCode) {
        if (performShortcut(actionKey)) {
          handledKeyCode = keyCode;
          return true;
        }
        return false;
      }
    }
    return false;
  }

  private boolean performShortcut(String actionKey) {
    switch (actionKey) {
      case "phone_button_next":
        return moveAccessibilityFocus(View.FOCUS_FORWARD);
      case "phone_button_previous":
        return moveAccessibilityFocus(View.FOCUS_BACKWARD);
      case "phone_button_scroll_down":
      case "phone_button_scroll_forward":
        return scrollForward();
      case "phone_button_activate":
        return activateFocusedItem();
      case "phone_button_suspend_resume":
        toggleSuspend();
        return true;
      default:
        return false;
    }
  }

  private boolean moveAccessibilityFocus(int direction) {
    AccessibilityNodeInfo root = getRootInActiveWindow();
    if (root == null) {
      return false;
    }
    AccessibilityNodeInfo current = root.findFocus(AccessibilityNodeInfo.FOCUS_ACCESSIBILITY);
    AccessibilityNodeInfo target = (current != null ? current : root).focusSearch(direction);
    return target != null && target.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
  }

  private boolean scrollForward() {
    AccessibilityNodeInfo root = getRootInActiveWindow();
    if (root == null) {
      return false;
    }
    @Nullable AccessibilityNodeInfo node = root.findFocus(AccessibilityNodeInfo.FOCUS_ACCESSIBILITY);
    if (node == null) {
      node = root;
    }
    while (node != null && !node.isScrollable()) {
      node = node.getParent();
    }
    return node != null && node.performAction(AccessibilityNodeInfo.ACTION_SCROLL_FORWARD);
  }

  private boolean activateFocusedItem() {
    AccessibilityNodeInfo root = getRootInActiveWindow();
    if (root == null) {
      return false;
    }
    AccessibilityNodeInfo focused = root.findFocus(AccessibilityNodeInfo.FOCUS_ACCESSIBILITY);
    return focused != null && focused.performAction(AccessibilityNodeInfo.ACTION_CLICK);
  }

  private void toggleSuspend() {
    suspended = !suspended;
    setTouchExplorationEnabled(!suspended);
  }

  private void setTouchExplorationEnabled(boolean enabled) {
    AccessibilityServiceInfo info = getServiceInfo();
    if (info == null) {
      return;
    }
    if (enabled) {
      info.flags |= AccessibilityServiceInfo.FLAG_REQUEST_TOUCH_EXPLORATION_MODE;
    } else {
      info.flags &= ~AccessibilityServiceInfo.FLAG_REQUEST_TOUCH_EXPLORATION_MODE;
    }
    setServiceInfo(info);
  }
}
