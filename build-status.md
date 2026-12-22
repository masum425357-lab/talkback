# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `6825a4b7b35d03fa0fa22df204789c95cb229541` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T22:13:32Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51183242915 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
Here are the highlights of this release:
 - Daemon JVM auto-provisioning
 - Enhancements for Scala plugin and JUnit testing
 - Improvements for build authors and plugin developers

For more details see https://docs.gradle.org/8.13/release-notes.html


------------------------------------------------------------
Gradle 8.13
------------------------------------------------------------

Build time:    2025-02-25 09:22:14 UTC
Revision:      073314332697ba45c16c0a0ce1891fa6794179ff

Kotlin:        2.0.21
Groovy:        3.0.22
Ant:           Apache Ant(TM) version 1.10.15 compiled on August 25 2024
Launcher JVM:  17.0.21.1 (Eclipse Adoptium 17.0.21.1+2)
Daemon JVM:    /usr/lib/jvm/temurin-17-jdk-amd64 (no JDK specified, using current Java home)
OS:            Linux 7.0.0-1024-azure amd64

#### Apply speech latency and branding hotfix
#### gradle   assemblePhoneRelease (attempt 1/5)
Starting a Gradle Daemon (subsequent builds will be faster)

> Configure project :
WARNING: The option setting 'android.jetifier.ignorelist=proguard.jar' is experimental.

> Configure project :braillebrltty
Checking the license for package NDK (Side by side) 21.4.7075529 in /usr/local/lib/android/sdk/licenses
License for package NDK (Side by side) 21.4.7075529 accepted.
Preparing "Install NDK (Side by side) 21.4.7075529 v.21.4.7075529".
"Install NDK (Side by side) 21.4.7075529 v.21.4.7075529" ready.
Installing NDK (Side by side) 21.4.7075529 in /usr/local/lib/android/sdk/ndk/21.4.7075529
"Install NDK (Side by side) 21.4.7075529 v.21.4.7075529" complete.
"Install NDK (Side by side) 21.4.7075529 v.21.4.7075529" finished.

> Task :preBuild UP-TO-DATE
> Task :prePhoneReleaseBuild UP-TO-DATE
> Task :mergePhoneReleaseJniLibFolders
> Task :braillebrltty:createBrlttyKeyTablesZip
> Task :braillebrltty:preBuild
> Task :braillebrltty:preWearReleaseBuild
> Task :braillebrltty:configureNdkBuildRelease[arm64-v8a]
> Task :proguard:compileJava
> Task :proguard:processResources NO-SOURCE
> Task :proguard:classes
> Task :proguard:jar
> Task :braillecommon:preBuild UP-TO-DATE
> Task :braillecommon:prePhoneReleaseBuild UP-TO-DATE
> Task :braillecommon:mergePhoneReleaseJniLibFolders
> Task :braillecommon:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :braillecommon:copyPhoneReleaseJniLibsProjectOnly
> Task :brailledisplay:preBuild UP-TO-DATE
> Task :brailledisplay:prePhoneReleaseBuild UP-TO-DATE
> Task :brailledisplay:mergePhoneReleaseJniLibFolders
> Task :brailledisplay:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :brailledisplay:copyPhoneReleaseJniLibsProjectOnly
> Task :brailledisplayanalytics:preBuild UP-TO-DATE
> Task :brailledisplayanalytics:prePhoneReleaseBuild UP-TO-DATE
> Task :brailledisplayanalytics:mergePhoneReleaseJniLibFolders
> Task :brailledisplayanalytics:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :brailledisplayanalytics:copyPhoneReleaseJniLibsProjectOnly
> Task :brailleime:preBuild UP-TO-DATE
> Task :brailleime:prePhoneReleaseBuild UP-TO-DATE
> Task :brailleime:mergePhoneReleaseJniLibFolders
> Task :brailleime:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :brailleime:copyPhoneReleaseJniLibsProjectOnly
> Task :brailleimeanalytics:preBuild UP-TO-DATE
> Task :brailleimeanalytics:prePhoneReleaseBuild UP-TO-DATE
> Task :brailleimeanalytics:mergePhoneReleaseJniLibFolders
> Task :brailleimeanalytics:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :brailleimeanalytics:copyPhoneReleaseJniLibsProjectOnly
> Task :brailleinterfaces:preBuild UP-TO-DATE
> Task :brailleinterfaces:prePhoneReleaseBuild UP-TO-DATE
> Task :brailleinterfaces:mergePhoneReleaseJniLibFolders
> Task :brailleinterfaces:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :brailleinterfaces:copyPhoneReleaseJniLibsProjectOnly
> Task :brailletranslate:createTranslationTablesZip
> Task :brailletranslate:preBuild
> Task :brailletranslate:preWearReleaseBuild
> Task :brailletranslate:configureNdkBuildRelease[arm64-v8a]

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
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Programs/gio_hid.c:98:10: warning: returning 'const HidItemsDescriptor *' from a function with result type 'HidItemsDescriptor *' discards qualifiers [-Wincompatible-pointer-types-discards-qualifiers]
C/C++:   return hidGetItems(handle->device);
C/C++:          ^~~~~~~~~~~~~~~~~~~~~~~~~~~
C/C++: 1 warning generated.
```
