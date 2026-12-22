# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `8cc5493ef2b090429edd7e1c8023fc9789b43202` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T13:58:21Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51074760596 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :mergePhoneReleaseGlobalSynthetics
> Task :brailleime:mapPhoneReleaseSourceSetPaths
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
> Task :mergePhoneReleaseJavaResource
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
> Task :brailleimeanalytics:mergePhoneReleaseResources
> Task :brailleime:mergePhoneReleaseResources
> Task :brailleinterfaces:verifyPhoneReleaseResources
> Task :brailleinterfaces:assemblePhoneRelease
> Task :brailletranslate:stripPhoneReleaseDebugSymbols
> Task :brailleimeanalytics:verifyPhoneReleaseResources
> Task :brailleimeanalytics:assemblePhoneRelease
> Task :brailletranslate:extractDeepLinksForAarPhoneRelease
> Task :brailletranslate:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :materialflags:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :materialflags:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :materialflags:extractDeepLinksForAarPhoneRelease
> Task :brailletranslate:extractPhoneReleaseAnnotations
> Task :brailletranslate:mergePhoneReleaseGeneratedProguardFiles
> Task :brailletranslate:mergePhoneReleaseConsumerProguardFiles
> Task :materialflags:extractPhoneReleaseAnnotations
> Task :brailletranslate:prepareLintJarForPublish
> Task :materialflags:mergePhoneReleaseGeneratedProguardFiles
> Task :brailletranslate:mergePhoneReleaseJavaResource
> Task :materialflags:mergePhoneReleaseConsumerProguardFiles
> Task :materialflags:prepareLintJarForPublish
> Task :materialflags:mergePhoneReleaseJavaResource
> Task :materialflags:syncPhoneReleaseLibJars
> Task :brailletranslate:mapPhoneReleaseSourceSetPaths
> Task :brailletranslate:syncPhoneReleaseLibJars
> Task :materialflags:bundlePhoneReleaseAar
> Task :materialflags:mapPhoneReleaseSourceSetPaths
> Task :brailletranslate:bundlePhoneReleaseAar
> Task :brailleime:verifyPhoneReleaseResources
> Task :brailleime:assemblePhoneRelease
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
> Task :mergeDexPhoneRelease
> Task :materialflags:mergePhoneReleaseResources
> Task :brailletranslate:mergePhoneReleaseResources
> Task :materialpreference:mergePhoneReleaseResources
> Task :compilePhoneReleaseArtProfile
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
> Task :brailletranslate:verifyPhoneReleaseResources
> Task :brailletranslate:assemblePhoneRelease
> Task :materialtheme:preBuild UP-TO-DATE
> Task :materialtheme:prePhoneReleaseBuild UP-TO-DATE
> Task :materialtheme:mergePhoneReleaseJniLibFolders
> Task :materialtheme:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :materialtheme:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :materialtheme:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :materialtheme:generatePhoneReleaseResValues
> Task :materialtheme:extractDeepLinksForAarPhoneRelease
> Task :materialtheme:checkKotlinGradlePluginConfigurationErrors
> Task :materialtheme:generatePhoneReleaseBuildConfig
> Task :materialtheme:generatePhoneReleaseResources
> Task :materialtheme:packagePhoneReleaseResources
> Task :materialtheme:parsePhoneReleaseLocalResources
> Task :materialpreference:verifyPhoneReleaseResources
> Task :materialpreference:assemblePhoneRelease
> Task :materialtheme:generatePhoneReleaseRFile
> Task :talkback:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :talkback:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :talkback:extractDeepLinksForAarPhoneRelease
> Task :packagePhoneRelease
> Task :createPhoneReleaseApkListingFileRedirect
> Task :assemblePhoneRelease
> Task :utils:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :utils:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :utils:extractDeepLinksForAarPhoneRelease
> Task :materialpreferencecompose:mergePhoneReleaseResources
> Task :materialtheme:mergePhoneReleaseShaders
> Task :materialtheme:compilePhoneReleaseKotlin NO-SOURCE
> Task :materialtheme:extractPhoneReleaseAnnotations
> Task :materialtheme:compilePhoneReleaseShaders NO-SOURCE
> Task :materialtheme:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialtheme:mergePhoneReleaseAssets
> Task :materialtheme:javaPreCompilePhoneRelease
```
