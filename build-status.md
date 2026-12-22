# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `1315ce06085c487ddcee2af2696813dcc3f9fc0b` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T12:54:00Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51062096225 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :braillebrltty:preWearReleaseBuild
> Task :braillecommon:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :brailledisplay:mergePhoneReleaseJniLibFolders
> Task :brailledisplay:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :brailledisplay:copyPhoneReleaseJniLibsProjectOnly
> Task :braillecommon:copyPhoneReleaseJniLibsProjectOnly
> Task :brailledisplayanalytics:preBuild UP-TO-DATE
> Task :brailleime:preBuild UP-TO-DATE
> Task :brailledisplayanalytics:prePhoneReleaseBuild UP-TO-DATE
> Task :brailleime:prePhoneReleaseBuild UP-TO-DATE
> Task :brailleime:mergePhoneReleaseJniLibFolders
> Task :brailledisplayanalytics:mergePhoneReleaseJniLibFolders
> Task :brailleime:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :brailledisplayanalytics:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :brailleime:copyPhoneReleaseJniLibsProjectOnly
> Task :brailleimeanalytics:preBuild UP-TO-DATE
> Task :brailleimeanalytics:prePhoneReleaseBuild UP-TO-DATE
> Task :brailledisplayanalytics:copyPhoneReleaseJniLibsProjectOnly
> Task :brailleimeanalytics:mergePhoneReleaseJniLibFolders
> Task :brailleinterfaces:preBuild UP-TO-DATE
> Task :brailleinterfaces:prePhoneReleaseBuild UP-TO-DATE
> Task :brailleimeanalytics:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :brailleimeanalytics:copyPhoneReleaseJniLibsProjectOnly
> Task :brailleinterfaces:mergePhoneReleaseJniLibFolders
> Task :brailleinterfaces:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :brailleinterfaces:copyPhoneReleaseJniLibsProjectOnly
> Task :materialflags:preBuild UP-TO-DATE
> Task :materialflags:prePhoneReleaseBuild UP-TO-DATE
> Task :materialflags:mergePhoneReleaseJniLibFolders
> Task :materialflags:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :materialflags:copyPhoneReleaseJniLibsProjectOnly
> Task :materialpreference:preBuild UP-TO-DATE
> Task :materialpreference:prePhoneReleaseBuild UP-TO-DATE
> Task :materialpreference:mergePhoneReleaseJniLibFolders
> Task :materialpreference:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :materialpreference:copyPhoneReleaseJniLibsProjectOnly
> Task :materialpreferencecompose:preBuild UP-TO-DATE
> Task :materialpreferencecompose:prePhoneReleaseBuild UP-TO-DATE
> Task :materialpreferencecompose:mergePhoneReleaseJniLibFolders
> Task :materialpreferencecompose:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :materialpreferencecompose:copyPhoneReleaseJniLibsProjectOnly
> Task :talkback:preBuild UP-TO-DATE
> Task :talkback:prePhoneReleaseBuild UP-TO-DATE
> Task :talkback:mergePhoneReleaseJniLibFolders
> Task :talkback:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :talkback:copyPhoneReleaseJniLibsProjectOnly
> Task :utils:preBuild UP-TO-DATE
> Task :utils:prePhoneReleaseBuild UP-TO-DATE
> Task :utils:mergePhoneReleaseJniLibFolders
> Task :utils:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :utils:copyPhoneReleaseJniLibsProjectOnly
> Task :braillecommon:generatePhoneReleaseResValues
> Task :braillecommon:generatePhoneReleaseResources
> Task :braillebrltty:configureNdkBuildRelease[arm64-v8a]
> Task :brailletranslate:createTranslationTablesZip
> Task :brailletranslate:preBuild
> Task :brailletranslate:preWearReleaseBuild
> Task :proguard:compileJava
> Task :proguard:processResources NO-SOURCE
> Task :proguard:classes
> Task :proguard:jar
> Task :brailleinterfaces:generatePhoneReleaseResValues
> Task :brailletranslate:configureNdkBuildRelease[arm64-v8a]
> Task :brailleinterfaces:generatePhoneReleaseResources
> Task :brailleinterfaces:packagePhoneReleaseResources
> Task :braillecommon:packagePhoneReleaseResources

> Task :braillebrltty:buildNdkBuildRelease[arm64-v8a]
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/BrlttyWrapper.c:339:27: warning: passing 'jbyte *' (aka 'signed char *') to parameter of type 'unsigned char *' converts between pointers to integer types with different sign [-Wpointer-sign]
C/C++:   if (!brltty_writeWindow(bytes, patternLen)) {
C/C++:                           ^~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/libbrltty.h:89:35: note: passing argument to parameter 'dotPattern' here
C/C++: brltty_writeWindow(unsigned char *dotPattern, size_t size);
C/C++:                                   ^
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/BrlttyWrapper.c:399:9: warning: initializing 'char *' with an expression of type 'jbyte *' (aka 'signed char *') converts between pointers to integer types with different sign [-Wpointer-sign]
C/C++:   char *writeptr = b;
C/C++:         ^          ~
C/C++: 2 warnings generated.
C/C++: In file included from /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/libbrltty.c:46:
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/config.h:534:9: warning: 'WRITABLE_DIRECTORY' macro redefined [-Wmacro-redefined]
C/C++: #define WRITABLE_DIRECTORY "/run/brltty"
C/C++:         ^
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/prologue.h:409:9: note: previous definition is here
C/C++: #define WRITABLE_DIRECTORY ""
C/C++:         ^
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/libbrltty.c:331:52: warning: passing 'char [1]' to parameter of type 'const unsigned char *' converts between pointers to integer types with different sign [-Wpointer-sign]
C/C++:       setLogKeyEventsFlag(brailleDisplay.keyTable, "");
C/C++:                                                    ^~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/ktb.h:65:72: note: passing argument to parameter 'flag' here
C/C++: extern void setLogKeyEventsFlag (KeyTable *table, const unsigned char *flag);
C/C++:                                                                        ^
C/C++: 2 warnings generated.
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/hid_android.c:60:66: warning: passing 'unsigned char []' to parameter of type 'jbyte *' (aka 'signed char *') converts between pointers to integer types with different sign [-Wpointer-sign]
C/C++:       (*env)->GetByteArrayRegion(env, reportDescriptor, 0, size, items->bytes);
C/C++:                                                                  ^~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/hid_android.c:113:60: warning: passing 'unsigned char *' to parameter of type 'jbyte *' (aka 'signed char *') converts between pointers to integer types with different sign [-Wpointer-sign]
C/C++:       (*env)->GetByteArrayRegion(env, bytes, 0, inputSize, buffer);
C/C++:                                                            ^~~~~~
C/C++: 2 warnings generated.

> Task :brailleinterfaces:parsePhoneReleaseLocalResources
> Task :utils:generatePhoneReleaseResValues
> Task :braillecommon:parsePhoneReleaseLocalResources
> Task :utils:generatePhoneReleaseResources
> Task :braillecommon:generatePhoneReleaseBuildConfig
> Task :braillecommon:javaPreCompilePhoneRelease
> Task :brailleinterfaces:generatePhoneReleaseBuildConfig
> Task :brailleinterfaces:javaPreCompilePhoneRelease
> Task :brailledisplay:generatePhoneReleaseBuildConfig
> Task :brailledisplay:generatePhoneReleaseResValues
> Task :brailledisplay:generatePhoneReleaseResources
> Task :utils:packagePhoneReleaseResources
> Task :utils:parsePhoneReleaseLocalResources
> Task :brailledisplay:packagePhoneReleaseResources

> Task :braillebrltty:buildNdkBuildRelease[arm64-v8a]
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Programs/gio_hid.c:98:10: warning: returning 'const HidItemsDescriptor *' from a function with result type 'HidItemsDescriptor *' discards qualifiers [-Wincompatible-pointer-types-discards-qualifiers]
C/C++:   return hidGetItems(handle->device);
C/C++:          ^~~~~~~~~~~~~~~~~~~~~~~~~~~
C/C++: 1 warning generated.
```
