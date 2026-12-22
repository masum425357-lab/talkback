### Bash script for building Talkback-for-Partners Android apk
###
### The following environment variables must be set before executing this script
###   ANDROID_SDK           # path to local copy of Android SDK

START_TIME=$SECONDS

echo "pwd: $(pwd)"
echo "ls"; ls

echo "#### GRADLE_DEBUG: $GRADLE_DEBUG"
echo "#### GRADLE_STACKTRACE: $GRADLE_STACKTRACE"

if [[ -z "$ANDROID_SDK" ]]; then
  echo "#### The environment variable ANDROID_SDK is not set"
  exit 1
else
  echo "#### ANDROID_SDK: $ANDROID_SDK"
fi
echo

echo "#### Write local.properties file"
echo "sdk.dir=${ANDROID_SDK}" > local.properties
echo "#### Content of local.properties"; cat local.properties
echo

if ! java -version; then
  echo "#### java command not found in PATH"
  exit 1
fi

if ! gradle -version; then
  echo "#### gradle command not found in PATH"
  exit 1
fi

echo "#### Apply speech latency and branding hotfix"
python3 - <<'PY'
from pathlib import Path

# Speech queue: interrupt stale utterances and prewarm the fallback engine.
p = Path('utils/src/main/java/com/google/android/accessibility/utils/output/SpeechController.java')
s = p.read_text(encoding='utf-8')
s = s.replace('public int mQueueMode = QUEUE_MODE_BIT_DEFAULT;', 'public int mQueueMode = QUEUE_MODE_INTERRUPT;')
p.write_text(s, encoding='utf-8')

p = Path('utils/src/main/java/com/google/android/accessibility/utils/output/SpeechControllerImpl.java')
s = p.read_text(encoding='utf-8')
s = s.replace('this.catchIndexOutOfBounds = catchIndexOutOfBounds;', 'this.catchIndexOutOfBounds = catchIndexOutOfBounds;\n    failoverTts.primeTtsEngine();')
if '.setFlags(AudioAttributes.FLAG_LOW_LATENCY)' not in s:
    s = s.replace('new AudioAttributes.Builder()', 'new AudioAttributes.Builder()\n            .setFlags(AudioAttributes.FLAG_LOW_LATENCY)', 1)
p.write_text(s, encoding='utf-8')

# Event pipeline: process queued events in 16 ms slices and react sooner to focus/scroll.
p = Path('talkback/src/main/java/com/google/android/accessibility/talkback/eventprocessor/AccessibilityEventProcessor.java')
s = p.read_text(encoding='utf-8')
s = s.replace('int ACCESSIBILITY_EVENT_IDLE_STATE_MS = 3000;', 'int ACCESSIBILITY_EVENT_IDLE_STATE_MS = 16;')
s = s.replace('public static final long DELAY_AUTO_AFTER_STATE = 200;', 'public static final long DELAY_AUTO_AFTER_STATE = 32;')
s = s.replace('public static final long DELAY_SELECTED_AFTER_FOCUS = 200;', 'public static final long DELAY_SELECTED_AFTER_FOCUS = 32;')
s = s.replace('public static final long EVENT_PROCESSING_DELAY = 150;', 'public static final long EVENT_PROCESSING_DELAY = 16;')
p.write_text(s, encoding='utf-8')

# Forced Bengali TTS: add the switch next to Text-to-speech settings.
p = Path('talkback/src/main/res/xml/preferences.xml')
s = p.read_text(encoding='utf-8')
switch_xml = '''
    <com.google.android.accessibility.material.preference.AccessibilitySuiteSwitchPreference
        android:defaultValue="false"
        android:key="masum_force_bangla_tts"
        android:title="সব সময় নির্বাচিত ভাষা ব্যবহার করুন"
        android:summary="ইংরেজিসহ সব লেখা বাংলা উচ্চারণে পড়বে" />'''
anchor = '''android:key="@string/pref_tts_settings_key"
        android:title="@string/tts_preferences_title" />'''
if 'masum_force_bangla_tts' not in s:
    s = s.replace(anchor, anchor + switch_xml, 1)
p.write_text(s, encoding='utf-8')

# Forced Bengali TTS: override the locale for every utterance while the switch is on.
p = Path('utils/src/main/java/com/google/android/accessibility/utils/output/FailoverTextToSpeech.java')
s = p.read_text(encoding='utf-8')
if 'isMasumForceBanglaTtsEnabled' not in s:
    helper = '''
  private boolean isMasumForceBanglaTtsEnabled() {
    return com.google.android.accessibility.utils.SharedPreferencesUtils
        .getSharedPreferences(context)
        .getBoolean("masum_force_bangla_tts", false);
  }
'''
    s = s.replace('public class FailoverTextToSpeech {', 'public class FailoverTextToSpeech {' + helper, 1)
    anchor = 'float effectivePitch = (pitch * defaultPitch);'
    override = '''if (isMasumForceBanglaTtsEnabled()) {
      locale = new Locale("bn", "BD");
    }

    float effectivePitch = (pitch * defaultPitch);'''
    s = s.replace(anchor, override, 1)
p.write_text(s, encoding='utf-8')

# Explicitly harden the release variant as non-debuggable.
p = Path('build.gradle')
s = p.read_text(encoding='utf-8')
if 'debuggable false' not in s:
    s = s.replace('minifyEnabled false\n            shrinkResources false', 'minifyEnabled false\n            debuggable false\n            shrinkResources false')
p.write_text(s, encoding='utf-8')

# Apply Masum Screen Reader branding.
files = list(Path('.').rglob('values/strings*.xml')) + list(Path('.').rglob('values-bn/strings*.xml'))
for p in files:
    s = p.read_text(encoding='utf-8')
    s = s.replace('TalkBack', 'Masum Screen Reader')
    s = s.replace('Talkback', 'Masum Screen Reader')
    s = s.replace('টকব্যাক', 'মাসুম স্ক্রিন রিডার')
    p.write_text(s, encoding='utf-8')
PY

GRADLE_HTTP_OPTS="-Dorg.gradle.internal.http.connectionTimeout=60000 -Dorg.gradle.internal.http.socketTimeout=60000"
GRADLE_RETRY_DELAYS=(30 60 120 180)
MAX_ATTEMPTS=5
BUILD_EXIT_CODE=1

for ((attempt = 1; attempt <= MAX_ATTEMPTS; attempt++)); do
  echo "#### gradle ${GRADLE_DEBUG} ${GRADLE_STACKTRACE} assemblePhoneRelease (attempt ${attempt}/${MAX_ATTEMPTS})"
  gradle ${GRADLE_DEBUG} ${GRADLE_STACKTRACE} ${GRADLE_HTTP_OPTS} --max-workers=2 assemblePhoneRelease
  BUILD_EXIT_CODE=$?
  echo

  if [[ $BUILD_EXIT_CODE -eq 0 ]]; then
    break
  fi

  if [[ $attempt -lt $MAX_ATTEMPTS ]]; then
    delay=${GRADLE_RETRY_DELAYS[$((attempt - 1))]}
    echo "#### Gradle failed with exit code ${BUILD_EXIT_CODE}; retrying in ${delay}s"
    sleep "$delay"
  fi
done

if [[ $BUILD_EXIT_CODE -eq 0 ]]; then
  echo "#### find . -name *.apk"
  find . -name "*.apk"
  echo
fi

DURATION=$(( SECONDS - START_TIME ))
echo "#### Build took this many seconds: $DURATION"

exit $BUILD_EXIT_CODE
