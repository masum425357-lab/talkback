# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `686b7095a052cb81c9cb4ae05b82c7291ba5f4c4` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T21:28:33Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51173779142 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
C/C++:             ^~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/HandyTech/braille.c:1280:5: note: previous initialization is here
C/C++:     SERIAL_DEFAULT_PARAMETERS,
C/C++:     ^~~~~~~~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:73:11: note: expanded from macro 'SERIAL_DEFAULT_PARAMETERS'
C/C++:   .baud = SERIAL_DEFAULT_BAUD, \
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
> Task :braillebrltty:copyPhoneReleaseJniLibsProjectOnly
> Task :utils:generatePhoneReleaseRFile
> Task :mergePhoneReleaseNativeLibs

> Task :stripPhoneReleaseDebugSymbols
Unable to strip the following libraries, packaging them as they are: libandroidx.graphics.path.so, libbrlttywrap.so, libc++_shared.so, liblouis.so, liblouiswrap.so. Run with --info option to learn more.

> Task :braillebrltty:generatePhoneReleaseBuildConfig
> Task :braillebrltty:generatePhoneReleaseResValues
> Task :braillebrltty:generatePhoneReleaseResources
> Task :extractPhoneReleaseNativeSymbolTables
> Task :mergePhoneReleaseNativeDebugMetadata NO-SOURCE
> Task :braillebrltty:packagePhoneReleaseResources
> Task :braillebrltty:parsePhoneReleaseLocalResources
> Task :brailletranslate:generatePhoneReleaseResValues
> Task :brailletranslate:generatePhoneReleaseResources
> Task :brailletranslate:packagePhoneReleaseResources
> Task :brailletranslate:parsePhoneReleaseLocalResources
> Task :brailleinterfaces:generatePhoneReleaseRFile
> Task :braillebrltty:javaPreCompilePhoneRelease
> Task :braillecommon:generatePhoneReleaseBuildConfig
> Task :braillecommon:javaPreCompilePhoneRelease
> Task :brailleinterfaces:generatePhoneReleaseBuildConfig
> Task :brailleinterfaces:javaPreCompilePhoneRelease
> Task :utils:checkKotlinGradlePluginConfigurationErrors
> Task :utils:generatePhoneReleaseBuildConfig
> Task :brailletranslate:generatePhoneReleaseRFile
> Task :braillecommon:generatePhoneReleaseRFile
> Task :braillebrltty:generatePhoneReleaseRFile
> Task :brailletranslate:generatePhoneReleaseBuildConfig
> Task :brailletranslate:javaPreCompilePhoneRelease
> Task :brailledisplay:generatePhoneReleaseBuildConfig
> Task :brailledisplay:generatePhoneReleaseResValues
> Task :brailledisplay:generatePhoneReleaseResources
> Task :brailledisplay:packagePhoneReleaseResources
> Task :brailledisplay:parsePhoneReleaseLocalResources
> Task :brailledisplayanalytics:generatePhoneReleaseResValues
> Task :brailledisplayanalytics:generatePhoneReleaseResources
> Task :brailledisplayanalytics:packagePhoneReleaseResources
> Task :brailledisplayanalytics:parsePhoneReleaseLocalResources
> Task :brailledisplayanalytics:generatePhoneReleaseRFile
> Task :brailledisplay:generatePhoneReleaseRFile
> Task :brailledisplay:javaPreCompilePhoneRelease
> Task :brailledisplayanalytics:generatePhoneReleaseBuildConfig
> Task :brailledisplayanalytics:javaPreCompilePhoneRelease
> Task :brailleime:generatePhoneReleaseBuildConfig
> Task :brailleime:generatePhoneReleaseResValues
> Task :brailleime:generatePhoneReleaseResources
> Task :brailleime:packagePhoneReleaseResources
> Task :brailleime:parsePhoneReleaseLocalResources
> Task :brailleimeanalytics:generatePhoneReleaseResValues
> Task :brailleimeanalytics:generatePhoneReleaseResources
> Task :brailleimeanalytics:packagePhoneReleaseResources
> Task :brailleimeanalytics:parsePhoneReleaseLocalResources
> Task :brailleimeanalytics:generatePhoneReleaseRFile
> Task :brailleime:generatePhoneReleaseRFile
> Task :brailleime:javaPreCompilePhoneRelease
> Task :brailleimeanalytics:generatePhoneReleaseBuildConfig
> Task :brailleimeanalytics:javaPreCompilePhoneRelease
> Task :materialflags:checkKotlinGradlePluginConfigurationErrors
> Task :materialflags:generatePhoneReleaseBuildConfig
> Task :materialflags:generatePhoneReleaseResValues
> Task :materialflags:generatePhoneReleaseResources
> Task :materialflags:packagePhoneReleaseResources
> Task :materialflags:parsePhoneReleaseLocalResources
> Task :materialflags:generatePhoneReleaseRFile
> Task :materialflags:compilePhoneReleaseKotlin NO-SOURCE
> Task :materialflags:javaPreCompilePhoneRelease
> Task :materialflags:compilePhoneReleaseJavaWithJavac
> Task :utils:javaPreCompilePhoneRelease
> Task :materialflags:bundleLibCompileToJarPhoneRelease
> Task :materialpreference:checkKotlinGradlePluginConfigurationErrors
> Task :materialpreference:generatePhoneReleaseBuildConfig
> Task :materialpreference:generatePhoneReleaseResValues
> Task :materialpreference:generatePhoneReleaseResources
> Task :materialpreference:packagePhoneReleaseResources
> Task :materialpreference:parsePhoneReleaseLocalResources
> Task :materialpreferencecompose:generatePhoneReleaseResValues
> Task :materialpreferencecompose:generatePhoneReleaseResources
> Task :materialpreferencecompose:packagePhoneReleaseResources
> Task :materialpreferencecompose:parsePhoneReleaseLocalResources
> Task :materialpreferencecompose:generatePhoneReleaseRFile

> Task :utils:compilePhoneReleaseKotlin
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:55:39 'getter for scale: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:45 'getter for centerX: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:73 'getter for centerY: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:19:35 'getter for defaultDisplay: Display!' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:21:15 'getMetrics(DisplayMetrics!): Unit' is deprecated. Deprecated in Java

> Task :materialpreference:generatePhoneReleaseRFile
> Task :materialpreferencecompose:checkKotlinGradlePluginConfigurationErrors
> Task :materialpreferencecompose:generatePhoneReleaseBuildConfig
```
