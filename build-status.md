# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `59982a8acdc4417fc298bb6ae04d1ff4adfea156` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T19:30:32Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51149107727 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:73:11: note: expanded from macro 'SERIAL_DEFAULT_PARAMETERS'
C/C++:   .baud = SERIAL_DEFAULT_BAUD, \
C/C++:           ^~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:66:29: note: expanded from macro 'SERIAL_DEFAULT_BAUD'
C/C++: #define SERIAL_DEFAULT_BAUD 9600
C/C++:                             ^~~~
C/C++: 1 warning generated.
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/Seika/braille.c:676:13: warning: initializer overrides prior initialization of this subobject [-Winitializer-overrides]
C/C++:     .baud = 9600
C/C++:             ^~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/Seika/braille.c:675:5: note: previous initialization is here
C/C++:     SERIAL_DEFAULT_PARAMETERS,
C/C++:     ^~~~~~~~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:73:11: note: expanded from macro 'SERIAL_DEFAULT_PARAMETERS'
C/C++:   .baud = SERIAL_DEFAULT_BAUD, \
C/C++:           ^~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:66:29: note: expanded from macro 'SERIAL_DEFAULT_BAUD'
C/C++: #define SERIAL_DEFAULT_BAUD 9600
C/C++:                             ^~~~
C/C++: 1 warning generated.
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/HandyTech/braille.c:1227:24: warning: taking address of packed member 'year' of class or structure 'HT_DateTime' may result in an unaligned pointer value [-Waddress-of-packed-member]
C/C++:     putLittleEndian16(&payload.year, components.year);
C/C++:                        ^~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/HandyTech/braille.c:1281:13: warning: initializer overrides prior initialization of this subobject [-Winitializer-overrides]
C/C++:     .baud = 19200,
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

> Task :extractPhoneReleaseNativeSymbolTables
> Task :mergePhoneReleaseNativeDebugMetadata NO-SOURCE
> Task :braillebrltty:generatePhoneReleaseBuildConfig
> Task :braillebrltty:generatePhoneReleaseResValues
> Task :braillebrltty:generatePhoneReleaseResources
> Task :braillebrltty:packagePhoneReleaseResources
> Task :braillebrltty:parsePhoneReleaseLocalResources
> Task :brailletranslate:generatePhoneReleaseResValues
> Task :brailletranslate:generatePhoneReleaseResources
> Task :brailletranslate:packagePhoneReleaseResources
> Task :brailletranslate:parsePhoneReleaseLocalResources
> Task :brailleinterfaces:generatePhoneReleaseRFile
> Task :brailletranslate:generatePhoneReleaseRFile
> Task :braillebrltty:javaPreCompilePhoneRelease
> Task :brailleinterfaces:generatePhoneReleaseBuildConfig
> Task :brailleinterfaces:javaPreCompilePhoneRelease
> Task :utils:checkKotlinGradlePluginConfigurationErrors
> Task :utils:generatePhoneReleaseBuildConfig
> Task :braillecommon:generatePhoneReleaseRFile
> Task :braillebrltty:generatePhoneReleaseRFile
> Task :braillecommon:generatePhoneReleaseBuildConfig
> Task :braillecommon:javaPreCompilePhoneRelease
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
```
