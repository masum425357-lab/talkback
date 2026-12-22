# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `17b54cae5bf764dce16b9853c41560ce2434abf6` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T00:52:23Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/50938791251 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :materialflags:javaPreCompilePhoneRelease
> Task :braillecommon:generatePhoneReleaseRFile
> Task :materialpreferencecompose:generatePhoneReleaseRFile
> Task :braillebrltty:generatePhoneReleaseRFile
> Task :brailledisplayanalytics:generatePhoneReleaseRFile
> Task :brailleimeanalytics:generatePhoneReleaseRFile
> Task :brailledisplay:generatePhoneReleaseRFile
> Task :brailleime:generatePhoneReleaseRFile
> Task :generatePhoneReleaseBuildConfig
> Task :javaPreCompilePhoneRelease
> Task :generatePhoneReleaseResValues
> Task :mapPhoneReleaseSourceSetPaths
> Task :generatePhoneReleaseResources
> Task :materialpreference:generatePhoneReleaseRFile
> Task :talkback:generatePhoneReleaseRFile
> Task :braillecommon:compilePhoneReleaseLibraryResources
> Task :brailleinterfaces:compilePhoneReleaseLibraryResources
> Task :brailletranslate:compilePhoneReleaseLibraryResources
> Task :braillecommon:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :braillecommon:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :braillecommon:extractDeepLinksForAarPhoneRelease
> Task :braillecommon:prepareLintJarForPublish
> Task :braillecommon:mapPhoneReleaseSourceSetPaths
> Task :braillecommon:mergePhoneReleaseResources
> Task :brailledisplay:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailledisplay:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailledisplay:extractDeepLinksForAarPhoneRelease
> Task :brailledisplay:prepareLintJarForPublish
> Task :braillebrltty:compilePhoneReleaseLibraryResources
> Task :brailledisplay:mapPhoneReleaseSourceSetPaths
> Task :brailledisplay:mergePhoneReleaseResources
> Task :materialflags:compilePhoneReleaseJavaWithJavac
> Task :utils:writePhoneReleaseAarMetadata
> Task :materialflags:mergePhoneReleaseGeneratedProguardFiles
> Task :materialflags:exportPhoneReleaseConsumerProguardFiles
> Task :materialflags:bundleLibCompileToJarPhoneRelease

> Task :utils:compilePhoneReleaseKotlin
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:55:39 'getter for scale: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:45 'getter for centerX: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:73 'getter for centerY: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:19:35 'getter for defaultDisplay: Display!' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:21:15 'getMetrics(DisplayMetrics!): Unit' is deprecated. Deprecated in Java

> Task :materialflags:writePhoneReleaseAarMetadata
> Task :mergePhoneReleaseResources
> Task :materialflags:extractDeepLinksPhoneRelease
> Task :materialflags:processPhoneReleaseManifest
> Task :materialflags:preparePhoneReleaseArtProfile
> Task :materialflags:bundleLibRuntimeToJarPhoneRelease
> Task :materialflags:processPhoneReleaseJavaRes
> Task :checkPhoneReleaseAarMetadata
> Task :createPhoneReleaseCompatibleScreenManifests
> Task :extractDeepLinksPhoneRelease
> Task :materialflags:mergePhoneReleaseShaders
> Task :materialflags:compilePhoneReleaseShaders NO-SOURCE
> Task :materialflags:generatePhoneReleaseAssets UP-TO-DATE
> Task :extractProguardFiles
> Task :materialflags:mergePhoneReleaseAssets
> Task :mergePhoneReleaseStartupProfile
> Task :brailledisplayanalytics:compilePhoneReleaseLibraryResources
> Task :brailledisplayanalytics:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :mergePhoneReleaseShaders
> Task :brailledisplayanalytics:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailledisplayanalytics:extractDeepLinksForAarPhoneRelease
> Task :compilePhoneReleaseShaders NO-SOURCE
> Task :generatePhoneReleaseAssets UP-TO-DATE
> Task :brailledisplayanalytics:prepareLintJarForPublish
> Task :brailledisplayanalytics:mapPhoneReleaseSourceSetPaths
> Task :extractPhoneReleaseVersionControlInfo
> Task :collectPhoneReleaseDependencies
> Task :sdkPhoneReleaseDependencyData
> Task :validateSigningPhoneRelease
> Task :writePhoneReleaseAppMetadata
> Task :writePhoneReleaseSigningConfigVersions
> Task :brailleime:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailleime:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailleime:extractDeepLinksForAarPhoneRelease
> Task :brailleime:prepareLintJarForPublish
> Task :brailleime:mapPhoneReleaseSourceSetPaths
> Task :materialpreferencecompose:compilePhoneReleaseKotlin
> Task :materialpreferencecompose:compilePhoneReleaseJavaWithJavac
> Task :brailledisplayanalytics:mergePhoneReleaseResources
> Task :brailleimeanalytics:compilePhoneReleaseLibraryResources
> Task :materialpreferencecompose:bundleLibCompileToJarPhoneRelease
> Task :materialpreferencecompose:mergePhoneReleaseGeneratedProguardFiles
> Task :brailleimeanalytics:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :materialpreferencecompose:exportPhoneReleaseConsumerProguardFiles
> Task :brailleimeanalytics:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :materialpreferencecompose:bundleLibRuntimeToJarPhoneRelease
> Task :brailleimeanalytics:extractDeepLinksForAarPhoneRelease
> Task :brailleimeanalytics:prepareLintJarForPublish
> Task :materialpreferencecompose:processPhoneReleaseJavaRes
> Task :brailleimeanalytics:mapPhoneReleaseSourceSetPaths
> Task :brailleinterfaces:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailleinterfaces:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailleinterfaces:extractDeepLinksForAarPhoneRelease
> Task :brailleinterfaces:prepareLintJarForPublish
> Task :brailleinterfaces:mapPhoneReleaseSourceSetPaths
> Task :brailleime:mergePhoneReleaseResources
> Task :brailletranslate:stripPhoneReleaseDebugSymbols
> Task :brailletranslate:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailletranslate:extractDeepLinksForAarPhoneRelease
> Task :brailletranslate:prepareLintJarForPublish
> Task :brailletranslate:mapPhoneReleaseSourceSetPaths
> Task :brailleinterfaces:mergePhoneReleaseResources
> Task :materialflags:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :materialflags:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :materialflags:extractDeepLinksForAarPhoneRelease
> Task :brailleimeanalytics:mergePhoneReleaseResources
> Task :materialpreference:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :materialpreference:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :materialpreference:extractDeepLinksForAarPhoneRelease
> Task :materialpreference:prepareLintJarForPublish
> Task :materialpreference:mapPhoneReleaseSourceSetPaths
> Task :brailletranslate:mergePhoneReleaseResources
> Task :materialpreferencecompose:compilePhoneReleaseLibraryResources
> Task :materialpreferencecompose:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :materialpreferencecompose:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :materialpreferencecompose:extractDeepLinksForAarPhoneRelease
```
