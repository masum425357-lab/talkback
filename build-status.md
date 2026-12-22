# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `734437d4d3d5f2a9a3084302061a37ae7be52ee0` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T17:47:57Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51126676677 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text

> Task :braillebrltty:compilePhoneReleaseJavaWithJavac
Note: /home/runner/work/talkback/talkback/braille/brltty/src/phone/java/com/google/android/accessibility/braille/brltty/BluetoothConnection.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :braillebrltty:bundleLibCompileToJarPhoneRelease
> Task :mergePhoneReleaseAssets
> Task :braillebrltty:bundleLibRuntimeToDirPhoneRelease
> Task :braillebrltty:bundleLibRuntimeToJarPhoneRelease
> Task :braillebrltty:processPhoneReleaseJavaRes
> Task :compressPhoneReleaseAssets
> Task :braillecommon:processPhoneReleaseJavaRes
> Task :braillecommon:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :braillecommon:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :braillecommon:extractDeepLinksForAarPhoneRelease
> Task :optimizePhoneReleaseResources
> Task :brailledisplayanalytics:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailledisplayanalytics:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailledisplayanalytics:extractDeepLinksForAarPhoneRelease

> Task :brailledisplay:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailledisplay:bundleLibCompileToJarPhoneRelease

> Task :talkback:compilePhoneReleaseKotlin
w: file:///home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/actor/gemini/ui/ImageQnAChatController.kt:55:39 Enum argument can be null in Java, but exhaustive when contains no null branch

> Task :brailledisplayanalytics:extractPhoneReleaseAnnotations
> Task :braillecommon:extractPhoneReleaseAnnotations
> Task :braillebrltty:extractPhoneReleaseAnnotations
> Task :braillebrltty:mergePhoneReleaseGeneratedProguardFiles
> Task :braillebrltty:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplay:processPhoneReleaseJavaRes
> Task :brailledisplay:bundleLibRuntimeToJarPhoneRelease
> Task :brailledisplay:bundleLibRuntimeToDirPhoneRelease
> Task :braillebrltty:mergePhoneReleaseJavaResource
> Task :braillebrltty:syncPhoneReleaseLibJars
> Task :braillebrltty:bundlePhoneReleaseAar
> Task :braillecommon:mergePhoneReleaseGeneratedProguardFiles
> Task :braillecommon:mergePhoneReleaseConsumerProguardFiles
> Task :braillecommon:prepareLintJarForPublish
> Task :braillecommon:mapPhoneReleaseSourceSetPaths
> Task :braillecommon:mergePhoneReleaseJavaResource
> Task :brailledisplay:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailledisplay:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailledisplay:extractDeepLinksForAarPhoneRelease
> Task :brailledisplay:extractPhoneReleaseAnnotations
> Task :brailledisplay:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplay:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplay:prepareLintJarForPublish
> Task :brailledisplay:mergePhoneReleaseJavaResource
> Task :brailledisplay:syncPhoneReleaseLibJars

> Task :talkback:compilePhoneReleaseJavaWithJavac
/home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/Feedback.java:2459: warning: [AutoValueMutable] An @AutoValue property that is a primitive array returns the original array, which can therefore be modified by the caller. If this is OK, you can suppress this warning with @SuppressWarnings("mutable"). Otherwise, you should replace the property with an immutable type, perhaps a simple wrapper around the original array.
    public abstract byte[] imageBytes();
                           ^

> Task :brailledisplay:bundlePhoneReleaseAar
> Task :brailledisplay:mapPhoneReleaseSourceSetPaths
> Task :braillebrltty:verifyPhoneReleaseResources
> Task :braillebrltty:assemblePhoneRelease
> Task :brailledisplayanalytics:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplayanalytics:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplayanalytics:prepareLintJarForPublish
> Task :brailledisplayanalytics:mergePhoneReleaseJavaResource
> Task :brailledisplayanalytics:syncPhoneReleaseLibJars
> Task :brailledisplayanalytics:bundlePhoneReleaseAar
> Task :brailledisplayanalytics:mapPhoneReleaseSourceSetPaths
> Task :braillecommon:mergePhoneReleaseResources
> Task :braillecommon:syncPhoneReleaseLibJars
> Task :braillecommon:bundlePhoneReleaseAar
> Task :brailledisplay:mergePhoneReleaseResources
> Task :brailledisplayanalytics:mergePhoneReleaseResources

> Task :talkback:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
1 warning

> Task :brailledisplayanalytics:verifyPhoneReleaseResources
> Task :brailledisplayanalytics:assemblePhoneRelease
> Task :brailleime:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailleime:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailleime:extractDeepLinksForAarPhoneRelease
> Task :braillecommon:verifyPhoneReleaseResources
> Task :braillecommon:assemblePhoneRelease
> Task :brailleime:mergePhoneReleaseGeneratedProguardFiles
> Task :brailleime:mergePhoneReleaseConsumerProguardFiles
> Task :brailleime:prepareLintJarForPublish
> Task :brailleime:mergePhoneReleaseJavaResource
> Task :brailleime:mapPhoneReleaseSourceSetPaths
> Task :brailledisplay:verifyPhoneReleaseResources
> Task :brailledisplay:assemblePhoneRelease
> Task :brailleimeanalytics:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailleimeanalytics:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailleimeanalytics:extractDeepLinksForAarPhoneRelease
> Task :brailleimeanalytics:extractPhoneReleaseAnnotations
> Task :talkback:bundleLibCompileToJarPhoneRelease
> Task :talkback:bundleLibRuntimeToDirPhoneRelease
> Task :compilePhoneReleaseJavaWithJavac
> Task :brailleime:mergePhoneReleaseResources
> Task :talkback:bundleLibRuntimeToJarPhoneRelease
> Task :dexBuilderPhoneRelease
> Task :processPhoneReleaseJavaRes
> Task :talkback:processPhoneReleaseJavaRes
> Task :brailleime:extractPhoneReleaseAnnotations
> Task :brailleime:syncPhoneReleaseLibJars
> Task :mergePhoneReleaseJavaResource
> Task :brailleimeanalytics:mergePhoneReleaseGeneratedProguardFiles
> Task :brailleimeanalytics:mergePhoneReleaseConsumerProguardFiles
> Task :brailleimeanalytics:prepareLintJarForPublish
> Task :brailleimeanalytics:mergePhoneReleaseJavaResource
> Task :brailleimeanalytics:syncPhoneReleaseLibJars
> Task :brailleimeanalytics:bundlePhoneReleaseAar
> Task :brailleimeanalytics:mapPhoneReleaseSourceSetPaths
> Task :brailleime:bundlePhoneReleaseAar
> Task :brailleimeanalytics:mergePhoneReleaseResources
```
