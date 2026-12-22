package com.google.android.accessibility.talkback.preference.base;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.preference.Preference;
import com.google.android.accessibility.talkback.R;

/**
 * DEPRECATED: old Phone button shortcuts screen kept only as a deletion reminder.
 *
 * <p>It is no longer linked from Settings. The replacement is MasumKeyShortcutsFragment. Delete
 * this class and res/xml/phone_button_shortcuts_preferences.xml once the new six-key screen has
 * been verified on a phone. Do not delete the shared preference file: the new service still reads
 * the saved key codes from "phone_button_shortcuts".
 */
@Deprecated
public class PhoneButtonShortcutsFragment extends TalkbackBaseFragment {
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

  public PhoneButtonShortcutsFragment() {
    super(R.xml.phone_button_shortcuts_preferences);
  }

  @Override
  public CharSequence getTitle() {
    return "Phone button shortcuts (deprecated)";
  }

  @Override
  public void onCreatePreferences(@Nullable Bundle savedInstanceState, @Nullable String rootKey) {
    getPreferenceManager().setSharedPreferencesName(PREFS_NAME);
    getPreferenceManager().setSharedPreferencesMode(Context.MODE_PRIVATE);
    super.onCreatePreferences(savedInstanceState, rootKey);
    for (String actionKey : ACTION_KEYS) {
      Preference preference = findPreference(actionKey);
      if (preference != null) {
        preference.setSummary(assignedSummary(actionKey));
        preference.setOnPreferenceClickListener(
            p -> {
              showCaptureDialog(actionKey);
              return true;
            });
      }
    }
  }

  private String assignedSummary(String actionKey) {
    int keyCode = prefs().getInt(actionKey, KeyEvent.KEYCODE_UNKNOWN);
    return keyCode == KeyEvent.KEYCODE_UNKNOWN
        ? "Not assigned"
        : "Assigned to " + KeyEvent.keyCodeToString(keyCode);
  }

  private void showCaptureDialog(String actionKey) {
    EditText input = new EditText(requireContext());
    input.setSingleLine(true);
    input.setHint("Press a phone button");
    input.setFocusableInTouchMode(true);
    final int[] captured = {KeyEvent.KEYCODE_UNKNOWN};
    input.setOnKeyListener(
        (view, keyCode, event) -> {
          if (event.getAction() == KeyEvent.ACTION_UP
              && keyCode != KeyEvent.KEYCODE_BACK
              && keyCode != KeyEvent.KEYCODE_ENTER) {
            captured[0] = keyCode;
            input.setText(KeyEvent.keyCodeToString(keyCode));
            return true;
          }
          return false;
        });
    new AlertDialog.Builder(requireContext())
        .setTitle("Assign phone button")
        .setMessage("Press the button, then tap OK to save.")
        .setView(input)
        .setPositiveButton("OK", (dialog, which) -> saveButton(actionKey, captured[0]))
        .setNegativeButton("Cancel", null)
        .show();
    input.requestFocus();
  }

  private void saveButton(String actionKey, int keyCode) {
    if (keyCode == KeyEvent.KEYCODE_UNKNOWN) {
      Toast.makeText(requireContext(), "No button captured.", Toast.LENGTH_SHORT).show();
      return;
    }
    for (String otherKey : ACTION_KEYS) {
      if (!otherKey.equals(actionKey)
          && prefs().getInt(otherKey, KeyEvent.KEYCODE_UNKNOWN) == keyCode) {
        Toast.makeText(
                requireContext(),
                "This button is already assigned to another action.",
                Toast.LENGTH_LONG)
            .show();
        return;
      }
    }
    prefs()
        .edit()
        .putInt(actionKey, keyCode)
        .putBoolean(ENABLED_KEY, true)
        .apply();
    Preference preference = findPreference(actionKey);
    if (preference != null) {
      preference.setSummary(assignedSummary(actionKey));
    }
  }

  private SharedPreferences prefs() {
    return getPreferenceManager().getSharedPreferences();
  }
}
