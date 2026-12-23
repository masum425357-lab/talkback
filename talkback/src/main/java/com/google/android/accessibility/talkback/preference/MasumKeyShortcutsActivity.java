package com.google.android.accessibility.talkback.preference;

import androidx.preference.PreferenceFragmentCompat;
import com.google.android.accessibility.talkback.preference.base.MasumKeyShortcutsFragment;
import com.google.android.accessibility.utils.preference.PreferencesActivity;

/** Hosts the six-key shortcut settings for the Masum Key Shortcuts accessibility service. */
// See BUILD-AUTOMATION.md for the APK build and release process.
public class MasumKeyShortcutsActivity extends PreferencesActivity {
  @Override
  protected PreferenceFragmentCompat createPreferenceFragment() {
    return new MasumKeyShortcutsFragment();
  }
}
