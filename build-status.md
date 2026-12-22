# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `6825a4b7b35d03fa0fa22df204789c95cb229541` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T22:15:19Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51183242915 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :checkPhoneReleaseAarMetadata
> Task :createPhoneReleaseCompatibleScreenManifests
> Task :extractDeepLinksPhoneRelease
> Task :braillebrltty:extractDeepLinksPhoneRelease
> Task :mergePhoneReleaseResources
> Task :braillecommon:extractDeepLinksPhoneRelease

> Task :braillebrltty:processPhoneReleaseManifest
package="com.google.android.accessibility.braille.brltty" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brltty/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.braille.brltty" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brltty/src/main/AndroidManifest.xml.

> Task :braillecommon:processPhoneReleaseManifest
package="com.google.android.accessibility.braille.common" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/common/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.braille.common" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/common/src/main/AndroidManifest.xml.

> Task :brailledisplay:extractDeepLinksPhoneRelease
> Task :brailledisplayanalytics:extractDeepLinksPhoneRelease

> Task :brailledisplayanalytics:processPhoneReleaseManifest
package="com.google.android.accessibility.braille.brailledisplay.analytics" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailledisplayanalytics/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.braille.brailledisplay.analytics" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailledisplayanalytics/src/main/AndroidManifest.xml.

> Task :brailleime:extractDeepLinksPhoneRelease

> Task :brailledisplay:processPhoneReleaseManifest
package="com.google.android.accessibility.braille.brailledisplay" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailledisplay/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.braille.brailledisplay" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailledisplay/src/main/AndroidManifest.xml.

> Task :brailleimeanalytics:extractDeepLinksPhoneRelease

> Task :brailleime:processPhoneReleaseManifest
package="com.google.android.accessibility.brailleime" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailleime/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.brailleime" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailleime/src/main/AndroidManifest.xml.

> Task :brailleimeanalytics:processPhoneReleaseManifest
package="com.google.android.accessibility.brailleime.analytics" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailleimeanalytics/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.brailleime.analytics" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brailleimeanalytics/src/main/AndroidManifest.xml.

> Task :brailleinterfaces:extractDeepLinksPhoneRelease
> Task :brailletranslate:extractDeepLinksPhoneRelease

> Task :brailleinterfaces:processPhoneReleaseManifest
package="com.google.android.accessibility.braille.interfaces" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/interfaces/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.braille.interfaces" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/interfaces/src/main/AndroidManifest.xml.

> Task :brailletranslate:processPhoneReleaseManifest
package="com.google.android.accessibility.braille.translate" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/translate/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.braille.translate" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/translate/src/main/AndroidManifest.xml.

> Task :materialflags:extractDeepLinksPhoneRelease
> Task :materialpreference:extractDeepLinksPhoneRelease
> Task :materialflags:processPhoneReleaseManifest
> Task :materialpreferencecompose:extractDeepLinksPhoneRelease

> Task :materialpreference:processPhoneReleaseManifest
package="com.google.android.accessibility.material.preference" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/preference/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.material.preference" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/preference/src/main/AndroidManifest.xml.
/home/runner/work/talkback/talkback/material/preference/src/main/AndroidManifest.xml:4:3-6:39 Warning:
	uses-sdk:targetSdkVersion value (34) specified in the manifest file is ignored. It is overridden by the value declared in the DSL or the variant API, or 1 if not declared/present. Current value is (26).

> Task :talkback:extractDeepLinksPhoneRelease

> Task :materialpreferencecompose:processPhoneReleaseManifest
package="com.google.android.accessibility.material.preference.compose" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/preference/compose/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.material.preference.compose" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/preference/compose/src/main/AndroidManifest.xml.
/home/runner/work/talkback/talkback/material/preference/compose/src/main/AndroidManifest.xml:4:3-6:39 Warning:
	uses-sdk:targetSdkVersion value (34) specified in the manifest file is ignored. It is overridden by the value declared in the DSL or the variant API, or 1 if not declared/present. Current value is (26).

> Task :utils:extractDeepLinksPhoneRelease
> Task :utils:processPhoneReleaseManifest

> Task :talkback:processPhoneReleaseManifest
package="com.google.android.accessibility.talkback" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/talkback/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.talkback" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/talkback/src/main/AndroidManifest.xml.

> Task :braillebrltty:compilePhoneReleaseLibraryResources
> Task :braillecommon:compilePhoneReleaseLibraryResources
> Task :processPhoneReleaseMainManifest
> Task :brailledisplay:compilePhoneReleaseLibraryResources
> Task :processPhoneReleaseManifest
> Task :brailledisplayanalytics:compilePhoneReleaseLibraryResources
> Task :processPhoneReleaseManifestForPackage
> Task :brailleimeanalytics:compilePhoneReleaseLibraryResources
> Task :brailleinterfaces:compilePhoneReleaseLibraryResources
> Task :brailleime:compilePhoneReleaseLibraryResources
> Task :materialflags:compilePhoneReleaseLibraryResources
> Task :brailletranslate:compilePhoneReleaseLibraryResources
> Task :materialpreference:compilePhoneReleaseLibraryResources
> Task :materialpreferencecompose:compilePhoneReleaseLibraryResources
> Task :utils:compilePhoneReleaseLibraryResources
> Task :talkback:compilePhoneReleaseLibraryResources
> Task :desugarPhoneReleaseFileDependencies
> Task :mergePhoneReleaseStartupProfile
> Task :talkback:bundleLibCompileToJarPhoneRelease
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
> Task :talkback:bundleLibRuntimeToJarPhoneRelease
> Task :processPhoneReleaseResources
```
