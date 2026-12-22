package com.google.android.accessibility.talkback;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.Nullable;

/** Screen-reader service exposing actions used by Masum Key Shortcuts. */
public class MasumTalkBackService extends TalkBackService {
  private static final String TAG = "MasumPhoneButtons";

  private static volatile MasumTalkBackService instance;

  private boolean suspended;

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
  }

  @Override
  public void onAccessibilityEvent(AccessibilityEvent event) {
    if (suspended) {
      return;
    }
    super.onAccessibilityEvent(event);
  }

  private boolean performShortcut(String actionKey) {
    switch (actionKey) {
      case "phone_button_next":
        return moveAccessibilityFocus(View.FOCUS_FORWARD);
      case "phone_button_previous":
        return moveAccessibilityFocus(View.FOCUS_BACKWARD);
      case "phone_button_scroll_down":
        return scrollBackward();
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
    return scroll(AccessibilityNodeInfo.ACTION_SCROLL_FORWARD);
  }

  private boolean scrollBackward() {
    return scroll(AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD);
  }

  private boolean scroll(int scrollAction) {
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
    return node.performAction(scrollAction);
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
