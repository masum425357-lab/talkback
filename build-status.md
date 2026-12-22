# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `6adcfd45cd54f6e5e7dddbc52e737453d03396a9` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T00:26:00Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/50934480129 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :brailledisplay:preparePhoneReleaseArtProfile
> Task :brailledisplayanalytics:preparePhoneReleaseArtProfile
> Task :brailleime:preparePhoneReleaseArtProfile
> Task :brailleimeanalytics:preparePhoneReleaseArtProfile
> Task :brailleinterfaces:preparePhoneReleaseArtProfile
> Task :brailletranslate:preparePhoneReleaseArtProfile
> Task :materialpreference:preparePhoneReleaseArtProfile
> Task :materialpreferencecompose:preparePhoneReleaseArtProfile
> Task :talkback:preparePhoneReleaseArtProfile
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
> Task :braillebrltty:stripPhoneReleaseDebugSymbols
> Task :braillebrltty:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :braillebrltty:extractDeepLinksForAarPhoneRelease
> Task :braillebrltty:prepareLintJarForPublish
> Task :braillebrltty:mapPhoneReleaseSourceSetPaths
> Task :checkPhoneReleaseDuplicateClasses
> Task :materialflags:generatePhoneReleaseRFile
> Task :utils:checkKotlinGradlePluginConfigurationErrors
> Task :utils:generatePhoneReleaseBuildConfig
> Task :utils:javaPreCompilePhoneRelease
> Task :materialflags:compilePhoneReleaseKotlin NO-SOURCE
> Task :utils:generatePhoneReleaseRFile
> Task :materialflags:javaPreCompilePhoneRelease
> Task :brailleinterfaces:generatePhoneReleaseRFile
> Task :mergePhoneReleaseNativeLibs

> Task :stripPhoneReleaseDebugSymbols
Unable to strip the following libraries, packaging them as they are: libandroidx.graphics.path.so, libbrlttywrap.so, libc++_shared.so, liblouis.so, liblouiswrap.so. Run with --info option to learn more.

> Task :brailletranslate:generatePhoneReleaseRFile
> Task :braillebrltty:mergePhoneReleaseResources
> Task :extractPhoneReleaseNativeSymbolTables
> Task :braillecommon:generatePhoneReleaseRFile
> Task :mergePhoneReleaseNativeDebugMetadata NO-SOURCE
> Task :brailledisplayanalytics:generatePhoneReleaseRFile
> Task :braillebrltty:generatePhoneReleaseRFile
> Task :brailleimeanalytics:generatePhoneReleaseRFile
> Task :brailledisplay:generatePhoneReleaseRFile
> Task :brailleime:generatePhoneReleaseRFile
> Task :generatePhoneReleaseBuildConfig
> Task :javaPreCompilePhoneRelease
> Task :generatePhoneReleaseResValues
> Task :mapPhoneReleaseSourceSetPaths
> Task :generatePhoneReleaseResources
> Task :materialpreferencecompose:generatePhoneReleaseRFile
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
> Task :utils:writePhoneReleaseAarMetadata
> Task :utils:extractDeepLinksPhoneRelease

> Task :utils:processPhoneReleaseManifest
package="com.google.android.accessibility.utils" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/utils/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.utils" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/utils/src/main/AndroidManifest.xml.

> Task :utils:preparePhoneReleaseArtProfile
> Task :utils:mergePhoneReleaseShaders
> Task :utils:compilePhoneReleaseShaders NO-SOURCE
> Task :utils:generatePhoneReleaseAssets UP-TO-DATE
> Task :utils:mergePhoneReleaseAssets
> Task :utils:compilePhoneReleaseLibraryResources
> Task :materialflags:compilePhoneReleaseJavaWithJavac
> Task :materialflags:bundleLibCompileToJarPhoneRelease
```
