# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `4bff7502f3e9cf506a4888db6126af6a7265c040` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T22:20:46Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51184422656 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :brailletranslate:javaPreCompilePhoneRelease
> Task :brailledisplay:generatePhoneReleaseBuildConfig
> Task :brailledisplay:generatePhoneReleaseResValues
> Task :brailledisplay:generatePhoneReleaseResources
> Task :brailledisplay:packagePhoneReleaseResources
> Task :brailledisplay:parsePhoneReleaseLocalResources
> Task :brailledisplayanalytics:generatePhoneReleaseResValues
> Task :brailledisplayanalytics:generatePhoneReleaseResources
> Task :brailledisplayanalytics:packagePhoneReleaseResources
> Task :brailledisplayanalytics:parsePhoneReleaseLocalResources
> Task :brailledisplayanalytics:generatePhoneReleaseRFile
> Task :brailledisplay:generatePhoneReleaseRFile
> Task :brailledisplay:javaPreCompilePhoneRelease
> Task :brailledisplayanalytics:generatePhoneReleaseBuildConfig
> Task :brailledisplayanalytics:javaPreCompilePhoneRelease
> Task :brailleime:generatePhoneReleaseBuildConfig
> Task :brailleime:generatePhoneReleaseResValues
> Task :brailleime:generatePhoneReleaseResources
> Task :brailleime:packagePhoneReleaseResources
> Task :brailleime:parsePhoneReleaseLocalResources
> Task :brailleimeanalytics:generatePhoneReleaseResValues
> Task :brailleimeanalytics:generatePhoneReleaseResources
> Task :brailleimeanalytics:packagePhoneReleaseResources
> Task :brailleimeanalytics:parsePhoneReleaseLocalResources
> Task :brailleimeanalytics:generatePhoneReleaseRFile
> Task :brailleime:generatePhoneReleaseRFile
> Task :brailleime:javaPreCompilePhoneRelease
> Task :brailleimeanalytics:generatePhoneReleaseBuildConfig
> Task :brailleimeanalytics:javaPreCompilePhoneRelease
> Task :materialflags:checkKotlinGradlePluginConfigurationErrors
> Task :materialflags:generatePhoneReleaseBuildConfig
> Task :materialflags:generatePhoneReleaseResValues
> Task :materialflags:generatePhoneReleaseResources
> Task :materialflags:packagePhoneReleaseResources
> Task :materialflags:parsePhoneReleaseLocalResources
> Task :materialflags:generatePhoneReleaseRFile
> Task :materialflags:compilePhoneReleaseKotlin NO-SOURCE
> Task :materialflags:javaPreCompilePhoneRelease

> Task :utils:compilePhoneReleaseKotlin
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:55:39 'getter for scale: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:45 'getter for centerX: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:73 'getter for centerY: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:19:35 'getter for defaultDisplay: Display!' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:21:15 'getMetrics(DisplayMetrics!): Unit' is deprecated. Deprecated in Java

> Task :materialflags:compilePhoneReleaseJavaWithJavac
> Task :utils:javaPreCompilePhoneRelease
> Task :materialflags:bundleLibCompileToJarPhoneRelease
> Task :materialpreference:checkKotlinGradlePluginConfigurationErrors
> Task :materialpreference:generatePhoneReleaseBuildConfig
> Task :materialpreference:generatePhoneReleaseResValues
> Task :materialpreference:generatePhoneReleaseResources
> Task :materialpreference:packagePhoneReleaseResources
> Task :materialpreference:parsePhoneReleaseLocalResources
> Task :materialpreferencecompose:generatePhoneReleaseResValues
> Task :materialpreferencecompose:generatePhoneReleaseResources
> Task :materialpreferencecompose:packagePhoneReleaseResources
> Task :materialpreferencecompose:parsePhoneReleaseLocalResources
> Task :materialpreferencecompose:generatePhoneReleaseRFile
> Task :materialpreference:generatePhoneReleaseRFile
> Task :materialpreferencecompose:checkKotlinGradlePluginConfigurationErrors
> Task :materialpreferencecompose:generatePhoneReleaseBuildConfig
> Task :materialpreferencecompose:compilePhoneReleaseKotlin
> Task :materialpreferencecompose:javaPreCompilePhoneRelease
> Task :materialpreferencecompose:compilePhoneReleaseJavaWithJavac
> Task :materialpreferencecompose:bundleLibCompileToJarPhoneRelease
> Task :materialpreference:javaPreCompilePhoneRelease
> Task :talkback:checkKotlinGradlePluginConfigurationErrors
> Task :talkback:generatePhoneReleaseBuildConfig
> Task :talkback:generatePhoneReleaseResValues
> Task :talkback:generatePhoneReleaseResources
> Task :talkback:packagePhoneReleaseResources
> Task :talkback:parsePhoneReleaseLocalResources
> Task :talkback:generatePhoneReleaseRFile
> Task :talkback:javaPreCompilePhoneRelease
> Task :materialpreferencecompose:bundleLibRuntimeToDirPhoneRelease

> Task :utils:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
Note: /home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/ArrayUtils.java uses unchecked or unsafe operations.
Note: Recompile with -Xlint:unchecked for details.

> Task :utils:bundleLibCompileToJarPhoneRelease
> Task :materialpreference:compilePhoneReleaseKotlin NO-SOURCE
> Task :brailleinterfaces:compilePhoneReleaseJavaWithJavac

> Task :materialpreference:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :materialpreference:bundleLibCompileToJarPhoneRelease
> Task :brailleinterfaces:bundleLibCompileToJarPhoneRelease
> Task :materialpreference:bundleLibRuntimeToDirPhoneRelease
> Task :brailleinterfaces:bundleLibRuntimeToDirPhoneRelease
> Task :brailletranslate:compilePhoneReleaseJavaWithJavac
> Task :brailletranslate:bundleLibCompileToJarPhoneRelease
> Task :brailletranslate:bundleLibRuntimeToDirPhoneRelease
> Task :utils:bundleLibRuntimeToDirPhoneRelease

> Task :braillecommon:compilePhoneReleaseJavaWithJavac
Note: /home/runner/work/talkback/talkback/braille/common/src/phone/java/com/google/android/accessibility/braille/common/FeedbackManager.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :braillecommon:bundleLibCompileToJarPhoneRelease

> Task :braillebrltty:compilePhoneReleaseJavaWithJavac
Note: /home/runner/work/talkback/talkback/braille/brltty/src/phone/java/com/google/android/accessibility/braille/brltty/BluetoothConnection.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :braillebrltty:bundleLibCompileToJarPhoneRelease
> Task :brailledisplayanalytics:compilePhoneReleaseJavaWithJavac
> Task :brailledisplayanalytics:bundleLibCompileToJarPhoneRelease

> Task :brailledisplay:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailledisplay:bundleLibCompileToJarPhoneRelease
```
