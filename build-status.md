# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `9f742cdc0f6de543501740926a8eddb723d7f117` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T22:08:02Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51181514053 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
w: file:///home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/actor/gemini/ui/ImageQnAChatController.kt:55:39 Enum argument can be null in Java, but exhaustive when contains no null branch

> Task :talkback:compilePhoneReleaseJavaWithJavac
/home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/Feedback.java:2459: warning: [AutoValueMutable] An @AutoValue property that is a primitive array returns the original array, which can therefore be modified by the caller. If this is OK, you can suppress this warning with @SuppressWarnings("mutable"). Otherwise, you should replace the property with an immutable type, perhaps a simple wrapper around the original array.
    public abstract byte[] imageBytes();
                           ^
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
1 warning

> Task :talkback:bundleLibRuntimeToDirPhoneRelease
> Task :mergePhoneReleaseResources
> Task :createPhoneReleaseCompatibleScreenManifests
> Task :extractDeepLinksPhoneRelease
> Task :braillebrltty:extractDeepLinksPhoneRelease

> Task :braillebrltty:processPhoneReleaseManifest
package="com.google.android.accessibility.braille.brltty" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brltty/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.braille.brltty" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brltty/src/main/AndroidManifest.xml.

> Task :braillecommon:extractDeepLinksPhoneRelease

> Task :braillecommon:processPhoneReleaseManifest
package="com.google.android.accessibility.braille.common" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/common/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.braille.common" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/common/src/main/AndroidManifest.xml.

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

> Task :materialflags:extractDeepLinksPhoneRelease
> Task :materialflags:processPhoneReleaseManifest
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

> Task :utils:extractDeepLinksPhoneRelease
> Task :utils:processPhoneReleaseManifest
> Task :processPhoneReleaseMainManifest
> Task :processPhoneReleaseManifest
> Task :processPhoneReleaseManifestForPackage
> Task :braillebrltty:compilePhoneReleaseLibraryResources
> Task :braillecommon:compilePhoneReleaseLibraryResources
> Task :brailledisplay:compilePhoneReleaseLibraryResources
> Task :brailledisplayanalytics:compilePhoneReleaseLibraryResources
> Task :brailleime:compilePhoneReleaseLibraryResources
> Task :brailleimeanalytics:compilePhoneReleaseLibraryResources
> Task :brailleinterfaces:compilePhoneReleaseLibraryResources
> Task :brailletranslate:compilePhoneReleaseLibraryResources
> Task :materialflags:compilePhoneReleaseLibraryResources
> Task :materialpreference:compilePhoneReleaseLibraryResources
> Task :materialpreferencecompose:compilePhoneReleaseLibraryResources
> Task :talkback:compilePhoneReleaseLibraryResources
> Task :utils:compilePhoneReleaseLibraryResources
> Task :talkback:bundleLibCompileToJarPhoneRelease
> Task :desugarPhoneReleaseFileDependencies
> Task :mergePhoneReleaseStartupProfile
> Task :processPhoneReleaseResources
> Task :mergeExtDexPhoneRelease
```
