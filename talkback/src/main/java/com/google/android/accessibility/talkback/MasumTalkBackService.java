package com.google.android.accessibility.talkback;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.Nullable;
import com.google.android.accessibility.talkback.keyboard.KeyComboManager;
import com.google.android.accessibility.utils.ServiceKeyEventListener;
import java.lang.reflect.Field;

/** TalkBack service with physical phone-button shortcuts. */
public class MasumTalkBackService extends TalkBackService {
  private static final String TAG = "MasumPhoneButtons";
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

  private static volatile MasumTalkBackService instance;

  private boolean suspended;
  private int handledKeyCode = KeyEvent.KEYCODE_UNKNOWN;
  private boolean keyDelegateRegistered;

  private final ServiceKeyEventListener phoneKeyDelegate =
      (event, eventId) -> handlePhoneButton(event);

  public static MasumTalkBackService getInstance() {
    return instance;
  }

  public boolean performExternalShortcut(String actionKey) {
    return performShortcut(actionKey);
  }

  @Override
  public void onServiceConnected() {
    super.onServiceConnected();
    instance = this;
    registerPhoneButtonDelegate();
  }

  @Override
  protected boolean onKeyEventInternal(KeyEvent event) {
    Log.d(
        TAG,
        "onKeyEventInternal: "
            + KeyEvent.keyCodeToString(event.getKeyCode())
            + " action="
            + event.getAction());
    if (!keyDelegateRegistered) {
      registerPhoneButtonDelegate();
    }
    try {
      if (handlePhoneButton(event)) {
        return true;
      }
    } catch (RuntimeException error) {
      Log.e(
          TAG,
          "Phone button shortcut failed for keyCode=" + event.getKeyCode(),
          error);
    }
    return super.onKeyEventInternal(event);
  }

  private void registerPhoneButtonDelegate() {
    try {
      for (Field field : TalkBackService.class.getDeclaredFields()) {
        if (KeyComboManager.class.isAssignableFrom(field.getType())) {
          field.setAccessible(true);
          KeyComboManager manager = (KeyComboManager) field.get(this);
          if (manager != null) {
            manager.setKeyEventDelegate(phoneKeyDelegate);
            keyDelegateRegistered = true;
            Log.i(TAG, "Phone button key delegate registered");
            return;
          }
        }
      }
      Log.w(TAG, "KeyComboManager unavailable; using fallback key handling");
    } catch (ReflectiveOperationException | RuntimeException error) {
      Log.e(TAG, "Could not register phone button key delegate", error);
    }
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

    SharedPreferences prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    if (!prefs.getBoolean(ENABLED_KEY, false)) {
      Log.d(TAG, "Phone button shortcuts disabled");
      return false;
    }

    Log.d(TAG, "Key down: " + KeyEvent.keyCodeToString(keyCode));
    for (String actionKey : ACTION_KEYS) {
      if (prefs.getInt(actionKey, KeyEvent.KEYCODE_UNKNOWN) == keyCode) {
        boolean handled = performShortcut(actionKey);
        if (handled) {
          handledKeyCode = keyCode;
          Log.d(TAG, "Handled " + actionKey + " for keyCode=" + keyCode);
          return true;
        }
        Log.w(TAG, "Could not perform " + actionKey + " for keyCode=" + keyCode);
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
        Log.w(TAG, "Unknown action: " + actionKey);
        return false;
    }
  }

  private boolean moveAccessibilityFocus(int direction) {
    AccessibilityNodeInfo root = getRootInActiveWindow();
    if (root == null) {
      Log.w(TAG, "No active window for focus movement");
      return false;
    }
    AccessibilityNodeInfo current = root.findFocus(AccessibilityNodeInfo.FOCUS_ACCESSIBILITY);
    AccessibilityNodeInfo target = (current != null ? current : root).focusSearch(direction);
    if (target == null) {
      Log.w(TAG, "No focus target in direction " + direction);
      return false;
    }
    return target.performAction(AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS);
  }

  private boolean scrollForward() {
    AccessibilityNodeInfo root = getRootInActiveWindow();
    if (root == null) {
      Log.w(TAG, "No active window for scrolling");
      return false;
    }
    @Nullable AccessibilityNodeInfo node = root.findFocus(AccessibilityNodeInfo.FOCUS_ACCESSIBILITY);
    if (node == null) {
      node = root;
    }
    while (node != null && !node.isScrollable()) {
      node = node.getParent();
    }
    if (node == null) {
      Log.w(TAG, "No scrollable container found");
      return false;
    }
    return node.performAction(AccessibilityNodeInfo.ACTION_SCROLL_FORWARD);
  }

  private boolean activateFocusedItem() {
    AccessibilityNodeInfo root = getRootInActiveWindow();
    if (root == null) {
      Log.w(TAG, "No active window for activation");
      return false;
    }
    AccessibilityNodeInfo focused = root.findFocus(AccessibilityNodeInfo.FOCUS_ACCESSIBILITY);
    if (focused == null) {
      Log.w(TAG, "No accessibility-focused item to activate");
      return false;
    }
    return focused.performAction(AccessibilityNodeInfo.ACTION_CLICK);
  }

  private void toggleSuspend() {
    suspended = !suspended;
    setTouchExplorationEnabled(!suspended);
    Log.i(TAG, suspended ? "Screen reader suspended" : "Screen reader resumed");
  }

  private void setTouchExplorationEnabled(boolean enabled) {
    AccessibilityServiceInfo info = getServiceInfo();
    if (info == null) {
      Log.w(TAG, "Service info unavailable; touch exploration not changed");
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
