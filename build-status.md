# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `e9367bda376dcd33f6e7eff1ef318fe626ee7799` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T04:12:39Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/50969405111 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :brailleinterfaces:bundleLibCompileToJarPhoneRelease
> Task :brailletranslate:stripPhoneReleaseDebugSymbols
> Task :brailleinterfaces:mergePhoneReleaseGeneratedProguardFiles
> Task :brailleinterfaces:exportPhoneReleaseConsumerProguardFiles
> Task :brailleinterfaces:bundleLibRuntimeToJarPhoneRelease
> Task :brailleinterfaces:processPhoneReleaseJavaRes
> Task :brailleinterfaces:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :brailleinterfaces:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailleinterfaces:extractDeepLinksForAarPhoneRelease
> Task :brailleimeanalytics:mergePhoneReleaseResources
> Task :brailletranslate:compilePhoneReleaseJavaWithJavac
> Task :brailletranslate:bundleLibCompileToJarPhoneRelease

> Task :braillecommon:compilePhoneReleaseJavaWithJavac
Note: /home/runner/work/talkback/talkback/braille/common/src/phone/java/com/google/android/accessibility/braille/common/FeedbackManager.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailleime:verifyPhoneReleaseResources
> Task :braillecommon:bundleLibCompileToJarPhoneRelease
> Task :brailletranslate:mergePhoneReleaseGeneratedProguardFiles
> Task :brailletranslate:exportPhoneReleaseConsumerProguardFiles
> Task :brailletranslate:bundleLibRuntimeToJarPhoneRelease
> Task :brailletranslate:processPhoneReleaseJavaRes
> Task :braillecommon:mergePhoneReleaseGeneratedProguardFiles
> Task :brailleimeanalytics:verifyPhoneReleaseResources
> Task :brailletranslate:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :brailletranslate:extractDeepLinksForAarPhoneRelease
> Task :brailledisplayanalytics:compilePhoneReleaseJavaWithJavac
> Task :brailledisplayanalytics:bundleLibCompileToJarPhoneRelease
> Task :brailledisplayanalytics:mergePhoneReleaseGeneratedProguardFiles
> Task :brailledisplayanalytics:exportPhoneReleaseConsumerProguardFiles
> Task :braillecommon:exportPhoneReleaseConsumerProguardFiles
> Task :braillecommon:bundleLibRuntimeToJarPhoneRelease
> Task :brailledisplayanalytics:bundleLibRuntimeToJarPhoneRelease
> Task :braillecommon:processPhoneReleaseJavaRes
> Task :brailledisplayanalytics:processPhoneReleaseJavaRes
> Task :brailleimeanalytics:compilePhoneReleaseJavaWithJavac
> Task :brailleimeanalytics:bundleLibCompileToJarPhoneRelease

> Task :braillebrltty:compilePhoneReleaseJavaWithJavac
Note: /home/runner/work/talkback/talkback/braille/brltty/src/phone/java/com/google/android/accessibility/braille/brltty/BluetoothConnection.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :braillebrltty:bundleLibCompileToJarPhoneRelease

> Task :brailleime:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailleime:bundleLibCompileToJarPhoneRelease
> Task :brailleime:mergePhoneReleaseGeneratedProguardFiles
> Task :brailleime:exportPhoneReleaseConsumerProguardFiles
> Task :brailleimeanalytics:mergePhoneReleaseGeneratedProguardFiles
> Task :brailleimeanalytics:exportPhoneReleaseConsumerProguardFiles
> Task :braillebrltty:mergePhoneReleaseGeneratedProguardFiles
> Task :braillebrltty:exportPhoneReleaseConsumerProguardFiles
> Task :braillebrltty:bundleLibRuntimeToJarPhoneRelease
> Task :brailleime:bundleLibRuntimeToJarPhoneRelease
> Task :brailleimeanalytics:bundleLibRuntimeToJarPhoneRelease
> Task :braillebrltty:processPhoneReleaseJavaRes
> Task :brailleime:processPhoneReleaseJavaRes
> Task :brailleimeanalytics:processPhoneReleaseJavaRes

> Task :brailledisplay:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailledisplay:bundleLibCompileToJarPhoneRelease
> Task :brailleinterfaces:extractPhoneReleaseAnnotations
> Task :brailledisplay:mergePhoneReleaseGeneratedProguardFiles
> Task :braillebrltty:extractPhoneReleaseAnnotations
> Task :braillecommon:extractPhoneReleaseAnnotations
> Task :brailledisplay:exportPhoneReleaseConsumerProguardFiles
> Task :braillecommon:mergePhoneReleaseConsumerProguardFiles
> Task :braillebrltty:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplay:bundleLibRuntimeToJarPhoneRelease
> Task :brailledisplay:processPhoneReleaseJavaRes
> Task :brailledisplay:extractPhoneReleaseAnnotations
> Task :brailledisplay:mergePhoneReleaseConsumerProguardFiles
> Task :braillecommon:mergePhoneReleaseJavaResource
> Task :braillebrltty:mergePhoneReleaseJavaResource
> Task :brailledisplay:mergePhoneReleaseJavaResource
> Task :braillebrltty:syncPhoneReleaseLibJars
> Task :braillecommon:syncPhoneReleaseLibJars
> Task :brailledisplay:syncPhoneReleaseLibJars
> Task :braillecommon:bundlePhoneReleaseAar
> Task :braillecommon:assemblePhoneRelease
> Task :braillebrltty:bundlePhoneReleaseAar
> Task :braillebrltty:assemblePhoneRelease
> Task :brailledisplayanalytics:extractPhoneReleaseAnnotations
> Task :brailledisplayanalytics:mergePhoneReleaseConsumerProguardFiles
> Task :brailledisplayanalytics:mergePhoneReleaseJavaResource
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
> Task :brailledisplay:bundlePhoneReleaseAar
> Task :brailledisplay:assemblePhoneRelease
> Task :brailleinterfaces:prepareLintJarForPublish
> Task :brailleinterfaces:mergePhoneReleaseJavaResource
> Task :brailletranslate:extractPhoneReleaseAnnotations
> Task :brailleinterfaces:syncPhoneReleaseLibJars
> Task :brailletranslate:mergePhoneReleaseConsumerProguardFiles
> Task :brailletranslate:prepareLintJarForPublish
> Task :brailletranslate:mergePhoneReleaseJavaResource
> Task :brailletranslate:syncPhoneReleaseLibJars
> Task :brailleinterfaces:bundlePhoneReleaseAar
> Task :brailleinterfaces:mapPhoneReleaseSourceSetPaths
> Task :brailletranslate:bundlePhoneReleaseAar
> Task :brailletranslate:mapPhoneReleaseSourceSetPaths
> Task :brailletranslate:mergePhoneReleaseResources
> Task :brailleinterfaces:mergePhoneReleaseResources
```
