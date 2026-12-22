# Build status

| Field | Value |
|---|---|
| State | failed |
| Current step | build.sh |
| Commit | `6adcfd45cd54f6e5e7dddbc52e737453d03396a9` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T00:26:14Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/50934480129 |

## What is happening
Build failed. The last 120 log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :brailletranslate:compilePhoneReleaseLibraryResources
> Task :braillecommon:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :braillecommon:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :braillecommon:extractDeepLinksForAarPhoneRelease
> Task :braillecommon:prepareLintJarForPublish
> Task :braillecommon:mapPhoneReleaseSourceSetPaths
> Task :braillecommon:mergePhoneReleaseResources
> Task :brailledisplay:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailledisplay:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailledisplay:extractDeepLinksForAarPhoneRelease
> Task :brailledisplay:prepareLintJarForPublish
> Task :braillebrltty:compilePhoneReleaseLibraryResources
> Task :utils:writePhoneReleaseAarMetadata
> Task :utils:extractDeepLinksPhoneRelease

> Task :utils:processPhoneReleaseManifest
package="com.google.android.accessibility.utils" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/utils/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.utils" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/utils/src/main/AndroidManifest.xml.

> Task :utils:preparePhoneReleaseArtProfile
> Task :utils:mergePhoneReleaseShaders
> Task :utils:compilePhoneReleaseShaders NO-SOURCE
> Task :utils:generatePhoneReleaseAssets UP-TO-DATE
> Task :utils:mergePhoneReleaseAssets
> Task :utils:compilePhoneReleaseLibraryResources
> Task :materialflags:compilePhoneReleaseJavaWithJavac
> Task :materialflags:bundleLibCompileToJarPhoneRelease
> Task :braillebrltty:verifyPhoneReleaseResources
> Task :materialflags:mergePhoneReleaseGeneratedProguardFiles
> Task :materialflags:exportPhoneReleaseConsumerProguardFiles
> Task :materialflags:writePhoneReleaseAarMetadata
> Task :mergePhoneReleaseResources
> Task :materialflags:extractDeepLinksPhoneRelease

> Task :materialflags:processPhoneReleaseManifest
package="com.google.android.accessibility.material.flags" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/flags/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.material.flags" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/flags/src/main/AndroidManifest.xml.
/home/runner/work/talkback/talkback/material/flags/src/main/AndroidManifest.xml:4:3-6:39 Warning:
	uses-sdk:targetSdkVersion value (34) specified in the manifest file is ignored. It is overridden by the value declared in the DSL or the variant API, or 1 if not declared/present. Current value is (26).

> Task :materialflags:preparePhoneReleaseArtProfile

> Task :utils:compilePhoneReleaseKotlin
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:55:39 'getter for scale: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:45 'getter for centerX: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:73 'getter for centerY: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:19:35 'getter for defaultDisplay: Display!' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:21:15 'getMetrics(DisplayMetrics!): Unit' is deprecated. Deprecated in Java

> Task :materialflags:bundleLibRuntimeToJarPhoneRelease
> Task :materialflags:processPhoneReleaseJavaRes
> Task :createPhoneReleaseCompatibleScreenManifests
> Task :extractDeepLinksPhoneRelease
> Task :checkPhoneReleaseAarMetadata
> Task :materialflags:mergePhoneReleaseShaders
> Task :materialflags:compilePhoneReleaseShaders NO-SOURCE
> Task :materialflags:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialflags:mergePhoneReleaseAssets

> Task :processPhoneReleaseMainManifest
/home/runner/work/talkback/talkback/src/main/AndroidManifest.xml:17:9-20:44 Warning:
	service#com.google.android.marvin.talkback.TalkBackService@android:icon was tagged at AndroidManifest.xml:17 to replace other declarations but no other declaration present

> Task :processPhoneReleaseManifest
> Task :materialpreferencecompose:compilePhoneReleaseKotlin
> Task :processPhoneReleaseManifestForPackage
> Task :materialpreferencecompose:compilePhoneReleaseJavaWithJavac
> Task :materialpreferencecompose:bundleLibCompileToJarPhoneRelease
> Task :materialpreferencecompose:mergePhoneReleaseGeneratedProguardFiles
> Task :materialpreferencecompose:exportPhoneReleaseConsumerProguardFiles
> Task :mergePhoneReleaseArtProfile
> Task :materialpreferencecompose:bundleLibRuntimeToJarPhoneRelease
> Task :extractProguardFiles
> Task :materialpreferencecompose:processPhoneReleaseJavaRes
> Task :mergePhoneReleaseStartupProfile
> Task :mergePhoneReleaseShaders
> Task :compilePhoneReleaseShaders NO-SOURCE
> Task :generatePhoneReleaseAssets UP-TO-DATE
> Task :mergePhoneReleaseAssets
> Task :compressPhoneReleaseAssets
> Task :extractPhoneReleaseVersionControlInfo
> Task :collectPhoneReleaseDependencies
> Task :sdkPhoneReleaseDependencyData
> Task :braillecommon:verifyPhoneReleaseResources
> Task :validateSigningPhoneRelease FAILED
> Task :brailledisplay:mapPhoneReleaseSourceSetPaths
> Task :processPhoneReleaseResources

> Task :utils:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
Note: /home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/ArrayUtils.java uses unchecked or unsafe operations.
Note: Recompile with -Xlint:unchecked for details.

[Incubating] Problems report is available at: file:///home/runner/work/talkback/talkback/build/reports/problems/problems-report.html

FAILURE: Build failed with an exception.

* What went wrong:
Execution failed for task ':validateSigningPhoneRelease'.
> Keystore file '/home/runner/.android/debug.keystore' not found for signing config 'lite'.

* Try:
> Run with --stacktrace option to get the stack trace.
> Run with --info or --debug option to get more log output.
> Run with --scan to get full insights.
> Get more help at https://help.gradle.org.

Deprecated Gradle features were used in this build, making it incompatible with Gradle 9.0.

You can use '--warning-mode all' to show the individual deprecation warnings and determine if they come from your own scripts or plugins.

For more on this, please refer to https://docs.gradle.org/8.13/userguide/command_line_interface.html#sec:command_line_warnings in the Gradle documentation.

BUILD FAILED in 2m 19s
275 actionable tasks: 275 executed

#### Build took this many seconds: 142
```
