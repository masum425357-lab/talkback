# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `a61347d31f70836edb16be5a06cd950a62ef5da6` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T00:34:29Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/50935751214 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :utils:exportPhoneReleaseConsumerProguardFiles
> Task :brailleinterfaces:bundleLibRuntimeToJarPhoneRelease
> Task :materialpreference:bundleLibRuntimeToJarPhoneRelease
> Task :brailletranslate:compilePhoneReleaseJavaWithJavac
> Task :brailletranslate:bundleLibCompileToJarPhoneRelease
> Task :brailledisplayanalytics:verifyPhoneReleaseResources
> Task :brailleinterfaces:processPhoneReleaseJavaRes
> Task :utils:bundleLibRuntimeToJarPhoneRelease
> Task :brailletranslate:mergePhoneReleaseGeneratedProguardFiles
> Task :brailletranslate:exportPhoneReleaseConsumerProguardFiles
> Task :materialpreference:processPhoneReleaseJavaRes
> Task :brailletranslate:bundleLibRuntimeToJarPhoneRelease
> Task :brailletranslate:processPhoneReleaseJavaRes
> Task :utils:processPhoneReleaseJavaRes
> Task :brailleinterfaces:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailleinterfaces:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailleinterfaces:extractDeepLinksForAarPhoneRelease

> Task :braillecommon:compilePhoneReleaseJavaWithJavac
Note: /home/runner/work/talkback/talkback/braille/common/src/phone/java/com/google/android/accessibility/braille/common/FeedbackManager.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :braillecommon:bundleLibCompileToJarPhoneRelease
> Task :brailleimeanalytics:verifyPhoneReleaseResources
> Task :brailledisplayanalytics:compilePhoneReleaseJavaWithJavac
> Task :brailledisplayanalytics:bundleLibCompileToJarPhoneRelease
> Task :brailleime:verifyPhoneReleaseResources

> Task :braillebrltty:compilePhoneReleaseJavaWithJavac
Note: /home/runner/work/talkback/talkback/braille/brltty/src/phone/java/com/google/android/accessibility/braille/brltty/BluetoothConnection.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailledisplayanalytics:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplayanalytics:exportPhoneReleaseConsumerProguardFiles
> Task :braillecommon:mergePhoneReleaseGeneratedProguardFiles
> Task :braillebrltty:mergePhoneReleaseGeneratedProguardFiles
> Task :braillebrltty:bundleLibCompileToJarPhoneRelease
> Task :braillebrltty:exportPhoneReleaseConsumerProguardFiles
> Task :braillecommon:exportPhoneReleaseConsumerProguardFiles
> Task :braillebrltty:bundleLibRuntimeToJarPhoneRelease
> Task :braillecommon:bundleLibRuntimeToJarPhoneRelease
> Task :brailledisplayanalytics:bundleLibRuntimeToJarPhoneRelease
> Task :braillebrltty:processPhoneReleaseJavaRes
> Task :braillecommon:processPhoneReleaseJavaRes
> Task :brailledisplayanalytics:processPhoneReleaseJavaRes
> Task :brailleimeanalytics:compilePhoneReleaseJavaWithJavac
> Task :brailleimeanalytics:bundleLibCompileToJarPhoneRelease

> Task :brailledisplay:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailledisplay:bundleLibCompileToJarPhoneRelease
> Task :brailledisplay:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplay:exportPhoneReleaseConsumerProguardFiles
> Task :brailleimeanalytics:mergePhoneReleaseGeneratedProguardFiles
> Task :brailleimeanalytics:exportPhoneReleaseConsumerProguardFiles
> Task :brailledisplay:bundleLibRuntimeToJarPhoneRelease
> Task :brailleimeanalytics:bundleLibRuntimeToJarPhoneRelease
> Task :brailledisplay:processPhoneReleaseJavaRes
> Task :brailleimeanalytics:processPhoneReleaseJavaRes

> Task :brailleime:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailleime:bundleLibCompileToJarPhoneRelease
> Task :brailleinterfaces:extractPhoneReleaseAnnotations
> Task :brailleime:mergePhoneReleaseGeneratedProguardFiles
> Task :braillebrltty:extractPhoneReleaseAnnotations
> Task :braillecommon:extractPhoneReleaseAnnotations
> Task :braillebrltty:mergePhoneReleaseConsumerProguardFiles
> Task :braillecommon:mergePhoneReleaseConsumerProguardFiles
> Task :brailleime:exportPhoneReleaseConsumerProguardFiles
> Task :brailleime:bundleLibRuntimeToJarPhoneRelease
> Task :brailleime:processPhoneReleaseJavaRes
> Task :brailledisplay:extractPhoneReleaseAnnotations
> Task :brailledisplay:mergePhoneReleaseConsumerProguardFiles
> Task :braillecommon:mergePhoneReleaseJavaResource
> Task :braillebrltty:mergePhoneReleaseJavaResource
> Task :brailledisplay:mergePhoneReleaseJavaResource
> Task :braillebrltty:syncPhoneReleaseLibJars
> Task :braillecommon:syncPhoneReleaseLibJars
> Task :braillebrltty:bundlePhoneReleaseAar
> Task :braillebrltty:assemblePhoneRelease
> Task :brailledisplayanalytics:extractPhoneReleaseAnnotations
> Task :brailledisplayanalytics:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplayanalytics:mergePhoneReleaseJavaResource
> Task :brailledisplay:syncPhoneReleaseLibJars
> Task :braillecommon:bundlePhoneReleaseAar
> Task :braillecommon:assemblePhoneRelease
> Task :brailledisplayanalytics:syncPhoneReleaseLibJars
> Task :brailledisplayanalytics:bundlePhoneReleaseAar
> Task :brailledisplayanalytics:assemblePhoneRelease
> Task :brailleime:mergePhoneReleaseConsumerProguardFiles
> Task :brailleime:mergePhoneReleaseJavaResource
> Task :brailleimeanalytics:extractPhoneReleaseAnnotations
> Task :brailleimeanalytics:mergePhoneReleaseConsumerProguardFiles
> Task :brailleimeanalytics:mergePhoneReleaseJavaResource
> Task :brailleimeanalytics:syncPhoneReleaseLibJars
> Task :brailleimeanalytics:bundlePhoneReleaseAar
> Task :brailleimeanalytics:assemblePhoneRelease
> Task :brailleinterfaces:mergePhoneReleaseConsumerProguardFiles
> Task :brailleinterfaces:prepareLintJarForPublish
> Task :brailleinterfaces:mergePhoneReleaseJavaResource
> Task :brailledisplay:bundlePhoneReleaseAar
> Task :brailledisplay:assemblePhoneRelease
> Task :brailleinterfaces:syncPhoneReleaseLibJars
> Task :brailleinterfaces:bundlePhoneReleaseAar
> Task :brailletranslate:stripPhoneReleaseDebugSymbols
> Task :brailletranslate:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailletranslate:extractDeepLinksForAarPhoneRelease
> Task :brailleinterfaces:mapPhoneReleaseSourceSetPaths
> Task :brailletranslate:extractPhoneReleaseAnnotations
> Task :brailletranslate:mergePhoneReleaseConsumerProguardFiles
> Task :brailletranslate:prepareLintJarForPublish
> Task :brailletranslate:mergePhoneReleaseJavaResource
> Task :brailletranslate:syncPhoneReleaseLibJars
> Task :brailletranslate:bundlePhoneReleaseAar
> Task :brailletranslate:mapPhoneReleaseSourceSetPaths
```
