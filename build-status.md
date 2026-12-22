# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `4bff7502f3e9cf506a4888db6126af6a7265c040` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T22:19:24Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51184422656 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
build.log
build.sh
ci
gradle.properties
material
proguard
settings.gradle
shared.gradle
src
talkback
tts-part-00.md
tts-part-01.md
tts-part-02.md
tts-part-03.md
tts-part-04.md
tts-part-05.md
tts-part-06.md
tts-part-07.md
tts-part-08.md
tts-part-09.md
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
```
