# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `1b5bb6d4a81baec4a912938ceab1109f69e8915c` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T10:28:56Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51033320355 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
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
> Task :compilePhoneReleaseJavaWithJavac
> Task :brailleime:verifyPhoneReleaseResources
> Task :brailleime:assemblePhoneRelease
> Task :dexBuilderPhoneRelease
> Task :processPhoneReleaseJavaRes
> Task :mergePhoneReleaseGlobalSynthetics
> Task :mergePhoneReleaseJavaResource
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
> Task :brailletranslate:prepareLintJarForPublish
> Task :materialflags:extractPhoneReleaseAnnotations
> Task :materialflags:mergePhoneReleaseGeneratedProguardFiles
> Task :brailletranslate:mergePhoneReleaseJavaResource
> Task :materialflags:mergePhoneReleaseConsumerProguardFiles
> Task :materialflags:prepareLintJarForPublish
> Task :brailletranslate:mapPhoneReleaseSourceSetPaths
> Task :materialflags:mergePhoneReleaseJavaResource
> Task :materialflags:syncPhoneReleaseLibJars
> Task :brailletranslate:syncPhoneReleaseLibJars
> Task :materialflags:bundlePhoneReleaseAar
> Task :materialflags:mapPhoneReleaseSourceSetPaths
> Task :brailletranslate:bundlePhoneReleaseAar
> Task :materialflags:mergePhoneReleaseResources
> Task :brailleinterfaces:verifyPhoneReleaseResources
> Task :brailleinterfaces:assemblePhoneRelease
> Task :materialpreference:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :materialpreference:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :materialpreference:extractDeepLinksForAarPhoneRelease
> Task :materialpreference:extractPhoneReleaseAnnotations
> Task :materialpreference:mergePhoneReleaseGeneratedProguardFiles
> Task :materialpreference:mergePhoneReleaseConsumerProguardFiles
> Task :materialpreference:prepareLintJarForPublish
> Task :materialpreference:mergePhoneReleaseJavaResource
> Task :brailletranslate:mergePhoneReleaseResources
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
> Task :materialpreference:mergePhoneReleaseResources
> Task :materialpreferencecompose:mergePhoneReleaseJavaResource
> Task :brailletranslate:verifyPhoneReleaseResources
> Task :brailletranslate:assemblePhoneRelease
> Task :materialtheme:preBuild UP-TO-DATE
> Task :materialtheme:prePhoneReleaseBuild UP-TO-DATE
> Task :materialpreferencecompose:syncPhoneReleaseLibJars
> Task :materialpreferencecompose:bundlePhoneReleaseAar
> Task :materialpreferencecompose:mapPhoneReleaseSourceSetPaths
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
> Task :mergeDexPhoneRelease
> Task :materialtheme:compilePhoneReleaseKotlin NO-SOURCE
> Task :materialpreferencecompose:mergePhoneReleaseResources
> Task :materialtheme:extractPhoneReleaseAnnotations
> Task :materialtheme:mergePhoneReleaseShaders
> Task :materialtheme:compilePhoneReleaseShaders NO-SOURCE
> Task :materialtheme:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialtheme:mergePhoneReleaseAssets
> Task :materialtheme:javaPreCompilePhoneRelease
> Task :materialtheme:compilePhoneReleaseJavaWithJavac
> Task :materialtheme:mergePhoneReleaseGeneratedProguardFiles
> Task :materialtheme:mergePhoneReleaseConsumerProguardFiles
> Task :materialtheme:prepareLintJarForPublish
> Task :materialpreference:verifyPhoneReleaseResources
> Task :materialpreference:assemblePhoneRelease
> Task :talkback:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :materialtheme:preparePhoneReleaseArtProfile
> Task :talkback:copyPhoneReleaseJniLibsProjectAndLocalJars

> Task :materialtheme:processPhoneReleaseManifest
package="com.google.android.accessibility.material.theme" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/theme/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.material.theme" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/theme/src/main/AndroidManifest.xml.
/home/runner/work/talkback/talkback/material/theme/src/main/AndroidManifest.xml:4:3-6:39 Warning:
	uses-sdk:targetSdkVersion value (34) specified in the manifest file is ignored. It is overridden by the value declared in the DSL or the variant API, or 1 if not declared/present. Current value is (26).

> Task :talkback:extractDeepLinksForAarPhoneRelease
> Task :materialtheme:processPhoneReleaseJavaRes
> Task :materialtheme:mergePhoneReleaseJavaResource
> Task :materialtheme:syncPhoneReleaseLibJars
> Task :materialtheme:writePhoneReleaseAarMetadata
> Task :materialtheme:bundlePhoneReleaseAar
> Task :materialtheme:mapPhoneReleaseSourceSetPaths
> Task :compilePhoneReleaseArtProfile
```
