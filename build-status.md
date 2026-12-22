# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `8cc5493ef2b090429edd7e1c8023fc9789b43202` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T13:57:25Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51074760596 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :braillebrltty:mapPhoneReleaseSourceSetPaths
> Task :braillebrltty:mergePhoneReleaseResources
> Task :materialflags:compilePhoneReleaseJavaWithJavac
> Task :materialflags:bundleLibCompileToJarPhoneRelease
> Task :utils:compilePhoneReleaseKotlin
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:55:39 'getter for scale: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:45 'getter for centerX: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:73 'getter for centerY: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:19:35 'getter for defaultDisplay: Display!' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:21:15 'getMetrics(DisplayMetrics!): Unit' is deprecated. Deprecated in Java

> Task :mergePhoneReleaseResources
> Task :materialflags:bundleLibRuntimeToDirPhoneRelease
> Task :createPhoneReleaseCompatibleScreenManifests
> Task :extractDeepLinksPhoneRelease
> Task :materialflags:extractDeepLinksPhoneRelease
> Task :materialflags:processPhoneReleaseManifest
> Task :processPhoneReleaseMainManifest
> Task :processPhoneReleaseManifest
> Task :processPhoneReleaseManifestForPackage
> Task :materialflags:compilePhoneReleaseLibraryResources
> Task :materialpreferencecompose:compilePhoneReleaseKotlin
> Task :braillebrltty:verifyPhoneReleaseResources
> Task :desugarPhoneReleaseFileDependencies
> Task :mergePhoneReleaseStartupProfile
> Task :processPhoneReleaseResources
> Task :materialflags:preparePhoneReleaseArtProfile

> Task :utils:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
Note: /home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/ArrayUtils.java uses unchecked or unsafe operations.
Note: Recompile with -Xlint:unchecked for details.

> Task :materialpreferencecompose:compilePhoneReleaseJavaWithJavac
> Task :mergeExtDexPhoneRelease
> Task :materialflags:bundleLibRuntimeToJarPhoneRelease
> Task :materialpreferencecompose:bundleLibCompileToJarPhoneRelease
> Task :materialpreferencecompose:bundleLibRuntimeToDirPhoneRelease
> Task :materialpreferencecompose:bundleLibRuntimeToJarPhoneRelease
> Task :utils:bundleLibCompileToJarPhoneRelease
> Task :utils:bundleLibRuntimeToDirPhoneRelease
> Task :materialpreference:compilePhoneReleaseKotlin NO-SOURCE
> Task :materialflags:mergePhoneReleaseShaders
> Task :brailleinterfaces:compilePhoneReleaseJavaWithJavac
> Task :brailleinterfaces:bundleLibCompileToJarPhoneRelease

> Task :materialpreference:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailletranslate:compilePhoneReleaseJavaWithJavac
> Task :materialpreference:bundleLibCompileToJarPhoneRelease
> Task :brailletranslate:bundleLibCompileToJarPhoneRelease
> Task :brailletranslate:bundleLibRuntimeToDirPhoneRelease
> Task :brailleinterfaces:bundleLibRuntimeToDirPhoneRelease
> Task :materialpreference:bundleLibRuntimeToDirPhoneRelease
> Task :brailletranslate:bundleLibRuntimeToJarPhoneRelease
> Task :brailleinterfaces:bundleLibRuntimeToJarPhoneRelease
> Task :materialpreference:bundleLibRuntimeToJarPhoneRelease
> Task :utils:bundleLibRuntimeToJarPhoneRelease

> Task :braillecommon:compilePhoneReleaseJavaWithJavac
Note: /home/runner/work/talkback/talkback/braille/common/src/phone/java/com/google/android/accessibility/braille/common/FeedbackManager.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :mergePhoneReleaseArtProfile
> Task :mergePhoneReleaseShaders
> Task :braillecommon:bundleLibCompileToJarPhoneRelease
> Task :braillecommon:bundleLibRuntimeToDirPhoneRelease
> Task :brailledisplayanalytics:compilePhoneReleaseJavaWithJavac
> Task :brailledisplayanalytics:bundleLibCompileToJarPhoneRelease
> Task :brailleimeanalytics:compilePhoneReleaseJavaWithJavac
> Task :brailleimeanalytics:bundleLibCompileToJarPhoneRelease

> Task :braillebrltty:compilePhoneReleaseJavaWithJavac
Note: /home/runner/work/talkback/talkback/braille/brltty/src/phone/java/com/google/android/accessibility/braille/brltty/BluetoothConnection.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :braillebrltty:bundleLibCompileToJarPhoneRelease
> Task :brailleimeanalytics:bundleLibRuntimeToDirPhoneRelease
> Task :braillebrltty:bundleLibRuntimeToDirPhoneRelease
> Task :brailledisplayanalytics:bundleLibRuntimeToDirPhoneRelease
> Task :brailleimeanalytics:bundleLibRuntimeToJarPhoneRelease
> Task :braillebrltty:bundleLibRuntimeToJarPhoneRelease
> Task :brailledisplayanalytics:bundleLibRuntimeToJarPhoneRelease
> Task :braillecommon:bundleLibRuntimeToJarPhoneRelease

> Task :brailleime:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :compilePhoneReleaseShaders NO-SOURCE
> Task :generatePhoneReleaseAssets UP-TO-DATE
> Task :materialflags:compilePhoneReleaseShaders NO-SOURCE
> Task :materialflags:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialflags:mergePhoneReleaseAssets
> Task :brailleime:bundleLibCompileToJarPhoneRelease
> Task :mergePhoneReleaseAssets
> Task :brailleime:bundleLibRuntimeToJarPhoneRelease
> Task :brailleime:bundleLibRuntimeToDirPhoneRelease

> Task :brailledisplay:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :compressPhoneReleaseAssets
> Task :extractPhoneReleaseVersionControlInfo
> Task :braillecommon:processPhoneReleaseJavaRes
> Task :braillebrltty:processPhoneReleaseJavaRes
> Task :brailledisplayanalytics:processPhoneReleaseJavaRes
> Task :brailleime:processPhoneReleaseJavaRes
> Task :brailleinterfaces:processPhoneReleaseJavaRes
> Task :brailleimeanalytics:processPhoneReleaseJavaRes
> Task :brailletranslate:processPhoneReleaseJavaRes
> Task :materialflags:processPhoneReleaseJavaRes
> Task :materialpreference:processPhoneReleaseJavaRes
> Task :materialpreferencecompose:processPhoneReleaseJavaRes
> Task :utils:processPhoneReleaseJavaRes
> Task :brailledisplay:bundleLibCompileToJarPhoneRelease
```
