# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `7f2883c52596d72abed12e6ecd5f565bbe6f17f7` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T05:55:39Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/50984801330 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
Note: /home/runner/work/talkback/talkback/braille/brltty/src/phone/java/com/google/android/accessibility/braille/brltty/BluetoothConnection.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :braillebrltty:bundleLibCompileToJarPhoneRelease
> Task :brailleimeanalytics:bundleLibRuntimeToDirPhoneRelease
> Task :braillebrltty:bundleLibRuntimeToDirPhoneRelease
> Task :brailledisplayanalytics:bundleLibRuntimeToDirPhoneRelease

> Task :brailleime:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :braillecommon:bundleLibRuntimeToDirPhoneRelease
> Task :brailleime:bundleLibCompileToJarPhoneRelease
> Task :brailleime:bundleLibRuntimeToDirPhoneRelease

> Task :brailledisplay:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailledisplay:bundleLibCompileToJarPhoneRelease
> Task :mergePhoneReleaseArtProfile
> Task :processPhoneReleaseResources
> Task :brailleime:bundleLibRuntimeToJarPhoneRelease
> Task :brailledisplay:bundleLibRuntimeToDirPhoneRelease
> Task :brailledisplay:bundleLibRuntimeToJarPhoneRelease
> Task :brailleimeanalytics:bundleLibRuntimeToJarPhoneRelease
> Task :braillebrltty:bundleLibRuntimeToJarPhoneRelease
> Task :brailledisplayanalytics:bundleLibRuntimeToJarPhoneRelease
> Task :braillecommon:bundleLibRuntimeToJarPhoneRelease
> Task :materialpreferencecompose:bundleLibRuntimeToJarPhoneRelease
> Task :materialflags:bundleLibRuntimeToJarPhoneRelease
> Task :mergePhoneReleaseShaders
> Task :compilePhoneReleaseShaders NO-SOURCE
> Task :generatePhoneReleaseAssets UP-TO-DATE
> Task :materialflags:mergePhoneReleaseShaders
> Task :utils:mergePhoneReleaseShaders
> Task :utils:compilePhoneReleaseShaders NO-SOURCE
> Task :utils:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialflags:compilePhoneReleaseShaders NO-SOURCE
> Task :materialflags:generatePhoneReleaseAssets UP-TO-DATE
> Task :utils:mergePhoneReleaseAssets
> Task :materialflags:mergePhoneReleaseAssets
> Task :braillebrltty:processPhoneReleaseJavaRes
> Task :braillecommon:processPhoneReleaseJavaRes
> Task :brailledisplay:processPhoneReleaseJavaRes
> Task :brailledisplayanalytics:processPhoneReleaseJavaRes
> Task :brailleime:processPhoneReleaseJavaRes
> Task :brailleimeanalytics:processPhoneReleaseJavaRes
> Task :brailleinterfaces:processPhoneReleaseJavaRes
> Task :brailletranslate:processPhoneReleaseJavaRes
> Task :extractPhoneReleaseVersionControlInfo
> Task :materialflags:processPhoneReleaseJavaRes
> Task :materialpreference:processPhoneReleaseJavaRes
> Task :materialpreferencecompose:processPhoneReleaseJavaRes
> Task :utils:processPhoneReleaseJavaRes
> Task :mergePhoneReleaseAssets
> Task :compressPhoneReleaseAssets
> Task :optimizePhoneReleaseResources
> Task :collectPhoneReleaseDependencies
> Task :sdkPhoneReleaseDependencyData
> Task :validateSigningPhoneRelease
> Task :writePhoneReleaseAppMetadata
> Task :writePhoneReleaseSigningConfigVersions

> Task :talkback:compilePhoneReleaseKotlin
w: file:///home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/actor/gemini/ui/ImageQnAChatController.kt:55:39 Enum argument can be null in Java, but exhaustive when contains no null branch

> Task :braillebrltty:extractPhoneReleaseAnnotations
> Task :braillecommon:extractPhoneReleaseAnnotations
> Task :braillecommon:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplay:extractPhoneReleaseAnnotations
> Task :braillebrltty:mergePhoneReleaseGeneratedProguardFiles
> Task :braillebrltty:mergePhoneReleaseConsumerProguardFiles
> Task :braillecommon:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplay:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplay:mergePhoneReleaseConsumerProguardFiles
> Task :braillebrltty:mergePhoneReleaseJavaResource
> Task :braillecommon:mergePhoneReleaseJavaResource
> Task :braillebrltty:syncPhoneReleaseLibJars
> Task :braillecommon:syncPhoneReleaseLibJars

> Task :talkback:compilePhoneReleaseJavaWithJavac
/home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/Feedback.java:2459: warning: [AutoValueMutable] An @AutoValue property that is a primitive array returns the original array, which can therefore be modified by the caller. If this is OK, you can suppress this warning with @SuppressWarnings("mutable"). Otherwise, you should replace the property with an immutable type, perhaps a simple wrapper around the original array.
    public abstract byte[] imageBytes();
                           ^

> Task :braillebrltty:bundlePhoneReleaseAar
> Task :braillecommon:bundlePhoneReleaseAar
> Task :brailledisplay:mergePhoneReleaseJavaResource
> Task :brailledisplay:syncPhoneReleaseLibJars
> Task :brailledisplay:bundlePhoneReleaseAar
> Task :braillebrltty:verifyPhoneReleaseResources
> Task :braillebrltty:assemblePhoneRelease
> Task :brailledisplayanalytics:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailledisplayanalytics:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailledisplayanalytics:extractDeepLinksForAarPhoneRelease
> Task :brailledisplayanalytics:extractPhoneReleaseAnnotations
> Task :brailledisplayanalytics:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplayanalytics:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplayanalytics:prepareLintJarForPublish
> Task :braillecommon:verifyPhoneReleaseResources
> Task :braillecommon:assemblePhoneRelease
> Task :brailleime:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailledisplayanalytics:mergePhoneReleaseJavaResource
> Task :brailleime:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailleime:extractDeepLinksForAarPhoneRelease
> Task :brailledisplayanalytics:mapPhoneReleaseSourceSetPaths
> Task :brailledisplay:verifyPhoneReleaseResources
> Task :brailledisplay:assemblePhoneRelease
> Task :brailledisplayanalytics:syncPhoneReleaseLibJars
> Task :brailleimeanalytics:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailleimeanalytics:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailleimeanalytics:extractDeepLinksForAarPhoneRelease
> Task :brailledisplayanalytics:bundlePhoneReleaseAar
> Task :brailleime:mergePhoneReleaseGeneratedProguardFiles
> Task :brailleime:mergePhoneReleaseConsumerProguardFiles
> Task :brailleime:prepareLintJarForPublish
> Task :brailleime:mergePhoneReleaseJavaResource
> Task :brailleime:mapPhoneReleaseSourceSetPaths
```
