from pathlib import Path

source = Path("utils/src/main/java/com/google/android/accessibility/utils/output/FailoverTextToSpeech.java")
text = source.read_text()

if "force_bengali" not in text:
    anchor = "    float effectivePitch = (pitch * defaultPitch);"
    if anchor not in text:
        raise SystemExit("Anchor not found in FailoverTextToSpeech.java")
    inject = (
        "    // Masum: read all text with Bengali pronunciation when enabled.\n"
        "    if (context.getSharedPreferences(\"masum_tts\", Context.MODE_PRIVATE)\n"
        "        .getBoolean(\"force_bengali\", true)) {\n"
        "      locale = new Locale(\"bn\", \"IN\");\n"
        "    }\n\n"
    )
    source.write_text(text.replace(anchor, inject + anchor, 1))
    print("Forced Bengali TTS override applied")
else:
    print("Forced Bengali TTS override already present")
