# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `571e8eeafbb309dea72d76e4520951ad5f30a40a` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T06:28:32Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/50989870901 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :materialpreferencecompose:bundleLibRuntimeToJarPhoneRelease
> Task :materialflags:bundleLibRuntimeToJarPhoneRelease
> Task :mergePhoneReleaseShaders
> Task :compilePhoneReleaseShaders NO-SOURCE
> Task :generatePhoneReleaseAssets UP-TO-DATE
> Task :braillebrltty:mergePhoneReleaseShaders
> Task :braillebrltty:compilePhoneReleaseShaders NO-SOURCE
> Task :braillebrltty:generatePhoneReleaseAssets UP-TO-DATE
> Task :mergePhoneReleaseResources
> Task :braillebrltty:mergePhoneReleaseAssets
> Task :braillecommon:mergePhoneReleaseShaders
> Task :braillecommon:compilePhoneReleaseShaders NO-SOURCE
> Task :braillecommon:generatePhoneReleaseAssets UP-TO-DATE
> Task :braillecommon:mergePhoneReleaseAssets
> Task :brailledisplay:mergePhoneReleaseShaders
> Task :brailledisplayanalytics:mergePhoneReleaseShaders
> Task :brailledisplayanalytics:compilePhoneReleaseShaders NO-SOURCE
> Task :brailledisplayanalytics:generatePhoneReleaseAssets UP-TO-DATE
> Task :brailledisplay:compilePhoneReleaseShaders NO-SOURCE
> Task :brailledisplay:generatePhoneReleaseAssets UP-TO-DATE
> Task :brailledisplayanalytics:mergePhoneReleaseAssets
> Task :brailledisplay:mergePhoneReleaseAssets
> Task :brailleime:mergePhoneReleaseShaders
> Task :brailleime:compilePhoneReleaseShaders NO-SOURCE
> Task :brailleime:generatePhoneReleaseAssets UP-TO-DATE
> Task :brailleimeanalytics:mergePhoneReleaseShaders
> Task :brailleimeanalytics:compilePhoneReleaseShaders NO-SOURCE
> Task :brailleimeanalytics:generatePhoneReleaseAssets UP-TO-DATE
> Task :brailleime:mergePhoneReleaseAssets
> Task :brailleimeanalytics:mergePhoneReleaseAssets
> Task :brailleinterfaces:mergePhoneReleaseShaders
> Task :brailleinterfaces:compilePhoneReleaseShaders NO-SOURCE
> Task :brailleinterfaces:generatePhoneReleaseAssets UP-TO-DATE
> Task :brailletranslate:mergePhoneReleaseShaders
> Task :brailletranslate:compilePhoneReleaseShaders NO-SOURCE
> Task :brailletranslate:generatePhoneReleaseAssets UP-TO-DATE
> Task :brailleinterfaces:mergePhoneReleaseAssets
> Task :brailletranslate:mergePhoneReleaseAssets
> Task :materialflags:mergePhoneReleaseShaders
> Task :materialflags:compilePhoneReleaseShaders NO-SOURCE
> Task :materialflags:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialpreference:mergePhoneReleaseShaders
> Task :materialpreference:compilePhoneReleaseShaders NO-SOURCE
> Task :materialpreference:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialflags:mergePhoneReleaseAssets
> Task :materialpreference:mergePhoneReleaseAssets
> Task :materialpreferencecompose:mergePhoneReleaseShaders
> Task :utils:mergePhoneReleaseShaders
> Task :materialpreferencecompose:compilePhoneReleaseShaders NO-SOURCE
> Task :utils:compilePhoneReleaseShaders NO-SOURCE
> Task :utils:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialpreferencecompose:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialpreferencecompose:mergePhoneReleaseAssets
> Task :utils:mergePhoneReleaseAssets
> Task :braillebrltty:processPhoneReleaseJavaRes
> Task :braillecommon:processPhoneReleaseJavaRes
> Task :brailledisplayanalytics:processPhoneReleaseJavaRes
> Task :brailledisplay:processPhoneReleaseJavaRes
> Task :brailleime:processPhoneReleaseJavaRes
> Task :brailleimeanalytics:processPhoneReleaseJavaRes
> Task :brailleinterfaces:processPhoneReleaseJavaRes
> Task :materialflags:processPhoneReleaseJavaRes
> Task :brailletranslate:processPhoneReleaseJavaRes
> Task :materialpreferencecompose:processPhoneReleaseJavaRes
> Task :materialpreference:processPhoneReleaseJavaRes
> Task :utils:processPhoneReleaseJavaRes
> Task :braillebrltty:extractDeepLinksForAarPhoneRelease
> Task :braillebrltty:stripPhoneReleaseDebugSymbols
> Task :braillecommon:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :braillecommon:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :braillecommon:extractDeepLinksForAarPhoneRelease

> Task :talkback:compilePhoneReleaseJavaWithJavac
/home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/Feedback.java:2459: warning: [AutoValueMutable] An @AutoValue property that is a primitive array returns the original array, which can therefore be modified by the caller. If this is OK, you can suppress this warning with @SuppressWarnings("mutable"). Otherwise, you should replace the property with an immutable type, perhaps a simple wrapper around the original array.
    public abstract byte[] imageBytes();
                           ^

> Task :processPhoneReleaseResources
> Task :extractPhoneReleaseVersionControlInfo
> Task :braillebrltty:extractPhoneReleaseAnnotations
> Task :braillecommon:extractPhoneReleaseAnnotations
> Task :braillebrltty:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :braillebrltty:mergePhoneReleaseGeneratedProguardFiles
> Task :braillebrltty:mergePhoneReleaseConsumerProguardFiles
> Task :braillebrltty:prepareLintJarForPublish
> Task :collectPhoneReleaseDependencies
> Task :braillebrltty:mergePhoneReleaseJavaResource
> Task :braillebrltty:syncPhoneReleaseLibJars
> Task :sdkPhoneReleaseDependencyData
> Task :braillecommon:mergePhoneReleaseGeneratedProguardFiles
> Task :braillecommon:mergePhoneReleaseConsumerProguardFiles
> Task :braillecommon:prepareLintJarForPublish
> Task :optimizePhoneReleaseResources
> Task :validateSigningPhoneRelease
> Task :braillecommon:mergePhoneReleaseJavaResource
> Task :writePhoneReleaseAppMetadata
> Task :writePhoneReleaseSigningConfigVersions
> Task :brailledisplay:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailledisplay:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :braillebrltty:bundlePhoneReleaseAar
> Task :brailledisplay:extractDeepLinksForAarPhoneRelease
> Task :brailledisplay:extractPhoneReleaseAnnotations
> Task :braillecommon:syncPhoneReleaseLibJars
> Task :brailledisplay:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplay:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplay:prepareLintJarForPublish
> Task :braillebrltty:mapPhoneReleaseSourceSetPaths
> Task :brailledisplay:mergePhoneReleaseJavaResource
> Task :braillecommon:bundlePhoneReleaseAar
> Task :braillecommon:mapPhoneReleaseSourceSetPaths
> Task :brailledisplay:syncPhoneReleaseLibJars
> Task :brailledisplay:bundlePhoneReleaseAar
> Task :brailledisplay:mapPhoneReleaseSourceSetPaths

> Task :talkback:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
1 warning

> Task :braillecommon:mergePhoneReleaseResources
```
