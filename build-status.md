# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `96870e1b73c6d33aa10595f3abe1cf4dc74e1c82` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T20:12:37Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51157542761 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :materialpreferencecompose:mergePhoneReleaseShaders
> Task :materialpreferencecompose:compilePhoneReleaseShaders NO-SOURCE
> Task :materialpreferencecompose:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialpreferencecompose:mergePhoneReleaseAssets
> Task :talkback:mergePhoneReleaseShaders
> Task :talkback:compilePhoneReleaseShaders NO-SOURCE
> Task :talkback:generatePhoneReleaseAssets UP-TO-DATE
> Task :talkback:mergePhoneReleaseAssets
> Task :utils:mergePhoneReleaseShaders
> Task :utils:compilePhoneReleaseShaders NO-SOURCE
> Task :utils:generatePhoneReleaseAssets UP-TO-DATE
> Task :utils:mergePhoneReleaseAssets
> Task :mergePhoneReleaseAssets
> Task :compressPhoneReleaseAssets
> Task :extractPhoneReleaseVersionControlInfo
> Task :processPhoneReleaseJavaRes
> Task :braillebrltty:processPhoneReleaseJavaRes
> Task :braillecommon:processPhoneReleaseJavaRes
> Task :brailledisplay:processPhoneReleaseJavaRes
> Task :brailledisplayanalytics:processPhoneReleaseJavaRes
> Task :brailleime:processPhoneReleaseJavaRes
> Task :brailleimeanalytics:processPhoneReleaseJavaRes
> Task :brailleinterfaces:processPhoneReleaseJavaRes
> Task :brailletranslate:processPhoneReleaseJavaRes
> Task :materialflags:processPhoneReleaseJavaRes
> Task :materialpreference:processPhoneReleaseJavaRes
> Task :materialpreferencecompose:processPhoneReleaseJavaRes
> Task :talkback:processPhoneReleaseJavaRes
> Task :utils:processPhoneReleaseJavaRes
> Task :braillebrltty:stripPhoneReleaseDebugSymbols
> Task :braillebrltty:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :braillebrltty:extractDeepLinksForAarPhoneRelease
> Task :mergePhoneReleaseJavaResource
> Task :mergePhoneReleaseGlobalSynthetics
> Task :compilePhoneReleaseArtProfile
> Task :optimizePhoneReleaseResources
> Task :collectPhoneReleaseDependencies
> Task :sdkPhoneReleaseDependencyData
> Task :validateSigningPhoneRelease
> Task :writePhoneReleaseAppMetadata
> Task :writePhoneReleaseSigningConfigVersions
> Task :braillebrltty:extractPhoneReleaseAnnotations
> Task :braillebrltty:mergePhoneReleaseGeneratedProguardFiles
> Task :braillebrltty:mergePhoneReleaseConsumerProguardFiles
> Task :braillebrltty:prepareLintJarForPublish
> Task :braillebrltty:mergePhoneReleaseJavaResource
> Task :packagePhoneRelease
> Task :braillebrltty:syncPhoneReleaseLibJars
> Task :createPhoneReleaseApkListingFileRedirect
> Task :assemblePhoneRelease
> Task :braillecommon:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :braillecommon:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :braillecommon:extractDeepLinksForAarPhoneRelease
> Task :braillecommon:extractPhoneReleaseAnnotations
> Task :braillecommon:mergePhoneReleaseGeneratedProguardFiles
> Task :braillecommon:mergePhoneReleaseConsumerProguardFiles
> Task :braillecommon:prepareLintJarForPublish
> Task :braillecommon:mergePhoneReleaseJavaResource
> Task :braillebrltty:bundlePhoneReleaseAar
> Task :braillebrltty:mapPhoneReleaseSourceSetPaths
> Task :braillecommon:syncPhoneReleaseLibJars
> Task :braillecommon:bundlePhoneReleaseAar
> Task :braillecommon:mapPhoneReleaseSourceSetPaths
> Task :braillecommon:mergePhoneReleaseResources
> Task :braillebrltty:mergePhoneReleaseResources
> Task :braillecommon:verifyPhoneReleaseResources
> Task :braillecommon:assemblePhoneRelease
> Task :brailledisplay:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailledisplay:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailledisplay:extractDeepLinksForAarPhoneRelease
> Task :brailledisplay:extractPhoneReleaseAnnotations
> Task :brailledisplay:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplay:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplay:prepareLintJarForPublish
> Task :braillebrltty:verifyPhoneReleaseResources
> Task :braillebrltty:assemblePhoneRelease
> Task :brailledisplayanalytics:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailledisplay:mergePhoneReleaseJavaResource
> Task :brailledisplayanalytics:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailledisplayanalytics:extractDeepLinksForAarPhoneRelease
> Task :brailledisplay:mapPhoneReleaseSourceSetPaths
> Task :brailledisplayanalytics:extractPhoneReleaseAnnotations
> Task :brailledisplayanalytics:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplayanalytics:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplayanalytics:prepareLintJarForPublish
> Task :brailledisplayanalytics:mergePhoneReleaseJavaResource
> Task :brailledisplayanalytics:syncPhoneReleaseLibJars
> Task :brailledisplayanalytics:bundlePhoneReleaseAar
> Task :brailledisplayanalytics:mapPhoneReleaseSourceSetPaths
> Task :brailledisplay:syncPhoneReleaseLibJars
> Task :brailledisplay:bundlePhoneReleaseAar
> Task :brailledisplayanalytics:mergePhoneReleaseResources
> Task :brailledisplay:mergePhoneReleaseResources
> Task :brailledisplayanalytics:verifyPhoneReleaseResources
> Task :brailledisplayanalytics:assemblePhoneRelease
> Task :brailleime:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailleime:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailleime:extractDeepLinksForAarPhoneRelease
> Task :brailledisplay:verifyPhoneReleaseResources
> Task :brailledisplay:assemblePhoneRelease
> Task :brailleime:mergePhoneReleaseGeneratedProguardFiles
> Task :brailleime:mergePhoneReleaseConsumerProguardFiles
> Task :brailleime:prepareLintJarForPublish
> Task :brailleime:mergePhoneReleaseJavaResource
> Task :brailleime:mapPhoneReleaseSourceSetPaths
> Task :brailleime:mergePhoneReleaseResources
> Task :brailleime:extractPhoneReleaseAnnotations
> Task :brailleime:syncPhoneReleaseLibJars
> Task :brailleime:bundlePhoneReleaseAar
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
```
