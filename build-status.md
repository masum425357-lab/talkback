# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `365e406b0f815c8780295ddde8edd59be24251bb` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T13:21:14Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51067519685 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text

> Task :brailleimeanalytics:extractDeepLinksPhoneRelease

> Task :brailleimeanalytics:processPhoneReleaseManifest
package="com.google.android.accessibility.brailleime.analytics" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailleimeanalytics/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.brailleime.analytics" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailleimeanalytics/src/main/AndroidManifest.xml.

> Task :brailleinterfaces:extractDeepLinksPhoneRelease

> Task :brailleinterfaces:processPhoneReleaseManifest
package="com.google.android.accessibility.braille.interfaces" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/interfaces/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.braille.interfaces" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/interfaces/src/main/AndroidManifest.xml.

> Task :brailletranslate:extractDeepLinksPhoneRelease

> Task :brailletranslate:processPhoneReleaseManifest
package="com.google.android.accessibility.braille.translate" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/translate/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.braille.translate" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/translate/src/main/AndroidManifest.xml.

> Task :materialpreference:extractDeepLinksPhoneRelease

> Task :materialpreference:processPhoneReleaseManifest
package="com.google.android.accessibility.material.preference" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/preference/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.material.preference" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/preference/src/main/AndroidManifest.xml.
/home/runner/work/talkback/talkback/material/preference/src/main/AndroidManifest.xml:4:3-6:39 Warning:
	uses-sdk:targetSdkVersion value (34) specified in the manifest file is ignored. It is overridden by the value declared in the DSL or the variant API, or 1 if not declared/present. Current value is (26).

> Task :materialpreferencecompose:extractDeepLinksPhoneRelease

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
> Task :utils:writePhoneReleaseAarMetadata
> Task :utils:extractDeepLinksPhoneRelease
> Task :utils:processPhoneReleaseManifest
> Task :brailledisplayanalytics:compilePhoneReleaseLibraryResources
> Task :brailleime:compilePhoneReleaseLibraryResources
> Task :createPhoneReleaseCompatibleScreenManifests
> Task :extractDeepLinksPhoneRelease
> Task :materialflags:compilePhoneReleaseJavaWithJavac
> Task :brailleimeanalytics:compilePhoneReleaseLibraryResources
> Task :materialflags:bundleLibCompileToJarPhoneRelease
> Task :materialflags:bundleLibRuntimeToDirPhoneRelease
> Task :materialflags:writePhoneReleaseAarMetadata
> Task :checkPhoneReleaseAarMetadata
> Task :materialflags:extractDeepLinksPhoneRelease
> Task :materialflags:processPhoneReleaseManifest
> Task :processPhoneReleaseMainManifest
> Task :processPhoneReleaseManifest
> Task :processPhoneReleaseManifestForPackage
> Task :brailleinterfaces:compilePhoneReleaseLibraryResources
> Task :brailletranslate:compilePhoneReleaseLibraryResources
> Task :materialflags:compilePhoneReleaseLibraryResources
> Task :materialpreference:compilePhoneReleaseLibraryResources
> Task :materialpreferencecompose:compilePhoneReleaseLibraryResources
> Task :mergePhoneReleaseResources
> Task :utils:compilePhoneReleaseLibraryResources
> Task :talkback:compilePhoneReleaseLibraryResources
> Task :desugarPhoneReleaseFileDependencies
> Task :braillebrltty:preparePhoneReleaseArtProfile
> Task :braillecommon:preparePhoneReleaseArtProfile
> Task :brailledisplay:preparePhoneReleaseArtProfile
> Task :brailledisplayanalytics:preparePhoneReleaseArtProfile
> Task :brailleime:preparePhoneReleaseArtProfile
> Task :brailleimeanalytics:preparePhoneReleaseArtProfile
> Task :brailleinterfaces:preparePhoneReleaseArtProfile
> Task :brailletranslate:preparePhoneReleaseArtProfile
> Task :materialflags:preparePhoneReleaseArtProfile
> Task :materialpreference:preparePhoneReleaseArtProfile
> Task :materialpreferencecompose:preparePhoneReleaseArtProfile
> Task :talkback:preparePhoneReleaseArtProfile
> Task :utils:preparePhoneReleaseArtProfile

> Task :utils:compilePhoneReleaseKotlin
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:55:39 'getter for scale: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:45 'getter for centerX: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:73 'getter for centerY: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:19:35 'getter for defaultDisplay: Display!' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:21:15 'getMetrics(DisplayMetrics!): Unit' is deprecated. Deprecated in Java

> Task :materialflags:bundleLibRuntimeToJarPhoneRelease
> Task :braillebrltty:mergePhoneReleaseShaders
> Task :braillebrltty:compilePhoneReleaseShaders NO-SOURCE
> Task :braillebrltty:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialpreferencecompose:compilePhoneReleaseKotlin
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
> Task :mergePhoneReleaseStartupProfile

> Task :utils:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
Note: /home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/ArrayUtils.java uses unchecked or unsafe operations.
Note: Recompile with -Xlint:unchecked for details.
```
