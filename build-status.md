# Build status

| Field | Value |
|---|---|
| State | failed |
| Commit | `72b56fdf3e592a4ce3df82ef1acd812c8f3acaf9` |
| Updated (UTC) | 2026-12-21T22:48:51Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/50918144727 |

## Step outcomes
- checkout: success
- java: success
- gradle: success
- build: failure

## Build log tail
```text
pwd: /home/runner/work/talkback/talkback
ls
LICENSE
README.md
braille
build-status.md
build.gradle
build.log
build.sh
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

Welcome to Gradle 9.9.4!

Here are the highlights of this release:
 - Performance improvements for Kotlin DSL compilation
 - Test filtering for non-method JUnit Platform tests
 - Wrapper settings preserved on upgrade
 - Predefined groups in the Problems API

For more details see https://docs.gradle.org/9.9.4/release-notes.html


------------------------------------------------------------
Gradle 9.9.4
------------------------------------------------------------

Build time:    2026-12-10 13:31:58 UTC
Revision:      2ba2e7612d71111c28a471d1c68e0a7bf8605a7c

Kotlin:        2.4.21
Groovy:        4.0.33
Ant:           Apache Ant(TM) version 1.10.17 compiled on April 6 2026
Launcher JVM:  17.0.21.1 (Eclipse Adoptium 17.0.21.1+2)
Daemon JVM:    /usr/lib/jvm/temurin-17-jdk-amd64 (no Daemon JVM specified, using current Java home)
OS:            Linux 7.0.0-1024-azure amd64

#### gradle   assembleDebug
Starting a Gradle Daemon (subsequent builds will be faster)

FAILURE: Build failed with an exception.

* Where:
Build file '/home/runner/work/talkback/talkback/build.gradle' line: 3

* What went wrong:
A problem occurred evaluating root project 'talkback'.
> Failed to apply plugin 'com.android.internal.application'.
   > Failed to create service 'com.android.build.gradle.internal.errors.AndroidProblemReporterProvider_43031a76-a45c-4260-9d30-048ebc96d98d'.
      > Could not create an instance of type com.android.build.gradle.internal.errors.AndroidProblemReporterProvider.
         > Could not create service of type InternalProblems using ProblemsBuildTreeServices.createInternalProblems().
            > Plugin 'com.android.internal.application' relies on 'org.gradle.api.problems.internal.InternalProblems', a Gradle internal API that was removed in Gradle 9.6.0. Update the plugin to a version that no longer uses Gradle internal APIs, or use Gradle 9.5. For more information, please refer to https://docs.gradle.org/9.9.4/userguide/upgrading_version_9.html#agp_8x_incompatible in the Gradle documentation.

* Try:
> Run with --stacktrace option to get the stack trace.
> Run with --info or --debug option to get more log output.
> Run with --scan to get full insights from a Build Scan (powered by Develocity).
> Get more help at https://help.gradle.org.

BUILD FAILED in 40s

#### Build took this many seconds: 43
```
