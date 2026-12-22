# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `1b5bb6d4a81baec4a912938ceab1109f69e8915c` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T10:28:29Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51033320355 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text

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
> Task :sdkPhoneReleaseDependencyData
> Task :validateSigningPhoneRelease
> Task :writePhoneReleaseAppMetadata
> Task :writePhoneReleaseSigningConfigVersions
> Task :optimizePhoneReleaseResources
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
> Task :braillebrltty:mergePhoneReleaseConsumerProguardFiles
> Task :braillecommon:extractPhoneReleaseAnnotations
> Task :braillecommon:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplay:extractPhoneReleaseAnnotations
> Task :braillecommon:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplay:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplay:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplay:prepareLintJarForPublish
> Task :braillebrltty:mergePhoneReleaseJavaResource
> Task :braillecommon:mergePhoneReleaseJavaResource
> Task :brailledisplay:mergePhoneReleaseJavaResource
> Task :braillebrltty:syncPhoneReleaseLibJars
> Task :braillecommon:syncPhoneReleaseLibJars
> Task :brailledisplay:syncPhoneReleaseLibJars
> Task :braillecommon:bundlePhoneReleaseAar
> Task :braillecommon:assemblePhoneRelease
> Task :brailledisplayanalytics:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailledisplayanalytics:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailledisplayanalytics:extractDeepLinksForAarPhoneRelease
> Task :brailledisplayanalytics:extractPhoneReleaseAnnotations
> Task :brailledisplayanalytics:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplayanalytics:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplayanalytics:prepareLintJarForPublish
> Task :brailledisplay:bundlePhoneReleaseAar
> Task :braillebrltty:bundlePhoneReleaseAar
> Task :braillebrltty:assemblePhoneRelease
> Task :brailledisplayanalytics:mergePhoneReleaseJavaResource
> Task :brailledisplay:mapPhoneReleaseSourceSetPaths
> Task :brailleime:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailleime:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailledisplayanalytics:mapPhoneReleaseSourceSetPaths
> Task :brailleime:extractDeepLinksForAarPhoneRelease
> Task :brailledisplayanalytics:syncPhoneReleaseLibJars
> Task :brailledisplayanalytics:bundlePhoneReleaseAar
> Task :brailledisplayanalytics:mergePhoneReleaseResources
> Task :brailledisplay:mergePhoneReleaseResources

> Task :talkback:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
1 warning

> Task :brailledisplay:verifyPhoneReleaseResources
> Task :brailledisplay:assemblePhoneRelease
> Task :brailleime:mergePhoneReleaseGeneratedProguardFiles
> Task :brailleime:mergePhoneReleaseConsumerProguardFiles
> Task :brailleime:prepareLintJarForPublish
> Task :brailleime:mergePhoneReleaseJavaResource
> Task :brailleime:mapPhoneReleaseSourceSetPaths
> Task :brailledisplayanalytics:verifyPhoneReleaseResources
> Task :brailledisplayanalytics:assemblePhoneRelease
> Task :brailleimeanalytics:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailleimeanalytics:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailleimeanalytics:extractDeepLinksForAarPhoneRelease
> Task :brailleimeanalytics:extractPhoneReleaseAnnotations
> Task :brailleimeanalytics:mergePhoneReleaseGeneratedProguardFiles
> Task :brailleimeanalytics:mergePhoneReleaseConsumerProguardFiles
> Task :brailleimeanalytics:prepareLintJarForPublish
> Task :brailleimeanalytics:mergePhoneReleaseJavaResource
> Task :brailleimeanalytics:syncPhoneReleaseLibJars
> Task :brailleimeanalytics:bundlePhoneReleaseAar
> Task :brailleimeanalytics:mapPhoneReleaseSourceSetPaths
> Task :brailleime:extractPhoneReleaseAnnotations
> Task :brailleinterfaces:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailleinterfaces:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailleinterfaces:extractDeepLinksForAarPhoneRelease
> Task :brailleinterfaces:extractPhoneReleaseAnnotations
> Task :brailleinterfaces:mergePhoneReleaseGeneratedProguardFiles
> Task :brailleinterfaces:mergePhoneReleaseConsumerProguardFiles
> Task :brailleinterfaces:prepareLintJarForPublish
> Task :brailleinterfaces:mergePhoneReleaseJavaResource
> Task :brailleinterfaces:syncPhoneReleaseLibJars
> Task :brailleinterfaces:bundlePhoneReleaseAar
> Task :brailleinterfaces:mapPhoneReleaseSourceSetPaths
> Task :talkback:bundleLibRuntimeToDirPhoneRelease
> Task :brailleime:mergePhoneReleaseResources
> Task :talkback:bundleLibCompileToJarPhoneRelease
> Task :brailleimeanalytics:mergePhoneReleaseResources
> Task :talkback:bundleLibRuntimeToJarPhoneRelease
> Task :brailleinterfaces:mergePhoneReleaseResources
> Task :talkback:processPhoneReleaseJavaRes
> Task :brailleime:syncPhoneReleaseLibJars
> Task :brailleime:bundlePhoneReleaseAar
```
