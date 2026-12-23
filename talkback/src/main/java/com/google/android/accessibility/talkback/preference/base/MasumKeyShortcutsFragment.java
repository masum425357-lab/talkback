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
import androidx.preference.PreferenceFragmentCompat;
import com.google.android.accessibility.talkback.R;

/** Settings for assigning keys used by the separate Masum key shortcut service. */
public class MasumKeyShortcutsFragment extends PreferenceFragmentCompat {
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

  @Override
  public void onCreatePreferences(@Nullable Bundle savedInstanceState, @Nullable String rootKey) {
    getPreferenceManager().setSharedPreferencesName(PREFS_NAME);
    getPreferenceManager().setSharedPreferencesMode(Context.MODE_PRIVATE);
    setPreferencesFromResource(R.xml.masum_key_shortcuts_preferences, rootKey);

    for (String actionKey : ACTION_KEYS) {
      Preference preference = findPreference(actionKey);
      if (preference != null) {
        preference.setVisible(true);
        preference.setEnabled(true);
        preference.setSelectable(true);
        preference.setIconSpaceReserved(false);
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
    input.setHint("Press a key");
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
        .setTitle("Assign key")
        .setMessage("Press the key, then tap OK to save.")
        .setView(input)
        .setPositiveButton("OK", (dialog, which) -> saveKey(actionKey, captured[0]))
        .setNegativeButton("Cancel", null)
        .show();
    input.requestFocus();
  }

  private void saveKey(String actionKey, int keyCode) {
    if (keyCode == KeyEvent.KEYCODE_UNKNOWN) {
      Toast.makeText(requireContext(), "No key captured.", Toast.LENGTH_SHORT).show();
      return;
    }
    if (isReservedKey(keyCode)) {
      Toast.makeText(
              requireContext(),
              "This system key cannot be assigned as a shortcut.",
              Toast.LENGTH_LONG)
          .show();
      return;
    }
    for (String otherKey : ACTION_KEYS) {
      if (!otherKey.equals(actionKey)
          && prefs().getInt(otherKey, KeyEvent.KEYCODE_UNKNOWN) == keyCode) {
        Toast.makeText(
                requireContext(),
                "This key is already assigned to another action.",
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

  private boolean isReservedKey(int keyCode) {
    switch (keyCode) {
      case KeyEvent.KEYCODE_VOLUME_UP:
      case KeyEvent.KEYCODE_VOLUME_DOWN:
      case KeyEvent.KEYCODE_HOME:
      case KeyEvent.KEYCODE_BACK:
      case KeyEvent.KEYCODE_POWER:
      case KeyEvent.KEYCODE_MENU:
      case KeyEvent.KEYCODE_CAMERA:
        return true;
      default:
        return false;
    }
  }

  private SharedPreferences prefs() {
    return getPreferenceManager().getSharedPreferences();
  }
}
