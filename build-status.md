# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `8cc5493ef2b090429edd7e1c8023fc9789b43202` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T13:56:30Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51074760596 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text

> Task :materialpreferencecompose:processPhoneReleaseManifest
package="com.google.android.accessibility.material.preference.compose" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/preference/compose/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.material.preference.compose" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/preference/compose/src/main/AndroidManifest.xml.
/home/runner/work/talkback/talkback/material/preference/compose/src/main/AndroidManifest.xml:4:3-6:39 Warning:
	uses-sdk:targetSdkVersion value (34) specified in the manifest file is ignored. It is overridden by the value declared in the DSL or the variant API, or 1 if not declared/present. Current value is (26).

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
> Task :utils:extractDeepLinksPhoneRelease
> Task :utils:processPhoneReleaseManifest
> Task :utils:compilePhoneReleaseLibraryResources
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
> Task :utils:preparePhoneReleaseArtProfile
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
> Task :utils:mergePhoneReleaseShaders
> Task :utils:compilePhoneReleaseShaders NO-SOURCE
> Task :utils:generatePhoneReleaseAssets UP-TO-DATE
> Task :utils:mergePhoneReleaseAssets
> Task :braillebrltty:stripPhoneReleaseDebugSymbols
> Task :braillebrltty:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :braillebrltty:extractDeepLinksForAarPhoneRelease
> Task :braillebrltty:prepareLintJarForPublish
> Task :braillebrltty:mapPhoneReleaseSourceSetPaths
> Task :braillebrltty:mergePhoneReleaseResources
> Task :materialflags:compilePhoneReleaseJavaWithJavac
> Task :materialflags:bundleLibCompileToJarPhoneRelease
> Task :utils:compilePhoneReleaseKotlin
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:55:39 'getter for scale: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:45 'getter for centerX: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:73 'getter for centerY: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:19:35 'getter for defaultDisplay: Display!' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:21:15 'getMetrics(DisplayMetrics!): Unit' is deprecated. Deprecated in Java

> Task :mergePhoneReleaseResources
> Task :materialflags:bundleLibRuntimeToDirPhoneRelease
> Task :createPhoneReleaseCompatibleScreenManifests
> Task :extractDeepLinksPhoneRelease
> Task :materialflags:extractDeepLinksPhoneRelease
> Task :materialflags:processPhoneReleaseManifest
> Task :processPhoneReleaseMainManifest
> Task :processPhoneReleaseManifest
> Task :processPhoneReleaseManifestForPackage
> Task :materialflags:compilePhoneReleaseLibraryResources
> Task :materialpreferencecompose:compilePhoneReleaseKotlin
> Task :braillebrltty:verifyPhoneReleaseResources
> Task :desugarPhoneReleaseFileDependencies
> Task :mergePhoneReleaseStartupProfile
> Task :processPhoneReleaseResources
> Task :materialflags:preparePhoneReleaseArtProfile
```
