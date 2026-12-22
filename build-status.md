# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `0ca5e9fa9c60c4bbcf8f72291aca9640dd14ad63` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T10:15:20Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51030701166 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :brailletranslate:extractDeepLinksForAarPhoneRelease
> Task :brailletranslate:extractPhoneReleaseAnnotations
> Task :brailletranslate:mergePhoneReleaseGeneratedProguardFiles
> Task :brailletranslate:mergePhoneReleaseConsumerProguardFiles
> Task :brailletranslate:prepareLintJarForPublish
> Task :brailletranslate:mergePhoneReleaseJavaResource
> Task :brailletranslate:stripPhoneReleaseDebugSymbols
> Task :materialflags:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailletranslate:syncPhoneReleaseLibJars
> Task :materialflags:extractDeepLinksForAarPhoneRelease
> Task :brailletranslate:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :materialflags:extractPhoneReleaseAnnotations
> Task :materialflags:mergePhoneReleaseGeneratedProguardFiles
> Task :materialflags:mergePhoneReleaseConsumerProguardFiles
> Task :materialflags:prepareLintJarForPublish
> Task :materialflags:mergePhoneReleaseJavaResource
> Task :materialflags:syncPhoneReleaseLibJars
> Task :materialflags:bundlePhoneReleaseAar
> Task :materialflags:mapPhoneReleaseSourceSetPaths
> Task :brailletranslate:bundlePhoneReleaseAar
> Task :brailletranslate:mapPhoneReleaseSourceSetPaths
> Task :brailleinterfaces:mergePhoneReleaseResources
> Task :materialflags:mergePhoneReleaseResources
> Task :mergePhoneReleaseJavaResource
> Task :brailletranslate:mergePhoneReleaseResources
> Task :mergePhoneReleaseGlobalSynthetics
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
> Task :brailleinterfaces:verifyPhoneReleaseResources
> Task :brailleinterfaces:assemblePhoneRelease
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
> Task :materialflags:verifyPhoneReleaseResources
> Task :materialflags:assemblePhoneRelease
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
> Task :materialtheme:generatePhoneReleaseRFile
> Task :materialtheme:compilePhoneReleaseKotlin NO-SOURCE
> Task :materialtheme:extractPhoneReleaseAnnotations
> Task :materialpreferencecompose:mergePhoneReleaseResources
> Task :materialtheme:mergePhoneReleaseShaders
> Task :materialtheme:compilePhoneReleaseShaders NO-SOURCE
> Task :materialtheme:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialtheme:mergePhoneReleaseAssets
> Task :materialtheme:javaPreCompilePhoneRelease
> Task :materialpreference:mergePhoneReleaseResources
> Task :materialtheme:compilePhoneReleaseJavaWithJavac
> Task :materialtheme:mergePhoneReleaseGeneratedProguardFiles
> Task :materialtheme:mergePhoneReleaseConsumerProguardFiles
> Task :materialtheme:prepareLintJarForPublish
> Task :materialtheme:preparePhoneReleaseArtProfile

> Task :materialtheme:processPhoneReleaseManifest
package="com.google.android.accessibility.material.theme" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/theme/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.material.theme" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/theme/src/main/AndroidManifest.xml.
/home/runner/work/talkback/talkback/material/theme/src/main/AndroidManifest.xml:4:3-6:39 Warning:
	uses-sdk:targetSdkVersion value (34) specified in the manifest file is ignored. It is overridden by the value declared in the DSL or the variant API, or 1 if not declared/present. Current value is (26).

> Task :materialtheme:processPhoneReleaseJavaRes
> Task :materialtheme:mergePhoneReleaseJavaResource
> Task :materialtheme:syncPhoneReleaseLibJars
> Task :materialtheme:writePhoneReleaseAarMetadata
> Task :materialtheme:bundlePhoneReleaseAar
> Task :materialtheme:mapPhoneReleaseSourceSetPaths
> Task :materialpreferencecompose:verifyPhoneReleaseResources
> Task :materialpreferencecompose:assemblePhoneRelease
> Task :talkback:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :talkback:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :talkback:extractDeepLinksForAarPhoneRelease
> Task :mergeDexPhoneRelease
> Task :materialpreference:verifyPhoneReleaseResources
> Task :materialpreference:assemblePhoneRelease
> Task :talkback:mergePhoneReleaseGeneratedProguardFiles
> Task :talkback:mergePhoneReleaseConsumerProguardFiles
> Task :talkback:prepareLintJarForPublish
> Task :talkback:mergePhoneReleaseJavaResource
> Task :talkback:mapPhoneReleaseSourceSetPaths
> Task :materialtheme:mergePhoneReleaseResources
> Task :compilePhoneReleaseArtProfile

> Task :talkback:extractPhoneReleaseAnnotations
Warning: com.google.android.accessibility.talkback.focusmanagement.FocusProcessorForTapAndTouchExploration.TypingMethod: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)

> Task :materialtheme:verifyPhoneReleaseResources
> Task :materialtheme:assemblePhoneRelease
> Task :utils:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :utils:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :utils:extractDeepLinksForAarPhoneRelease
```
