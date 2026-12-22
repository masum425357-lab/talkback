# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `686b7095a052cb81c9cb4ae05b82c7291ba5f4c4` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T21:30:51Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51173779142 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :brailledisplay:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplay:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplay:prepareLintJarForPublish
> Task :braillebrltty:verifyPhoneReleaseResources
> Task :brailledisplay:mergePhoneReleaseJavaResource
> Task :braillebrltty:assemblePhoneRelease
> Task :brailledisplayanalytics:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailledisplayanalytics:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailledisplayanalytics:extractDeepLinksForAarPhoneRelease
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
> Task :brailleimeanalytics:mergePhoneReleaseResources
> Task :brailleime:verifyPhoneReleaseResources
> Task :brailleime:assemblePhoneRelease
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
> Task :brailleinterfaces:mergePhoneReleaseResources
> Task :brailleimeanalytics:verifyPhoneReleaseResources
> Task :brailleimeanalytics:assemblePhoneRelease
> Task :brailletranslate:stripPhoneReleaseDebugSymbols
> Task :brailletranslate:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailletranslate:extractDeepLinksForAarPhoneRelease
> Task :brailletranslate:extractPhoneReleaseAnnotations
> Task :brailletranslate:mergePhoneReleaseGeneratedProguardFiles
> Task :brailletranslate:mergePhoneReleaseConsumerProguardFiles
> Task :brailletranslate:prepareLintJarForPublish
> Task :brailletranslate:mergePhoneReleaseJavaResource
> Task :brailletranslate:syncPhoneReleaseLibJars
> Task :brailletranslate:bundlePhoneReleaseAar
> Task :brailletranslate:mapPhoneReleaseSourceSetPaths
> Task :brailleinterfaces:verifyPhoneReleaseResources
> Task :brailleinterfaces:assemblePhoneRelease
> Task :materialflags:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :materialflags:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :materialflags:extractDeepLinksForAarPhoneRelease
> Task :materialflags:extractPhoneReleaseAnnotations
> Task :materialflags:mergePhoneReleaseGeneratedProguardFiles
> Task :materialflags:mergePhoneReleaseConsumerProguardFiles
> Task :materialflags:prepareLintJarForPublish
> Task :brailletranslate:mergePhoneReleaseResources
> Task :materialflags:mergePhoneReleaseJavaResource
> Task :materialflags:syncPhoneReleaseLibJars
> Task :materialflags:bundlePhoneReleaseAar
> Task :materialflags:mapPhoneReleaseSourceSetPaths
> Task :materialflags:mergePhoneReleaseResources
> Task :brailletranslate:verifyPhoneReleaseResources
> Task :brailletranslate:assemblePhoneRelease
> Task :materialpreference:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :materialpreference:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :materialpreference:extractDeepLinksForAarPhoneRelease
> Task :materialpreference:extractPhoneReleaseAnnotations
> Task :materialpreference:mergePhoneReleaseGeneratedProguardFiles
> Task :materialpreference:mergePhoneReleaseConsumerProguardFiles
> Task :materialpreference:prepareLintJarForPublish
> Task :materialpreference:mergePhoneReleaseJavaResource
> Task :materialpreference:syncPhoneReleaseLibJars
> Task :materialpreference:bundlePhoneReleaseAar
> Task :materialpreference:mapPhoneReleaseSourceSetPaths
> Task :materialflags:verifyPhoneReleaseResources
> Task :materialflags:assemblePhoneRelease
> Task :materialpreferencecompose:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :materialpreferencecompose:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :materialpreferencecompose:extractDeepLinksForAarPhoneRelease
> Task :materialpreferencecompose:extractPhoneReleaseAnnotations
> Task :materialpreferencecompose:mergePhoneReleaseGeneratedProguardFiles
> Task :materialpreferencecompose:mergePhoneReleaseConsumerProguardFiles
> Task :materialpreferencecompose:prepareLintJarForPublish
> Task :materialpreferencecompose:mergePhoneReleaseJavaResource
> Task :materialpreferencecompose:syncPhoneReleaseLibJars
> Task :materialpreferencecompose:bundlePhoneReleaseAar
> Task :materialpreferencecompose:mapPhoneReleaseSourceSetPaths
> Task :materialpreference:mergePhoneReleaseResources
> Task :materialpreferencecompose:mergePhoneReleaseResources
```
