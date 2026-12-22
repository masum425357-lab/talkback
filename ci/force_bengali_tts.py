from pathlib import Path

source = Path('utils/src/main/java/com/google/android/accessibility/utils/output/FailoverTextToSpeech.java')
settings = Path('talkback/src/main/res/xml/preferences.xml')
key = 'masum_force_bengali_tts'

def patch(text, anchor, replacement):
    if key in text:
        return text
    if text.count(anchor) != 1:
        raise SystemExit(f'Expected exactly one match: {anchor}')
    return text.replace(anchor, replacement, 1)

java_anchor = '    float effectivePitch = (pitch * defaultPitch);'
java = patch(source.read_text(encoding='utf-8'), java_anchor,
    '    if (android.preference.PreferenceManager.getDefaultSharedPreferences(context)\n'
    '        .getBoolean("masum_force_bengali_tts", false)) {\n'
    '      Locale bengali = Locale.forLanguageTag("bn-IN");\n'
    '      if (tts.isLanguageAvailable(bengali) >= LANG_AVAILABLE) {\n'
    '        locale = bengali;\n'
    '      }\n'
    '    }\n\n' + java_anchor)

xml_anchor = '        android:title="@string/tts_preferences_title" />'
xml = patch(settings.read_text(encoding='utf-8'), xml_anchor, xml_anchor +
    '\n    <com.google.android.accessibility.material.preference.AccessibilitySuiteSwitchPreference\n'
    '        android:key="masum_force_bengali_tts"\n'
    '        android:defaultValue="false"\n'
    '        android:title="সব সময় বাংলা ভাষায় পড়ুন"\n'
    '        android:summary="বাংলা ভয়েস থাকলে সব লেখা বাংলা ভাষার ভয়েসে পড়বে; অনুবাদ করবে না।" />')

source.write_text(java, encoding='utf-8')
settings.write_text(xml, encoding='utf-8')
