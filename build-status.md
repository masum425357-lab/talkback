# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `7f2883c52596d72abed12e6ecd5f565bbe6f17f7` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T05:53:52Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/50984801330 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :brailledisplayanalytics:copyPhoneReleaseJniLibsProjectOnly
> Task :brailleimeanalytics:preBuild UP-TO-DATE
> Task :brailleimeanalytics:prePhoneReleaseBuild UP-TO-DATE
> Task :brailleime:copyPhoneReleaseJniLibsProjectOnly
> Task :brailleinterfaces:preBuild UP-TO-DATE
> Task :brailleinterfaces:prePhoneReleaseBuild UP-TO-DATE
> Task :brailleimeanalytics:mergePhoneReleaseJniLibFolders
> Task :brailleimeanalytics:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :brailleinterfaces:mergePhoneReleaseJniLibFolders
> Task :brailleimeanalytics:copyPhoneReleaseJniLibsProjectOnly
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
> Task :brailletranslate:createTranslationTablesZip
> Task :brailletranslate:preBuild
> Task :brailletranslate:preWearReleaseBuild
> Task :brailletranslate:configureNdkBuildRelease[armeabi-v7a]
> Task :braillebrltty:configureNdkBuildRelease[armeabi-v7a]
> Task :proguard:compileJava
> Task :proguard:processResources NO-SOURCE
> Task :proguard:classes
> Task :proguard:jar
> Task :braillecommon:packagePhoneReleaseResources
> Task :brailleinterfaces:generatePhoneReleaseResValues
> Task :brailleinterfaces:generatePhoneReleaseResources
> Task :brailleinterfaces:packagePhoneReleaseResources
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

> Task :braillebrltty:buildNdkBuildRelease[armeabi-v7a]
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
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Programs/gio_hid.c:98:10: warning: returning 'const HidItemsDescriptor *' from a function with result type 'HidItemsDescriptor *' discards qualifiers [-Wincompatible-pointer-types-discards-qualifiers]
C/C++:   return hidGetItems(handle->device);
C/C++:          ^~~~~~~~~~~~~~~~~~~~~~~~~~~
C/C++: 1 warning generated.

> Task :utils:packagePhoneReleaseResources

> Task :brailletranslate:buildNdkBuildRelease[armeabi-v7a]
C/C++: /home/runner/work/talkback/talkback/braille/translate/src/phone/jni/third_party/liblouis/liblouis/metadata.c:646:41: warning: format specifies type 'long' but the argument has type 'unsigned int' [-Wformat]
C/C++:                 if (!*value) sprintf(value, "ucs%ld", CHARSIZE);
C/C++:                                                 ~~~   ^~~~~~~~
C/C++:                                                 %u
C/C++: /home/runner/work/talkback/talkback/braille/translate/src/phone/jni/third_party/liblouis/liblouis/internal.h:65:18: note: expanded from macro 'CHARSIZE'
C/C++: #define CHARSIZE sizeof(widechar)
C/C++:                  ^~~~~~~~~~~~~~~~

> Task :utils:parsePhoneReleaseLocalResources
> Task :brailledisplay:packagePhoneReleaseResources

> Task :brailletranslate:buildNdkBuildRelease[armeabi-v7a]
C/C++: 1 warning generated.

> Task :brailletranslate:prePhoneReleaseBuild
> Task :brailletranslate:mergePhoneReleaseJniLibFolders
```
