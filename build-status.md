# Build status

| Field | Value |
|---|---|
| State | succeeded |
| Current step | completed |
| Commit | `2bcef2cf7fa81d6ef87466f807be207c768ca2a8` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T13:04:33Z |
| APK | `./build/outputs/apk/phone/release/Masum-Screen-Reader-TfPu_release_16_2-2026_12_22_1301.apk` |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51063713927 |

## What is happening
APK built successfully. Uploading artifact and creating release.

## Build log tail (last 120 lines)
```text
> Task :materialpreferencecompose:bundlePhoneReleaseAar
> Task :materialpreferencecompose:mapPhoneReleaseSourceSetPaths
> Task :materialtheme:preBuild UP-TO-DATE
> Task :materialtheme:prePhoneReleaseBuild UP-TO-DATE
> Task :materialtheme:mergePhoneReleaseJniLibFolders
> Task :materialtheme:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :materialtheme:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :materialtheme:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :materialtheme:generatePhoneReleaseResValues
> Task :materialtheme:extractDeepLinksForAarPhoneRelease
> Task :materialtheme:checkKotlinGradlePluginConfigurationErrors
> Task :materialtheme:generatePhoneReleaseBuildConfig
> Task :materialtheme:generatePhoneReleaseResources
> Task :materialtheme:mergePhoneReleaseShaders
> Task :materialtheme:compilePhoneReleaseShaders NO-SOURCE
> Task :materialtheme:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialtheme:mergePhoneReleaseAssets
> Task :materialtheme:javaPreCompilePhoneRelease
> Task :materialtheme:prepareLintJarForPublish
> Task :materialtheme:preparePhoneReleaseArtProfile

> Task :materialtheme:processPhoneReleaseManifest
package="com.google.android.accessibility.material.theme" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/theme/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.material.theme" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/material/theme/src/main/AndroidManifest.xml.
/home/runner/work/talkback/talkback/material/theme/src/main/AndroidManifest.xml:4:3-6:39 Warning:
	uses-sdk:targetSdkVersion value (34) specified in the manifest file is ignored. It is overridden by the value declared in the DSL or the variant API, or 1 if not declared/present. Current value is (26).

> Task :materialtheme:writePhoneReleaseAarMetadata
> Task :materialtheme:mapPhoneReleaseSourceSetPaths
> Task :talkback:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :talkback:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :talkback:extractDeepLinksForAarPhoneRelease
> Task :brailletranslate:verifyPhoneReleaseResources
> Task :brailletranslate:assemblePhoneRelease
> Task :materialflags:mergePhoneReleaseResources
> Task :materialpreference:mergePhoneReleaseResources
> Task :materialpreferencecompose:mergePhoneReleaseResources

> Task :talkback:extractPhoneReleaseAnnotations
Warning: com.google.android.accessibility.talkback.focusmanagement.FocusProcessorForTapAndTouchExploration.TypingMethod: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.talkback.imagecaption.Request.ErrorCode: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.talkback.selector.SelectorController.GranularityType: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)

> Task :materialpreference:verifyPhoneReleaseResources
> Task :materialpreference:assemblePhoneRelease
> Task :materialflags:verifyPhoneReleaseResources
> Task :materialflags:assemblePhoneRelease
> Task :materialtheme:packagePhoneReleaseResources
> Task :talkback:mergePhoneReleaseGeneratedProguardFiles
> Task :materialtheme:parsePhoneReleaseLocalResources
> Task :talkback:mergePhoneReleaseConsumerProguardFiles
> Task :talkback:prepareLintJarForPublish
> Task :talkback:mergePhoneReleaseJavaResource
> Task :talkback:mapPhoneReleaseSourceSetPaths
> Task :materialpreferencecompose:verifyPhoneReleaseResources
> Task :materialpreferencecompose:assemblePhoneRelease
> Task :utils:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :utils:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :utils:extractDeepLinksForAarPhoneRelease

> Task :talkback:extractPhoneReleaseAnnotations
Warning: com.google.android.accessibility.talkback.trainingcommon.NavigationButtonBar.ButtonType: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.talkback.preference.base.KeyboardShortcutDialogPreference.SequenceKeyModeState: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)

> Task :utils:mergePhoneReleaseGeneratedProguardFiles
> Task :utils:mergePhoneReleaseConsumerProguardFiles
> Task :utils:prepareLintJarForPublish
> Task :utils:mergePhoneReleaseJavaResource
> Task :utils:mapPhoneReleaseSourceSetPaths
> Task :materialtheme:mergePhoneReleaseResources
> Task :materialtheme:generatePhoneReleaseRFile
> Task :materialtheme:compilePhoneReleaseKotlin NO-SOURCE
> Task :materialtheme:extractPhoneReleaseAnnotations
> Task :materialtheme:compilePhoneReleaseJavaWithJavac
> Task :materialtheme:mergePhoneReleaseGeneratedProguardFiles
> Task :materialtheme:mergePhoneReleaseConsumerProguardFiles
> Task :materialtheme:processPhoneReleaseJavaRes
> Task :materialtheme:mergePhoneReleaseJavaResource
> Task :materialtheme:syncPhoneReleaseLibJars
> Task :materialtheme:bundlePhoneReleaseAar
> Task :utils:mergePhoneReleaseResources

> Task :utils:extractPhoneReleaseAnnotations
Warning: com.google.android.accessibility.utils.material.ButtonIconType.IconType: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.utils.monitor.InputModeTracker.InputMode: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.utils.Performance.StageId: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.utils.Performance.EventTypeId: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.utils.Performance.TalkBackHint: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.utils.Performance.ChangeLocaleAction: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.utils.volumebutton.VolumeButtonPatternDetector.ButtonSequence: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.utils.volumebutton.VolumeButtonPatternDetector.ButtonsUsed: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)

> Task :utils:syncPhoneReleaseLibJars
> Task :utils:bundlePhoneReleaseAar
> Task :materialtheme:verifyPhoneReleaseResources
> Task :materialtheme:assemblePhoneRelease
> Task :utils:verifyPhoneReleaseResources
> Task :utils:assemblePhoneRelease
> Task :talkback:mergePhoneReleaseResources
> Task :talkback:syncPhoneReleaseLibJars
> Task :talkback:bundlePhoneReleaseAar
> Task :talkback:verifyPhoneReleaseResources
> Task :talkback:assemblePhoneRelease

[Incubating] Problems report is available at: file:///home/runner/work/talkback/talkback/build/reports/problems/problems-report.html

Deprecated Gradle features were used in this build, making it incompatible with Gradle 9.0.

You can use '--warning-mode all' to show the individual deprecation warnings and determine if they come from your own scripts or plugins.

For more on this, please refer to https://docs.gradle.org/8.13/userguide/command_line_interface.html#sec:command_line_warnings in the Gradle documentation.

BUILD SUCCESSFUL in 3m 57s
522 actionable tasks: 522 executed

#### find . -name *.apk
./build/outputs/apk/phone/release/Masum-Screen-Reader-TfPu_release_16_2-2026_12_22_1301.apk

#### Build took this many seconds: 239
```
