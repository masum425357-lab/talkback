# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `6825a4b7b35d03fa0fa22df204789c95cb229541` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T22:14:52Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51183242915 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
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

> Task :utils:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
Note: /home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/ArrayUtils.java uses unchecked or unsafe operations.
Note: Recompile with -Xlint:unchecked for details.

> Task :utils:bundleLibCompileToJarPhoneRelease
> Task :talkback:packagePhoneReleaseResources
> Task :materialpreference:compilePhoneReleaseKotlin NO-SOURCE
> Task :brailleinterfaces:compilePhoneReleaseJavaWithJavac
> Task :brailleinterfaces:bundleLibCompileToJarPhoneRelease

> Task :materialpreference:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :materialpreference:bundleLibCompileToJarPhoneRelease
> Task :talkback:parsePhoneReleaseLocalResources
> Task :talkback:generatePhoneReleaseRFile
> Task :talkback:javaPreCompilePhoneRelease
> Task :brailleinterfaces:bundleLibRuntimeToDirPhoneRelease
> Task :brailletranslate:compilePhoneReleaseJavaWithJavac
> Task :brailletranslate:bundleLibCompileToJarPhoneRelease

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
> Task :brailleimeanalytics:compilePhoneReleaseJavaWithJavac
> Task :brailleimeanalytics:bundleLibCompileToJarPhoneRelease

> Task :brailleime:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailleime:bundleLibCompileToJarPhoneRelease
> Task :brailleime:bundleLibRuntimeToDirPhoneRelease

> Task :brailledisplay:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailledisplay:bundleLibCompileToJarPhoneRelease
> Task :brailledisplay:bundleLibRuntimeToDirPhoneRelease
> Task :brailleimeanalytics:bundleLibRuntimeToDirPhoneRelease
> Task :braillebrltty:bundleLibRuntimeToDirPhoneRelease
> Task :brailledisplayanalytics:bundleLibRuntimeToDirPhoneRelease
> Task :braillecommon:bundleLibRuntimeToDirPhoneRelease

> Task :talkback:compilePhoneReleaseKotlin
w: file:///home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/actor/gemini/ui/ImageQnAChatController.kt:55:39 Enum argument can be null in Java, but exhaustive when contains no null branch

> Task :brailletranslate:bundleLibRuntimeToDirPhoneRelease
> Task :materialpreference:bundleLibRuntimeToDirPhoneRelease
> Task :utils:bundleLibRuntimeToDirPhoneRelease

> Task :talkback:compilePhoneReleaseJavaWithJavac
/home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/Feedback.java:2459: warning: [AutoValueMutable] An @AutoValue property that is a primitive array returns the original array, which can therefore be modified by the caller. If this is OK, you can suppress this warning with @SuppressWarnings("mutable"). Otherwise, you should replace the property with an immutable type, perhaps a simple wrapper around the original array.
    public abstract byte[] imageBytes();
                           ^

> Task :materialpreferencecompose:bundleLibRuntimeToDirPhoneRelease
> Task :materialflags:bundleLibRuntimeToDirPhoneRelease

> Task :talkback:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
1 warning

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
> Task :materialpreferencecompose:writePhoneReleaseAarMetadata
> Task :utils:writePhoneReleaseAarMetadata
> Task :generatePhoneReleaseResValues
> Task :mapPhoneReleaseSourceSetPaths
> Task :generatePhoneReleaseResources
> Task :talkback:bundleLibRuntimeToDirPhoneRelease
```
