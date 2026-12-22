# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `1b5bb6d4a81baec4a912938ceab1109f69e8915c` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T10:28:02Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51033320355 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :braillebrltty:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :braillebrltty:extractDeepLinksForAarPhoneRelease
> Task :braillebrltty:prepareLintJarForPublish
> Task :braillebrltty:mapPhoneReleaseSourceSetPaths

> Task :utils:compilePhoneReleaseKotlin
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:55:39 'getter for scale: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:45 'getter for centerX: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:73 'getter for centerY: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:19:35 'getter for defaultDisplay: Display!' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:21:15 'getMetrics(DisplayMetrics!): Unit' is deprecated. Deprecated in Java

> Task :materialpreferencecompose:compilePhoneReleaseKotlin
> Task :materialpreferencecompose:compilePhoneReleaseJavaWithJavac
> Task :materialpreferencecompose:bundleLibCompileToJarPhoneRelease
> Task :materialpreferencecompose:bundleLibRuntimeToDirPhoneRelease
> Task :materialpreferencecompose:bundleLibRuntimeToJarPhoneRelease
> Task :materialpreferencecompose:processPhoneReleaseJavaRes
> Task :braillecommon:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :braillecommon:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :braillecommon:extractDeepLinksForAarPhoneRelease
> Task :braillecommon:prepareLintJarForPublish
> Task :braillecommon:mapPhoneReleaseSourceSetPaths
> Task :braillebrltty:mergePhoneReleaseResources
> Task :braillecommon:mergePhoneReleaseResources

> Task :utils:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
Note: /home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/ArrayUtils.java uses unchecked or unsafe operations.
Note: Recompile with -Xlint:unchecked for details.

> Task :mergePhoneReleaseResources
> Task :utils:bundleLibCompileToJarPhoneRelease
> Task :braillebrltty:verifyPhoneReleaseResources
> Task :materialpreference:compilePhoneReleaseKotlin NO-SOURCE
> Task :processPhoneReleaseMainManifest
> Task :utils:bundleLibRuntimeToDirPhoneRelease

> Task :materialpreference:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :materialpreference:bundleLibCompileToJarPhoneRelease
> Task :braillecommon:verifyPhoneReleaseResources
> Task :materialpreference:bundleLibRuntimeToDirPhoneRelease
> Task :processPhoneReleaseManifest
> Task :processPhoneReleaseManifestForPackage
> Task :materialpreference:bundleLibRuntimeToJarPhoneRelease
> Task :brailleinterfaces:compilePhoneReleaseJavaWithJavac
> Task :desugarPhoneReleaseFileDependencies
> Task :mergePhoneReleaseStartupProfile
> Task :brailleinterfaces:bundleLibCompileToJarPhoneRelease
> Task :brailleinterfaces:bundleLibRuntimeToDirPhoneRelease
> Task :brailletranslate:compilePhoneReleaseJavaWithJavac
> Task :brailletranslate:bundleLibCompileToJarPhoneRelease
> Task :brailletranslate:bundleLibRuntimeToDirPhoneRelease

> Task :braillecommon:compilePhoneReleaseJavaWithJavac
Note: /home/runner/work/talkback/talkback/braille/common/src/phone/java/com/google/android/accessibility/braille/common/FeedbackManager.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :processPhoneReleaseResources
> Task :mergeExtDexPhoneRelease
> Task :brailletranslate:bundleLibRuntimeToJarPhoneRelease
> Task :brailleinterfaces:bundleLibRuntimeToJarPhoneRelease
> Task :utils:bundleLibRuntimeToJarPhoneRelease
> Task :braillecommon:bundleLibCompileToJarPhoneRelease
> Task :braillecommon:bundleLibRuntimeToDirPhoneRelease
> Task :braillecommon:bundleLibRuntimeToJarPhoneRelease
> Task :brailledisplayanalytics:compilePhoneReleaseJavaWithJavac
> Task :brailledisplayanalytics:bundleLibCompileToJarPhoneRelease
> Task :brailleimeanalytics:compilePhoneReleaseJavaWithJavac
> Task :brailledisplayanalytics:bundleLibRuntimeToDirPhoneRelease
> Task :brailleimeanalytics:bundleLibCompileToJarPhoneRelease
> Task :brailleimeanalytics:bundleLibRuntimeToDirPhoneRelease

> Task :braillebrltty:compilePhoneReleaseJavaWithJavac
Note: /home/runner/work/talkback/talkback/braille/brltty/src/phone/java/com/google/android/accessibility/braille/brltty/BluetoothConnection.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailleimeanalytics:bundleLibRuntimeToJarPhoneRelease
> Task :brailledisplayanalytics:bundleLibRuntimeToJarPhoneRelease
> Task :braillebrltty:bundleLibCompileToJarPhoneRelease
> Task :braillebrltty:bundleLibRuntimeToDirPhoneRelease
> Task :mergePhoneReleaseArtProfile
> Task :braillebrltty:bundleLibRuntimeToJarPhoneRelease

> Task :brailleime:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailleime:bundleLibCompileToJarPhoneRelease
> Task :brailleime:bundleLibRuntimeToDirPhoneRelease
> Task :brailleime:bundleLibRuntimeToJarPhoneRelease
> Task :mergePhoneReleaseShaders
> Task :compilePhoneReleaseShaders NO-SOURCE
> Task :generatePhoneReleaseAssets UP-TO-DATE

> Task :brailledisplay:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :mergePhoneReleaseAssets
> Task :compressPhoneReleaseAssets
> Task :brailledisplay:bundleLibCompileToJarPhoneRelease
> Task :extractPhoneReleaseVersionControlInfo
> Task :brailledisplay:bundleLibRuntimeToDirPhoneRelease
> Task :brailledisplay:bundleLibRuntimeToJarPhoneRelease
> Task :braillebrltty:processPhoneReleaseJavaRes
> Task :braillecommon:processPhoneReleaseJavaRes
> Task :brailledisplay:processPhoneReleaseJavaRes
> Task :brailledisplayanalytics:processPhoneReleaseJavaRes
> Task :brailleime:processPhoneReleaseJavaRes
> Task :brailleimeanalytics:processPhoneReleaseJavaRes
> Task :brailleinterfaces:processPhoneReleaseJavaRes
> Task :brailletranslate:processPhoneReleaseJavaRes
> Task :materialpreference:processPhoneReleaseJavaRes
> Task :utils:processPhoneReleaseJavaRes
> Task :collectPhoneReleaseDependencies
```
