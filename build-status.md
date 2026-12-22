# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `3f60c29b9a33cb0533cca32510d938d459a5029f` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T10:46:05Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51036981942 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :brailleinterfaces:bundleLibRuntimeToDirPhoneRelease
> Task :materialpreference:bundleLibCompileToJarPhoneRelease
> Task :materialpreference:bundleLibRuntimeToDirPhoneRelease
> Task :mergePhoneReleaseArtProfile
> Task :brailleinterfaces:bundleLibRuntimeToJarPhoneRelease
> Task :brailletranslate:compilePhoneReleaseJavaWithJavac
> Task :materialpreference:bundleLibRuntimeToJarPhoneRelease
> Task :brailletranslate:bundleLibCompileToJarPhoneRelease
> Task :brailletranslate:bundleLibRuntimeToDirPhoneRelease
> Task :brailletranslate:bundleLibRuntimeToJarPhoneRelease
> Task :utils:bundleLibRuntimeToJarPhoneRelease

> Task :braillecommon:compilePhoneReleaseJavaWithJavac
Note: /home/runner/work/talkback/talkback/braille/common/src/phone/java/com/google/android/accessibility/braille/common/FeedbackManager.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :braillecommon:bundleLibCompileToJarPhoneRelease
> Task :brailledisplayanalytics:compilePhoneReleaseJavaWithJavac
> Task :brailledisplayanalytics:bundleLibCompileToJarPhoneRelease
> Task :brailledisplayanalytics:bundleLibRuntimeToDirPhoneRelease
> Task :brailleimeanalytics:compilePhoneReleaseJavaWithJavac
> Task :braillecommon:bundleLibRuntimeToDirPhoneRelease
> Task :brailleimeanalytics:bundleLibCompileToJarPhoneRelease
> Task :brailleimeanalytics:bundleLibRuntimeToDirPhoneRelease

> Task :braillebrltty:compilePhoneReleaseJavaWithJavac
Note: /home/runner/work/talkback/talkback/braille/brltty/src/phone/java/com/google/android/accessibility/braille/brltty/BluetoothConnection.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailleimeanalytics:bundleLibRuntimeToJarPhoneRelease
> Task :braillebrltty:bundleLibCompileToJarPhoneRelease
> Task :braillebrltty:bundleLibRuntimeToDirPhoneRelease
> Task :braillebrltty:bundleLibRuntimeToJarPhoneRelease
> Task :brailledisplayanalytics:bundleLibRuntimeToJarPhoneRelease
> Task :braillecommon:bundleLibRuntimeToJarPhoneRelease
> Task :mergePhoneReleaseShaders
> Task :compilePhoneReleaseShaders NO-SOURCE
> Task :generatePhoneReleaseAssets UP-TO-DATE
> Task :mergePhoneReleaseAssets
> Task :compressPhoneReleaseAssets
> Task :extractPhoneReleaseVersionControlInfo
> Task :braillebrltty:processPhoneReleaseJavaRes
> Task :braillecommon:processPhoneReleaseJavaRes
> Task :brailledisplayanalytics:processPhoneReleaseJavaRes
> Task :brailleimeanalytics:processPhoneReleaseJavaRes
> Task :brailleinterfaces:processPhoneReleaseJavaRes
> Task :brailletranslate:processPhoneReleaseJavaRes
> Task :materialpreference:processPhoneReleaseJavaRes
> Task :utils:processPhoneReleaseJavaRes

> Task :brailleime:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailleime:bundleLibCompileToJarPhoneRelease
> Task :brailleime:bundleLibRuntimeToDirPhoneRelease
> Task :optimizePhoneReleaseResources
> Task :brailleime:bundleLibRuntimeToJarPhoneRelease
> Task :brailleime:processPhoneReleaseJavaRes

> Task :brailledisplay:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :collectPhoneReleaseDependencies
> Task :sdkPhoneReleaseDependencyData
> Task :validateSigningPhoneRelease
> Task :writePhoneReleaseAppMetadata
> Task :writePhoneReleaseSigningConfigVersions
> Task :brailledisplayanalytics:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailledisplayanalytics:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailledisplay:bundleLibCompileToJarPhoneRelease
> Task :brailledisplay:bundleLibRuntimeToDirPhoneRelease
> Task :brailledisplay:bundleLibRuntimeToJarPhoneRelease
> Task :brailledisplay:processPhoneReleaseJavaRes

> Task :talkback:compilePhoneReleaseKotlin
w: file:///home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/actor/gemini/ui/ImageQnAChatController.kt:55:39 Enum argument can be null in Java, but exhaustive when contains no null branch

> Task :braillebrltty:extractPhoneReleaseAnnotations
> Task :brailledisplay:extractPhoneReleaseAnnotations
> Task :braillebrltty:mergePhoneReleaseGeneratedProguardFiles
> Task :braillecommon:extractPhoneReleaseAnnotations
> Task :braillebrltty:mergePhoneReleaseConsumerProguardFiles
> Task :braillecommon:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplay:mergePhoneReleaseGeneratedProguardFiles
> Task :braillecommon:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplay:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplay:mergePhoneReleaseJavaResource
> Task :braillebrltty:mergePhoneReleaseJavaResource
> Task :braillecommon:mergePhoneReleaseJavaResource
> Task :braillebrltty:syncPhoneReleaseLibJars
> Task :braillecommon:syncPhoneReleaseLibJars
> Task :brailledisplay:syncPhoneReleaseLibJars
> Task :braillebrltty:bundlePhoneReleaseAar
> Task :braillebrltty:assemblePhoneRelease
> Task :braillecommon:bundlePhoneReleaseAar
> Task :braillecommon:assemblePhoneRelease
> Task :brailledisplayanalytics:extractDeepLinksForAarPhoneRelease
> Task :brailleime:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailleime:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailleime:extractDeepLinksForAarPhoneRelease
> Task :brailledisplayanalytics:extractPhoneReleaseAnnotations
> Task :brailledisplayanalytics:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplay:bundlePhoneReleaseAar
> Task :brailledisplayanalytics:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplayanalytics:prepareLintJarForPublish
> Task :brailledisplayanalytics:mergePhoneReleaseJavaResource
> Task :brailledisplayanalytics:syncPhoneReleaseLibJars
> Task :brailledisplay:mapPhoneReleaseSourceSetPaths
> Task :brailledisplayanalytics:bundlePhoneReleaseAar
> Task :brailledisplayanalytics:mapPhoneReleaseSourceSetPaths
> Task :brailledisplayanalytics:mergePhoneReleaseResources

> Task :talkback:compilePhoneReleaseJavaWithJavac
/home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/Feedback.java:2459: warning: [AutoValueMutable] An @AutoValue property that is a primitive array returns the original array, which can therefore be modified by the caller. If this is OK, you can suppress this warning with @SuppressWarnings("mutable"). Otherwise, you should replace the property with an immutable type, perhaps a simple wrapper around the original array.
    public abstract byte[] imageBytes();
                           ^

> Task :brailledisplay:mergePhoneReleaseResources
```
