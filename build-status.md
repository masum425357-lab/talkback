# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `310841c00599541850e656641c7c3d087b7a726f` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T06:19:43Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/50988435432 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :brailleimeanalytics:compilePhoneReleaseJavaWithJavac
> Task :brailleimeanalytics:bundleLibCompileToJarPhoneRelease
> Task :braillecommon:bundleLibRuntimeToDirPhoneRelease
> Task :brailleimeanalytics:bundleLibRuntimeToDirPhoneRelease

> Task :braillebrltty:compilePhoneReleaseJavaWithJavac
Note: /home/runner/work/talkback/talkback/braille/brltty/src/phone/java/com/google/android/accessibility/braille/brltty/BluetoothConnection.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :braillebrltty:bundleLibCompileToJarPhoneRelease
> Task :braillebrltty:bundleLibRuntimeToDirPhoneRelease
> Task :brailleimeanalytics:bundleLibRuntimeToJarPhoneRelease
> Task :braillebrltty:bundleLibRuntimeToJarPhoneRelease
> Task :brailledisplayanalytics:bundleLibRuntimeToJarPhoneRelease
> Task :braillecommon:bundleLibRuntimeToJarPhoneRelease
> Task :braillebrltty:processPhoneReleaseJavaRes
> Task :braillecommon:processPhoneReleaseJavaRes
> Task :brailledisplayanalytics:processPhoneReleaseJavaRes
> Task :brailleimeanalytics:processPhoneReleaseJavaRes
> Task :brailleinterfaces:processPhoneReleaseJavaRes
> Task :brailletranslate:processPhoneReleaseJavaRes
> Task :materialpreference:processPhoneReleaseJavaRes
> Task :materialpreferencecompose:processPhoneReleaseJavaRes
> Task :utils:processPhoneReleaseJavaRes

> Task :brailleime:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailleime:bundleLibCompileToJarPhoneRelease
> Task :optimizePhoneReleaseResources
> Task :brailleime:bundleLibRuntimeToJarPhoneRelease
> Task :brailleime:bundleLibRuntimeToDirPhoneRelease

> Task :brailledisplay:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailledisplay:bundleLibCompileToJarPhoneRelease
> Task :brailledisplay:bundleLibRuntimeToDirPhoneRelease
> Task :brailledisplay:bundleLibRuntimeToJarPhoneRelease
> Task :brailledisplay:processPhoneReleaseJavaRes
> Task :brailleime:processPhoneReleaseJavaRes
> Task :collectPhoneReleaseDependencies
> Task :sdkPhoneReleaseDependencyData
> Task :validateSigningPhoneRelease
> Task :braillecommon:extractDeepLinksForAarPhoneRelease
> Task :writePhoneReleaseAppMetadata
> Task :writePhoneReleaseSigningConfigVersions
> Task :brailledisplay:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailledisplay:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailledisplay:extractDeepLinksForAarPhoneRelease

> Task :talkback:compilePhoneReleaseKotlin
w: file:///home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/actor/gemini/ui/ImageQnAChatController.kt:55:39 Enum argument can be null in Java, but exhaustive when contains no null branch

> Task :talkback:compilePhoneReleaseJavaWithJavac
/home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/Feedback.java:2459: warning: [AutoValueMutable] An @AutoValue property that is a primitive array returns the original array, which can therefore be modified by the caller. If this is OK, you can suppress this warning with @SuppressWarnings("mutable"). Otherwise, you should replace the property with an immutable type, perhaps a simple wrapper around the original array.
    public abstract byte[] imageBytes();
                           ^

> Task :braillebrltty:extractPhoneReleaseAnnotations
> Task :braillebrltty:mergePhoneReleaseGeneratedProguardFiles
> Task :braillecommon:extractPhoneReleaseAnnotations
> Task :brailledisplay:extractPhoneReleaseAnnotations
> Task :braillebrltty:mergePhoneReleaseConsumerProguardFiles
> Task :braillecommon:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplay:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplay:mergePhoneReleaseConsumerProguardFiles
> Task :braillecommon:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplay:prepareLintJarForPublish
> Task :braillecommon:prepareLintJarForPublish
> Task :braillebrltty:mergePhoneReleaseJavaResource
> Task :braillecommon:mergePhoneReleaseJavaResource
> Task :brailledisplay:mergePhoneReleaseJavaResource
> Task :braillebrltty:syncPhoneReleaseLibJars
> Task :braillecommon:syncPhoneReleaseLibJars
> Task :braillebrltty:bundlePhoneReleaseAar
> Task :braillebrltty:assemblePhoneRelease
> Task :brailledisplayanalytics:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailledisplay:syncPhoneReleaseLibJars
> Task :brailledisplayanalytics:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailledisplayanalytics:extractDeepLinksForAarPhoneRelease
> Task :brailledisplayanalytics:extractPhoneReleaseAnnotations
> Task :brailledisplayanalytics:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplayanalytics:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplayanalytics:prepareLintJarForPublish
> Task :braillecommon:bundlePhoneReleaseAar
> Task :brailledisplayanalytics:mergePhoneReleaseJavaResource
> Task :braillecommon:mapPhoneReleaseSourceSetPaths
> Task :brailledisplayanalytics:syncPhoneReleaseLibJars
> Task :brailledisplayanalytics:bundlePhoneReleaseAar
> Task :brailledisplayanalytics:mapPhoneReleaseSourceSetPaths
> Task :brailledisplay:bundlePhoneReleaseAar
> Task :brailledisplay:mapPhoneReleaseSourceSetPaths
> Task :brailledisplayanalytics:mergePhoneReleaseResources
> Task :braillecommon:mergePhoneReleaseResources
> Task :brailledisplay:mergePhoneReleaseResources

> Task :talkback:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
1 warning

> Task :talkback:bundleLibRuntimeToDirPhoneRelease
> Task :brailledisplay:verifyPhoneReleaseResources
> Task :talkback:bundleLibCompileToJarPhoneRelease
> Task :braillecommon:verifyPhoneReleaseResources
> Task :brailledisplayanalytics:verifyPhoneReleaseResources
> Task :talkback:processPhoneReleaseJavaRes
> Task :braillecommon:assemblePhoneRelease
> Task :brailledisplay:assemblePhoneRelease
> Task :brailledisplayanalytics:assemblePhoneRelease
> Task :brailleime:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailleime:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailleime:extractDeepLinksForAarPhoneRelease
> Task :talkback:bundleLibRuntimeToJarPhoneRelease
> Task :compilePhoneReleaseJavaWithJavac
> Task :dexBuilderPhoneRelease
> Task :processPhoneReleaseJavaRes
```
