# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `2a561c7bd05756945e851d03edf38e9fd9e5f8f1` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T05:09:54Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/50978016211 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :brailledisplay:extractDeepLinksPhoneRelease

> Task :brailledisplay:processPhoneReleaseManifest
package="com.google.android.accessibility.braille.brailledisplay" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailledisplay/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.braille.brailledisplay" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailledisplay/src/main/AndroidManifest.xml.

> Task :brailledisplayanalytics:extractDeepLinksPhoneRelease

> Task :brailledisplayanalytics:processPhoneReleaseManifest
package="com.google.android.accessibility.braille.brailledisplay.analytics" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailledisplayanalytics/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.braille.brailledisplay.analytics" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailledisplayanalytics/src/main/AndroidManifest.xml.

> Task :brailleime:extractDeepLinksPhoneRelease

> Task :brailleime:processPhoneReleaseManifest
package="com.google.android.accessibility.brailleime" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailleime/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.brailleime" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailleime/src/main/AndroidManifest.xml.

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
> Task :brailledisplayanalytics:compilePhoneReleaseLibraryResources
> Task :brailleime:compilePhoneReleaseLibraryResources
> Task :utils:javaPreCompilePhoneRelease
> Task :utils:writePhoneReleaseAarMetadata
> Task :utils:extractDeepLinksPhoneRelease
> Task :utils:processPhoneReleaseManifest
> Task :brailleimeanalytics:compilePhoneReleaseLibraryResources
> Task :brailleinterfaces:compilePhoneReleaseLibraryResources
> Task :brailletranslate:compilePhoneReleaseLibraryResources
> Task :materialpreference:compilePhoneReleaseLibraryResources
> Task :materialpreferencecompose:compilePhoneReleaseLibraryResources
> Task :talkback:compilePhoneReleaseLibraryResources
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
> Task :materialflags:compilePhoneReleaseJavaWithJavac
> Task :braillebrltty:mergePhoneReleaseShaders
> Task :materialflags:bundleLibCompileToJarPhoneRelease
> Task :materialflags:bundleLibRuntimeToDirPhoneRelease
> Task :checkPhoneReleaseAarMetadata
> Task :createPhoneReleaseCompatibleScreenManifests
> Task :extractDeepLinksPhoneRelease
> Task :materialflags:extractDeepLinksPhoneRelease
> Task :materialflags:processPhoneReleaseManifest

> Task :utils:compilePhoneReleaseKotlin
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:55:39 'getter for scale: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:45 'getter for centerX: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:73 'getter for centerY: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:19:35 'getter for defaultDisplay: Display!' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:21:15 'getMetrics(DisplayMetrics!): Unit' is deprecated. Deprecated in Java

> Task :processPhoneReleaseMainManifest
> Task :processPhoneReleaseManifest
> Task :processPhoneReleaseManifestForPackage
> Task :materialflags:compilePhoneReleaseLibraryResources
> Task :desugarPhoneReleaseFileDependencies
> Task :mergePhoneReleaseStartupProfile
> Task :mergePhoneReleaseResources
> Task :materialflags:preparePhoneReleaseArtProfile
```
