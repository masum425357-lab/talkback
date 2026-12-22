# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `686b7095a052cb81c9cb4ae05b82c7291ba5f4c4` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T21:27:11Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51173779142 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
pwd: /home/runner/work/talkback/talkback
ls
LICENSE
NOTICE
README.md
braille
build-status.md
build.gradle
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
```
