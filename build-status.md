# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `17b54cae5bf764dce16b9853c41560ce2434abf6` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T00:52:50Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/50938791251 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :brailleimeanalytics:syncPhoneReleaseLibJars
> Task :brailleimeanalytics:bundlePhoneReleaseAar

> Task :talkback:compilePhoneReleaseKotlin
w: file:///home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/actor/gemini/ui/ImageQnAChatController.kt:55:39 Enum argument can be null in Java, but exhaustive when contains no null branch

> Task :brailleime:verifyPhoneReleaseResources
> Task :brailleinterfaces:extractPhoneReleaseAnnotations
> Task :brailleinterfaces:mergePhoneReleaseConsumerProguardFiles
> Task :brailleinterfaces:mergePhoneReleaseJavaResource
> Task :brailleinterfaces:syncPhoneReleaseLibJars
> Task :brailleinterfaces:bundlePhoneReleaseAar
> Task :brailleimeanalytics:verifyPhoneReleaseResources
> Task :brailleimeanalytics:assemblePhoneRelease
> Task :brailletranslate:extractPhoneReleaseAnnotations
> Task :brailletranslate:mergePhoneReleaseConsumerProguardFiles
> Task :brailletranslate:mergePhoneReleaseJavaResource
> Task :brailletranslate:syncPhoneReleaseLibJars
> Task :brailletranslate:bundlePhoneReleaseAar

> Task :talkback:compilePhoneReleaseJavaWithJavac
/home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/Feedback.java:2459: warning: [AutoValueMutable] An @AutoValue property that is a primitive array returns the original array, which can therefore be modified by the caller. If this is OK, you can suppress this warning with @SuppressWarnings("mutable"). Otherwise, you should replace the property with an immutable type, perhaps a simple wrapper around the original array.
    public abstract byte[] imageBytes();
                           ^

> Task :brailleinterfaces:verifyPhoneReleaseResources
> Task :brailleinterfaces:assemblePhoneRelease
> Task :materialflags:mergePhoneReleaseConsumerProguardFiles
> Task :materialflags:prepareLintJarForPublish
> Task :materialflags:mergePhoneReleaseJavaResource
> Task :materialflags:syncPhoneReleaseLibJars
> Task :materialflags:bundlePhoneReleaseAar
> Task :materialflags:mapPhoneReleaseSourceSetPaths
> Task :brailleime:extractPhoneReleaseAnnotations
> Task :brailleime:syncPhoneReleaseLibJars
> Task :brailleime:bundlePhoneReleaseAar
> Task :brailleime:assemblePhoneRelease
> Task :materialpreference:extractPhoneReleaseAnnotations
> Task :materialpreference:mergePhoneReleaseConsumerProguardFiles
> Task :materialpreference:mergePhoneReleaseJavaResource
> Task :materialpreference:syncPhoneReleaseLibJars
> Task :materialpreference:bundlePhoneReleaseAar
> Task :materialpreferencecompose:mergePhoneReleaseConsumerProguardFiles
> Task :materialpreferencecompose:prepareLintJarForPublish
> Task :materialpreferencecompose:mergePhoneReleaseJavaResource
> Task :brailletranslate:verifyPhoneReleaseResources
> Task :brailletranslate:assemblePhoneRelease
> Task :materialpreferencecompose:syncPhoneReleaseLibJars
> Task :materialtheme:mergePhoneReleaseShaders
> Task :materialtheme:compilePhoneReleaseShaders NO-SOURCE
> Task :materialtheme:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialpreferencecompose:bundlePhoneReleaseAar
> Task :materialtheme:mergePhoneReleaseAssets
> Task :materialpreferencecompose:mapPhoneReleaseSourceSetPaths
> Task :materialtheme:javaPreCompilePhoneRelease
> Task :materialflags:mergePhoneReleaseResources
> Task :materialtheme:compilePhoneReleaseJavaWithJavac
> Task :materialtheme:mergePhoneReleaseGeneratedProguardFiles
> Task :materialtheme:mergePhoneReleaseConsumerProguardFiles
> Task :materialtheme:prepareLintJarForPublish
> Task :materialtheme:preparePhoneReleaseArtProfile

> Task :materialtheme:processPhoneReleaseManifest
package="com.google.android.accessibility.material.theme" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/theme/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.material.theme" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/theme/src/main/AndroidManifest.xml.
/home/runner/work/talkback/talkback/material/theme/src/main/AndroidManifest.xml:4:3-6:39 Warning:
	uses-sdk:targetSdkVersion value (34) specified in the manifest file is ignored. It is overridden by the value declared in the DSL or the variant API, or 1 if not declared/present. Current value is (26).

> Task :materialflags:compilePhoneReleaseLibraryResources
> Task :materialpreferencecompose:mergePhoneReleaseResources
> Task :materialflags:verifyPhoneReleaseResources
> Task :materialflags:assemblePhoneRelease
> Task :materialtheme:processPhoneReleaseJavaRes
> Task :materialtheme:mergePhoneReleaseJavaResource
> Task :materialtheme:syncPhoneReleaseLibJars
> Task :materialtheme:writePhoneReleaseAarMetadata
> Task :materialtheme:bundlePhoneReleaseAar
> Task :materialtheme:mapPhoneReleaseSourceSetPaths
> Task :materialpreferencecompose:verifyPhoneReleaseResources
> Task :materialpreferencecompose:assemblePhoneRelease
> Task :brailledisplay:compilePhoneReleaseLibraryResources
> Task :materialpreference:verifyPhoneReleaseResources
> Task :materialpreference:assemblePhoneRelease
> Task :materialpreference:compilePhoneReleaseLibraryResources
> Task :utils:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :utils:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :utils:extractDeepLinksForAarPhoneRelease
> Task :materialtheme:mergePhoneReleaseResources

> Task :talkback:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
1 warning

> Task :brailleime:compilePhoneReleaseLibraryResources
> Task :utils:mergePhoneReleaseConsumerProguardFiles
> Task :utils:prepareLintJarForPublish
> Task :utils:mergePhoneReleaseJavaResource
> Task :utils:mapPhoneReleaseSourceSetPaths
> Task :talkback:mergePhoneReleaseGeneratedProguardFiles
> Task :talkback:exportPhoneReleaseConsumerProguardFiles
> Task :talkback:bundleLibCompileToJarPhoneRelease
> Task :materialtheme:verifyPhoneReleaseResources
> Task :talkback:bundleLibRuntimeToJarPhoneRelease
> Task :talkback:processPhoneReleaseJavaRes
> Task :materialtheme:assemblePhoneRelease
> Task :talkback:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :utils:mergePhoneReleaseResources
> Task :talkback:extractDeepLinksForAarPhoneRelease
> Task :talkback:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :compilePhoneReleaseJavaWithJavac

> Task :utils:extractPhoneReleaseAnnotations
Warning: com.google.android.accessibility.utils.material.ButtonIconType.IconType: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.utils.monitor.InputModeTracker.InputMode: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.utils.Performance.StageId: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.utils.Performance.EventTypeId: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.utils.Performance.TalkBackHint: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.utils.Performance.ChangeLocaleAction: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
```
