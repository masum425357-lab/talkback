# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `e3d7ece2a1405907c5b4b618e87ade80bc4fd7d2` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T18:54:04Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51140820823 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :brailleinterfaces:generatePhoneReleaseAssets UP-TO-DATE
> Task :brailleinterfaces:mergePhoneReleaseAssets
> Task :brailletranslate:mergePhoneReleaseShaders
> Task :brailletranslate:compilePhoneReleaseShaders NO-SOURCE
> Task :brailletranslate:generatePhoneReleaseAssets UP-TO-DATE
> Task :brailletranslate:mergePhoneReleaseAssets
> Task :materialflags:mergePhoneReleaseShaders
> Task :materialflags:compilePhoneReleaseShaders NO-SOURCE
> Task :materialflags:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialflags:mergePhoneReleaseAssets
> Task :materialpreference:mergePhoneReleaseShaders
> Task :materialpreference:compilePhoneReleaseShaders NO-SOURCE
> Task :materialpreference:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialpreference:mergePhoneReleaseAssets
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
> Task :packagePhoneRelease
> Task :createPhoneReleaseApkListingFileRedirect
> Task :assemblePhoneRelease
> Task :braillecommon:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :braillecommon:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :braillecommon:extractDeepLinksForAarPhoneRelease
> Task :braillebrltty:extractPhoneReleaseAnnotations
> Task :braillebrltty:mergePhoneReleaseGeneratedProguardFiles
> Task :braillecommon:extractPhoneReleaseAnnotations
> Task :braillebrltty:mergePhoneReleaseConsumerProguardFiles
> Task :braillecommon:mergePhoneReleaseGeneratedProguardFiles
> Task :braillecommon:mergePhoneReleaseConsumerProguardFiles
> Task :braillebrltty:prepareLintJarForPublish
> Task :braillecommon:prepareLintJarForPublish
> Task :braillecommon:mergePhoneReleaseJavaResource
> Task :braillebrltty:mergePhoneReleaseJavaResource
> Task :braillebrltty:mapPhoneReleaseSourceSetPaths
> Task :braillebrltty:syncPhoneReleaseLibJars
> Task :braillecommon:syncPhoneReleaseLibJars
> Task :braillecommon:bundlePhoneReleaseAar
> Task :braillecommon:mapPhoneReleaseSourceSetPaths
> Task :braillebrltty:bundlePhoneReleaseAar
> Task :braillebrltty:mergePhoneReleaseResources
> Task :braillecommon:mergePhoneReleaseResources
> Task :braillebrltty:verifyPhoneReleaseResources
> Task :braillebrltty:assemblePhoneRelease
> Task :brailledisplay:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :braillecommon:verifyPhoneReleaseResources
> Task :braillecommon:assemblePhoneRelease
> Task :brailledisplay:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailledisplayanalytics:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailledisplay:extractDeepLinksForAarPhoneRelease
> Task :brailledisplayanalytics:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailledisplayanalytics:extractDeepLinksForAarPhoneRelease
> Task :brailledisplayanalytics:extractPhoneReleaseAnnotations
> Task :brailledisplayanalytics:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplayanalytics:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplay:extractPhoneReleaseAnnotations
> Task :brailledisplayanalytics:prepareLintJarForPublish
> Task :brailledisplay:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplay:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplayanalytics:mergePhoneReleaseJavaResource
> Task :brailledisplay:prepareLintJarForPublish
> Task :brailledisplayanalytics:syncPhoneReleaseLibJars
> Task :brailledisplay:mergePhoneReleaseJavaResource
> Task :brailledisplayanalytics:bundlePhoneReleaseAar
> Task :brailledisplayanalytics:mapPhoneReleaseSourceSetPaths
> Task :brailledisplay:syncPhoneReleaseLibJars
> Task :brailledisplay:bundlePhoneReleaseAar
> Task :brailledisplay:mapPhoneReleaseSourceSetPaths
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
```
