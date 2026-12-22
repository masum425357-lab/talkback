# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `310841c00599541850e656641c7c3d087b7a726f` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T06:17:54Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/50988435432 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text

> Task :talkback:extractDeepLinksPhoneRelease

> Task :talkback:processPhoneReleaseManifest
package="com.google.android.accessibility.talkback" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/talkback/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.talkback" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/talkback/src/main/AndroidManifest.xml.

> Task :braillebrltty:compilePhoneReleaseLibraryResources
> Task :braillecommon:compilePhoneReleaseLibraryResources
> Task :brailledisplay:compilePhoneReleaseLibraryResources
> Task :brailledisplayanalytics:compilePhoneReleaseLibraryResources
> Task :brailleime:compilePhoneReleaseLibraryResources
> Task :brailleimeanalytics:compilePhoneReleaseLibraryResources
> Task :brailleinterfaces:compilePhoneReleaseLibraryResources
> Task :brailletranslate:compilePhoneReleaseLibraryResources
> Task :materialpreference:compilePhoneReleaseLibraryResources
> Task :materialpreferencecompose:compilePhoneReleaseLibraryResources
> Task :talkback:compilePhoneReleaseLibraryResources
> Task :braillebrltty:preparePhoneReleaseArtProfile
> Task :braillecommon:preparePhoneReleaseArtProfile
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
> Task :utils:generatePhoneReleaseRFile
> Task :braillebrltty:mapPhoneReleaseSourceSetPaths
> Task :utils:checkKotlinGradlePluginConfigurationErrors
> Task :utils:generatePhoneReleaseBuildConfig
> Task :utils:javaPreCompilePhoneRelease
> Task :materialflags:javaPreCompilePhoneRelease
> Task :materialflags:writePhoneReleaseAarMetadata
> Task :utils:writePhoneReleaseAarMetadata
> Task :materialflags:extractDeepLinksPhoneRelease
> Task :materialflags:processPhoneReleaseManifest
> Task :utils:extractDeepLinksPhoneRelease
> Task :utils:processPhoneReleaseManifest
> Task :materialflags:compilePhoneReleaseLibraryResources
> Task :utils:compilePhoneReleaseLibraryResources
> Task :materialflags:generatePhoneReleaseRFile
> Task :checkPhoneReleaseDuplicateClasses
> Task :materialflags:compilePhoneReleaseKotlin NO-SOURCE
> Task :brailleinterfaces:generatePhoneReleaseRFile
> Task :mergePhoneReleaseNativeLibs
> Task :brailletranslate:generatePhoneReleaseRFile

> Task :stripPhoneReleaseDebugSymbols
Unable to strip the following libraries, packaging them as they are: libandroidx.graphics.path.so, libbrlttywrap.so, libc++_shared.so, liblouis.so, liblouiswrap.so. Run with --info option to learn more.

> Task :braillecommon:generatePhoneReleaseRFile
> Task :extractPhoneReleaseNativeSymbolTables
> Task :mergePhoneReleaseNativeDebugMetadata NO-SOURCE
> Task :braillebrltty:generatePhoneReleaseRFile
> Task :brailledisplayanalytics:generatePhoneReleaseRFile
> Task :brailleimeanalytics:generatePhoneReleaseRFile
> Task :brailledisplay:generatePhoneReleaseRFile
> Task :materialpreferencecompose:generatePhoneReleaseRFile
> Task :brailleime:generatePhoneReleaseRFile
> Task :generatePhoneReleaseBuildConfig
> Task :javaPreCompilePhoneRelease
> Task :materialpreference:generatePhoneReleaseRFile
> Task :checkPhoneReleaseAarMetadata
> Task :generatePhoneReleaseResValues
> Task :mapPhoneReleaseSourceSetPaths
> Task :generatePhoneReleaseResources
> Task :talkback:generatePhoneReleaseRFile
> Task :braillebrltty:mergePhoneReleaseResources
```
