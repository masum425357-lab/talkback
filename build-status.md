# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `3f60c29b9a33cb0533cca32510d938d459a5029f` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T10:44:44Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51036981942 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
C/C++:           ^~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:66:29: note: expanded from macro 'SERIAL_DEFAULT_BAUD'
C/C++: #define SERIAL_DEFAULT_BAUD 9600
C/C++:                             ^~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/HandyTech/braille.c:1282:15: warning: initializer overrides prior initialization of this subobject [-Winitializer-overrides]
C/C++:     .parity = SERIAL_PARITY_ODD
C/C++:               ^~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/HandyTech/braille.c:1280:5: note: previous initialization is here
C/C++:     SERIAL_DEFAULT_PARAMETERS,
C/C++:     ^~~~~~~~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:76:13: note: expanded from macro 'SERIAL_DEFAULT_PARAMETERS'
C/C++:   .parity = SERIAL_DEFAULT_PARITY, \
C/C++:             ^~~~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:69:31: note: expanded from macro 'SERIAL_DEFAULT_PARITY'
C/C++: #define SERIAL_DEFAULT_PARITY SERIAL_PARITY_NONE
C/C++:                               ^~~~~~~~~~~~~~~~~~
C/C++: 3 warnings generated.

> Task :braillebrltty:prePhoneReleaseBuild
> Task :braillebrltty:mergePhoneReleaseJniLibFolders
> Task :braillebrltty:mergePhoneReleaseNativeLibs
> Task :brailleinterfaces:generatePhoneReleaseRFile
> Task :braillebrltty:copyPhoneReleaseJniLibsProjectOnly
> Task :braillebrltty:generatePhoneReleaseBuildConfig
> Task :materialpreferencecompose:generatePhoneReleaseRFile
> Task :braillebrltty:generatePhoneReleaseResValues
> Task :braillebrltty:generatePhoneReleaseResources
> Task :braillebrltty:packagePhoneReleaseResources
> Task :braillebrltty:parsePhoneReleaseLocalResources
> Task :brailletranslate:generatePhoneReleaseRFile
> Task :mergePhoneReleaseNativeLibs
> Task :braillebrltty:javaPreCompilePhoneRelease

> Task :stripPhoneReleaseDebugSymbols
Unable to strip the following libraries, packaging them as they are: libandroidx.graphics.path.so, libbrlttywrap.so, libc++_shared.so, liblouis.so, liblouiswrap.so. Run with --info option to learn more.

> Task :braillecommon:generatePhoneReleaseRFile
> Task :extractPhoneReleaseNativeSymbolTables
> Task :mergePhoneReleaseNativeDebugMetadata NO-SOURCE
> Task :braillebrltty:generatePhoneReleaseRFile
> Task :brailledisplayanalytics:generatePhoneReleaseRFile
> Task :brailledisplay:generatePhoneReleaseRFile
> Task :brailleimeanalytics:generatePhoneReleaseRFile
> Task :brailleime:generatePhoneReleaseRFile
> Task :braillebrltty:writePhoneReleaseAarMetadata
> Task :materialpreference:generatePhoneReleaseRFile
> Task :checkPhoneReleaseAarMetadata
> Task :mapPhoneReleaseSourceSetPaths
> Task :talkback:generatePhoneReleaseRFile
> Task :braillebrltty:extractDeepLinksPhoneRelease

> Task :braillebrltty:processPhoneReleaseManifest
package="com.google.android.accessibility.braille.brltty" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brltty/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.braille.brltty" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brltty/src/main/AndroidManifest.xml.

> Task :brailledisplay:processPhoneReleaseManifest
package="com.google.android.accessibility.braille.brailledisplay" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailledisplay/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.braille.brailledisplay" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailledisplay/src/main/AndroidManifest.xml.

> Task :brailledisplayanalytics:extractDeepLinksPhoneRelease

> Task :brailledisplayanalytics:processPhoneReleaseManifest
package="com.google.android.accessibility.braille.brailledisplay.analytics" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailledisplayanalytics/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.braille.brailledisplay.analytics" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailledisplayanalytics/src/main/AndroidManifest.xml.

> Task :brailleime:extractDeepLinksPhoneRelease

> Task :brailleime:processPhoneReleaseManifest
package="com.google.android.accessibility.brailleime" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailleime/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.brailleime" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailleime/src/main/AndroidManifest.xml.

> Task :brailleimeanalytics:extractDeepLinksPhoneRelease

> Task :brailleimeanalytics:processPhoneReleaseManifest
package="com.google.android.accessibility.brailleime.analytics" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailleimeanalytics/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.brailleime.analytics" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailleimeanalytics/src/main/AndroidManifest.xml.

> Task :brailleinterfaces:extractDeepLinksPhoneRelease

> Task :brailleinterfaces:processPhoneReleaseManifest
package="com.google.android.accessibility.braille.interfaces" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/interfaces/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.braille.interfaces" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/interfaces/src/main/AndroidManifest.xml.

> Task :brailletranslate:extractDeepLinksPhoneRelease

> Task :brailletranslate:processPhoneReleaseManifest
package="com.google.android.accessibility.braille.translate" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/translate/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.braille.translate" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/translate/src/main/AndroidManifest.xml.

> Task :materialpreference:extractDeepLinksPhoneRelease

> Task :materialpreference:processPhoneReleaseManifest
package="com.google.android.accessibility.material.preference" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/preference/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.material.preference" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/preference/src/main/AndroidManifest.xml.
/home/runner/work/talkback/talkback/material/preference/src/main/AndroidManifest.xml:4:3-6:39 Warning:
	uses-sdk:targetSdkVersion value (34) specified in the manifest file is ignored. It is overridden by the value declared in the DSL or the variant API, or 1 if not declared/present. Current value is (26).

> Task :materialpreferencecompose:extractDeepLinksPhoneRelease

> Task :materialpreferencecompose:processPhoneReleaseManifest
package="com.google.android.accessibility.material.preference.compose" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/preference/compose/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.material.preference.compose" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/preference/compose/src/main/AndroidManifest.xml.
/home/runner/work/talkback/talkback/material/preference/compose/src/main/AndroidManifest.xml:4:3-6:39 Warning:
	uses-sdk:targetSdkVersion value (34) specified in the manifest file is ignored. It is overridden by the value declared in the DSL or the variant API, or 1 if not declared/present. Current value is (26).

> Task :talkback:extractDeepLinksPhoneRelease

> Task :talkback:processPhoneReleaseManifest
package="com.google.android.accessibility.talkback" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/talkback/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.talkback" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/talkback/src/main/AndroidManifest.xml.
```
