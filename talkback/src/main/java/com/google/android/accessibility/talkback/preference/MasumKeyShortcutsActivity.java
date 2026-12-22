package com.google.android.accessibility.talkback.preference;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.google.android.accessibility.talkback.preference.base.MasumKeyShortcutsFragment;

/** Hosts the six-key shortcut settings for the Masum Key Shortcuts accessibility service. */
public class MasumKeyShortcutsActivity extends FragmentActivity {
  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setTitle("Masum Key Shortcuts");
    if (savedInstanceState == null) {
      getSupportFragmentManager()
          .beginTransaction()
          .replace(android.R.id.content, new MasumKeyShortcutsFragment())
          .commit();
    }
  }
}
