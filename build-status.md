# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `2a561c7bd05756945e851d03edf38e9fd9e5f8f1` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T05:09:00Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/50978016211 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
shared.gradle
src
talkback
uiunderstanding
utils
version.gradle
#### GRADLE_DEBUG: 
#### GRADLE_STACKTRACE: 
#### ANDROID_SDK: /usr/local/lib/android/sdk

#### Write local.properties file
#### Content of local.properties
sdk.dir=/usr/local/lib/android/sdk

openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)

Welcome to Gradle 8.13!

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

#### gradle   assemblePhoneRelease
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

> Task :braillecommon:preBuild UP-TO-DATE
> Task :preBuild UP-TO-DATE
> Task :braillecommon:prePhoneReleaseBuild UP-TO-DATE
> Task :prePhoneReleaseBuild UP-TO-DATE
> Task :braillebrltty:createBrlttyKeyTablesZip
> Task :braillebrltty:preBuild
> Task :braillebrltty:preWearReleaseBuild
> Task :braillecommon:mergePhoneReleaseJniLibFolders
> Task :mergePhoneReleaseJniLibFolders
> Task :brailledisplay:preBuild UP-TO-DATE
> Task :brailledisplay:prePhoneReleaseBuild UP-TO-DATE
> Task :braillecommon:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :brailledisplay:mergePhoneReleaseJniLibFolders
> Task :brailledisplay:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :brailledisplay:copyPhoneReleaseJniLibsProjectOnly
> Task :brailledisplayanalytics:preBuild UP-TO-DATE
> Task :braillecommon:copyPhoneReleaseJniLibsProjectOnly
> Task :brailleime:preBuild UP-TO-DATE
> Task :brailledisplayanalytics:prePhoneReleaseBuild UP-TO-DATE
> Task :brailleime:prePhoneReleaseBuild UP-TO-DATE
> Task :brailledisplayanalytics:mergePhoneReleaseJniLibFolders
> Task :brailledisplayanalytics:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :brailleime:mergePhoneReleaseJniLibFolders
> Task :brailledisplayanalytics:copyPhoneReleaseJniLibsProjectOnly
> Task :brailleime:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :brailleimeanalytics:preBuild UP-TO-DATE
> Task :brailleimeanalytics:prePhoneReleaseBuild UP-TO-DATE
> Task :brailleime:copyPhoneReleaseJniLibsProjectOnly
> Task :brailleinterfaces:preBuild UP-TO-DATE
> Task :brailleinterfaces:prePhoneReleaseBuild UP-TO-DATE
> Task :brailleimeanalytics:mergePhoneReleaseJniLibFolders
> Task :brailleimeanalytics:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :brailleinterfaces:mergePhoneReleaseJniLibFolders
> Task :brailleinterfaces:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :brailleimeanalytics:copyPhoneReleaseJniLibsProjectOnly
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
```
