# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `1315ce06085c487ddcee2af2696813dcc3f9fc0b` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T12:55:59Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51062096225 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :brailletranslate:preparePhoneReleaseArtProfile
> Task :materialflags:preparePhoneReleaseArtProfile
> Task :materialpreference:preparePhoneReleaseArtProfile
> Task :materialpreferencecompose:preparePhoneReleaseArtProfile
> Task :talkback:preparePhoneReleaseArtProfile
> Task :materialflags:bundleLibRuntimeToJarPhoneRelease
> Task :braillebrltty:mergePhoneReleaseShaders
> Task :braillebrltty:compilePhoneReleaseShaders NO-SOURCE
> Task :braillebrltty:generatePhoneReleaseAssets UP-TO-DATE
> Task :braillebrltty:mergePhoneReleaseAssets
> Task :braillecommon:mergePhoneReleaseShaders
> Task :braillecommon:compilePhoneReleaseShaders NO-SOURCE
> Task :braillecommon:generatePhoneReleaseAssets UP-TO-DATE
> Task :braillecommon:mergePhoneReleaseAssets
> Task :brailledisplay:mergePhoneReleaseShaders
> Task :brailledisplay:compilePhoneReleaseShaders NO-SOURCE
> Task :brailledisplay:generatePhoneReleaseAssets UP-TO-DATE
> Task :brailledisplay:mergePhoneReleaseAssets
> Task :brailledisplayanalytics:mergePhoneReleaseShaders
> Task :brailledisplayanalytics:compilePhoneReleaseShaders NO-SOURCE
> Task :brailledisplayanalytics:generatePhoneReleaseAssets UP-TO-DATE
> Task :brailledisplayanalytics:mergePhoneReleaseAssets
> Task :brailleime:mergePhoneReleaseShaders
> Task :brailleime:compilePhoneReleaseShaders NO-SOURCE
> Task :brailleime:generatePhoneReleaseAssets UP-TO-DATE
> Task :brailleime:mergePhoneReleaseAssets
> Task :brailleimeanalytics:mergePhoneReleaseShaders
> Task :brailleimeanalytics:compilePhoneReleaseShaders NO-SOURCE
> Task :brailleimeanalytics:generatePhoneReleaseAssets UP-TO-DATE
> Task :brailleimeanalytics:mergePhoneReleaseAssets
> Task :brailleinterfaces:mergePhoneReleaseShaders
> Task :brailleinterfaces:compilePhoneReleaseShaders NO-SOURCE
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
> Task :materialflags:processPhoneReleaseJavaRes
> Task :braillebrltty:stripPhoneReleaseDebugSymbols
> Task :materialpreferencecompose:compilePhoneReleaseKotlin
> Task :mergePhoneReleaseNativeLibs

> Task :stripPhoneReleaseDebugSymbols
Unable to strip the following libraries, packaging them as they are: libandroidx.graphics.path.so, libbrlttywrap.so, libc++_shared.so, liblouis.so, liblouiswrap.so. Run with --info option to learn more.

> Task :extractPhoneReleaseNativeSymbolTables
> Task :mergePhoneReleaseNativeDebugMetadata NO-SOURCE
> Task :checkPhoneReleaseAarMetadata
> Task :materialpreferencecompose:compilePhoneReleaseJavaWithJavac
> Task :materialpreferencecompose:bundleLibCompileToJarPhoneRelease
> Task :mapPhoneReleaseSourceSetPaths
> Task :materialpreferencecompose:bundleLibRuntimeToDirPhoneRelease
> Task :materialpreferencecompose:bundleLibRuntimeToJarPhoneRelease
> Task :materialpreferencecompose:processPhoneReleaseJavaRes
> Task :braillebrltty:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :braillebrltty:extractDeepLinksForAarPhoneRelease
> Task :braillebrltty:prepareLintJarForPublish
> Task :braillebrltty:mapPhoneReleaseSourceSetPaths
> Task :braillebrltty:mergePhoneReleaseResources

> Task :utils:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
Note: /home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/ArrayUtils.java uses unchecked or unsafe operations.
Note: Recompile with -Xlint:unchecked for details.

> Task :braillecommon:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :braillecommon:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :braillecommon:extractDeepLinksForAarPhoneRelease
> Task :braillecommon:prepareLintJarForPublish
> Task :braillecommon:mapPhoneReleaseSourceSetPaths
> Task :utils:bundleLibCompileToJarPhoneRelease
> Task :utils:bundleLibRuntimeToDirPhoneRelease
> Task :materialpreference:compilePhoneReleaseKotlin NO-SOURCE
> Task :brailleinterfaces:compilePhoneReleaseJavaWithJavac
> Task :brailleinterfaces:bundleLibCompileToJarPhoneRelease

> Task :materialpreference:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailletranslate:compilePhoneReleaseJavaWithJavac
> Task :braillebrltty:verifyPhoneReleaseResources
> Task :brailletranslate:bundleLibRuntimeToDirPhoneRelease
> Task :brailletranslate:bundleLibCompileToJarPhoneRelease
> Task :materialpreference:bundleLibCompileToJarPhoneRelease
> Task :brailleinterfaces:bundleLibRuntimeToDirPhoneRelease
> Task :materialpreference:bundleLibRuntimeToDirPhoneRelease
> Task :mergePhoneReleaseResources
> Task :utils:preparePhoneReleaseArtProfile
> Task :brailletranslate:bundleLibRuntimeToJarPhoneRelease
> Task :brailleinterfaces:bundleLibRuntimeToJarPhoneRelease
> Task :processPhoneReleaseMainManifest
> Task :processPhoneReleaseManifest
> Task :materialpreference:bundleLibRuntimeToJarPhoneRelease
> Task :processPhoneReleaseManifestForPackage
> Task :utils:bundleLibRuntimeToJarPhoneRelease

> Task :braillecommon:compilePhoneReleaseJavaWithJavac
Note: /home/runner/work/talkback/talkback/braille/common/src/phone/java/com/google/android/accessibility/braille/common/FeedbackManager.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :braillecommon:bundleLibCompileToJarPhoneRelease
```
