# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `f317716f12737c24fb87181994c7ae7535d5e8cd` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T21:18:56Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51171934516 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :materialflags:packagePhoneReleaseResources
> Task :materialflags:parsePhoneReleaseLocalResources
> Task :materialflags:generatePhoneReleaseRFile
> Task :materialflags:compilePhoneReleaseKotlin NO-SOURCE
> Task :materialflags:javaPreCompilePhoneRelease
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

> Task :utils:compilePhoneReleaseKotlin
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:55:39 'getter for scale: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:45 'getter for centerX: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:73 'getter for centerY: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:19:35 'getter for defaultDisplay: Display!' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:21:15 'getMetrics(DisplayMetrics!): Unit' is deprecated. Deprecated in Java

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

> Task :materialflags:bundleLibRuntimeToDirPhoneRelease
> Task :checkPhoneReleaseDuplicateClasses
> Task :generatePhoneReleaseBuildConfig
> Task :javaPreCompilePhoneRelease
> Task :braillebrltty:writePhoneReleaseAarMetadata
> Task :braillecommon:writePhoneReleaseAarMetadata
> Task :brailledisplay:writePhoneReleaseAarMetadata
> Task :brailledisplayanalytics:writePhoneReleaseAarMetadata
> Task :brailleime:writePhoneReleaseAarMetadata
> Task :brailleimeanalytics:writePhoneReleaseAarMetadata
> Task :brailleinterfaces:writePhoneReleaseAarMetadata
> Task :brailletranslate:writePhoneReleaseAarMetadata
> Task :materialflags:writePhoneReleaseAarMetadata
> Task :materialpreference:writePhoneReleaseAarMetadata
> Task :utils:bundleLibCompileToJarPhoneRelease
> Task :utils:bundleLibRuntimeToDirPhoneRelease
> Task :materialpreference:compilePhoneReleaseKotlin NO-SOURCE

> Task :materialpreference:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :materialpreference:bundleLibCompileToJarPhoneRelease
> Task :materialpreference:bundleLibRuntimeToDirPhoneRelease
> Task :brailleinterfaces:compilePhoneReleaseJavaWithJavac
> Task :brailleinterfaces:bundleLibCompileToJarPhoneRelease
> Task :brailleinterfaces:bundleLibRuntimeToDirPhoneRelease
> Task :brailletranslate:compilePhoneReleaseJavaWithJavac
> Task :brailletranslate:bundleLibCompileToJarPhoneRelease
> Task :brailletranslate:bundleLibRuntimeToDirPhoneRelease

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
> Task :brailleimeanalytics:compilePhoneReleaseJavaWithJavac
> Task :brailleimeanalytics:bundleLibCompileToJarPhoneRelease

> Task :brailleime:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailleime:bundleLibCompileToJarPhoneRelease
> Task :brailleime:bundleLibRuntimeToDirPhoneRelease
> Task :brailledisplay:bundleLibRuntimeToDirPhoneRelease
> Task :brailleimeanalytics:bundleLibRuntimeToDirPhoneRelease
> Task :braillebrltty:bundleLibRuntimeToDirPhoneRelease
> Task :brailledisplayanalytics:bundleLibRuntimeToDirPhoneRelease
> Task :braillecommon:bundleLibRuntimeToDirPhoneRelease
> Task :materialpreferencecompose:writePhoneReleaseAarMetadata
> Task :talkback:writePhoneReleaseAarMetadata
> Task :utils:writePhoneReleaseAarMetadata
> Task :checkPhoneReleaseAarMetadata
> Task :generatePhoneReleaseResValues
```
