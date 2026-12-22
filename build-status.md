# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `365e406b0f815c8780295ddde8edd59be24251bb` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T13:22:36Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51067519685 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :materialpreferencecompose:extractDeepLinksForAarPhoneRelease
> Task :materialpreferencecompose:extractPhoneReleaseAnnotations
> Task :materialpreferencecompose:mergePhoneReleaseGeneratedProguardFiles
> Task :materialpreference:extractPhoneReleaseAnnotations
> Task :materialpreference:mergePhoneReleaseGeneratedProguardFiles
> Task :materialpreference:mergePhoneReleaseConsumerProguardFiles
> Task :materialpreference:prepareLintJarForPublish
> Task :materialpreferencecompose:mergePhoneReleaseConsumerProguardFiles
> Task :materialpreferencecompose:prepareLintJarForPublish
> Task :materialpreference:mergePhoneReleaseJavaResource
> Task :materialpreference:mapPhoneReleaseSourceSetPaths
> Task :materialpreference:syncPhoneReleaseLibJars
> Task :materialpreference:bundlePhoneReleaseAar
> Task :materialpreferencecompose:mergePhoneReleaseJavaResource
> Task :materialpreferencecompose:syncPhoneReleaseLibJars
> Task :materialflags:mergePhoneReleaseResources
> Task :materialpreferencecompose:bundlePhoneReleaseAar
> Task :materialpreferencecompose:mapPhoneReleaseSourceSetPaths
> Task :materialpreferencecompose:mergePhoneReleaseResources
> Task :materialpreference:mergePhoneReleaseResources
> Task :materialflags:verifyPhoneReleaseResources
> Task :materialflags:assemblePhoneRelease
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
> Task :materialtheme:packagePhoneReleaseResources
> Task :materialpreferencecompose:verifyPhoneReleaseResources
> Task :materialtheme:parsePhoneReleaseLocalResources
> Task :materialpreferencecompose:assemblePhoneRelease
> Task :talkback:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :talkback:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :talkback:extractDeepLinksForAarPhoneRelease
> Task :materialpreference:verifyPhoneReleaseResources
> Task :materialpreference:assemblePhoneRelease
> Task :talkback:mergePhoneReleaseGeneratedProguardFiles
> Task :talkback:mergePhoneReleaseConsumerProguardFiles
> Task :talkback:prepareLintJarForPublish
> Task :materialtheme:generatePhoneReleaseRFile
> Task :materialtheme:mergePhoneReleaseShaders
> Task :materialtheme:compilePhoneReleaseKotlin NO-SOURCE
> Task :talkback:mergePhoneReleaseJavaResource
> Task :materialtheme:extractPhoneReleaseAnnotations
> Task :materialtheme:compilePhoneReleaseShaders NO-SOURCE
> Task :materialtheme:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialtheme:mergePhoneReleaseAssets
> Task :materialtheme:javaPreCompilePhoneRelease
> Task :talkback:mapPhoneReleaseSourceSetPaths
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

> Task :materialtheme:processPhoneReleaseJavaRes
> Task :materialtheme:mergePhoneReleaseJavaResource
> Task :materialtheme:syncPhoneReleaseLibJars
> Task :materialtheme:writePhoneReleaseAarMetadata
> Task :materialtheme:bundlePhoneReleaseAar
> Task :materialtheme:mapPhoneReleaseSourceSetPaths
> Task :materialtheme:mergePhoneReleaseResources
> Task :mergeDexPhoneRelease
> Task :materialtheme:verifyPhoneReleaseResources
> Task :materialtheme:assemblePhoneRelease
> Task :utils:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :utils:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :utils:extractDeepLinksForAarPhoneRelease

> Task :talkback:extractPhoneReleaseAnnotations
Warning: com.google.android.accessibility.talkback.focusmanagement.FocusProcessorForTapAndTouchExploration.TypingMethod: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.talkback.imagecaption.Request.ErrorCode: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.talkback.selector.SelectorController.GranularityType: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.talkback.trainingcommon.NavigationButtonBar.ButtonType: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.talkback.preference.base.KeyboardShortcutDialogPreference.SequenceKeyModeState: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)

> Task :compilePhoneReleaseArtProfile

> Task :utils:extractPhoneReleaseAnnotations
Warning: com.google.android.accessibility.utils.material.ButtonIconType.IconType: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.utils.monitor.InputModeTracker.InputMode: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.utils.Performance.StageId: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.utils.Performance.EventTypeId: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.utils.Performance.TalkBackHint: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.utils.Performance.ChangeLocaleAction: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)

> Task :utils:mergePhoneReleaseGeneratedProguardFiles
> Task :utils:mergePhoneReleaseConsumerProguardFiles
> Task :utils:prepareLintJarForPublish
> Task :utils:mergePhoneReleaseJavaResource
> Task :utils:mapPhoneReleaseSourceSetPaths

> Task :utils:extractPhoneReleaseAnnotations
Warning: com.google.android.accessibility.utils.volumebutton.VolumeButtonPatternDetector.ButtonSequence: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)
Warning: com.google.android.accessibility.utils.volumebutton.VolumeButtonPatternDetector.ButtonsUsed: The typedef annotation should have @Retention(RetentionPolicy.SOURCE)

> Task :talkback:mergePhoneReleaseResources
> Task :packagePhoneRelease
> Task :createPhoneReleaseApkListingFileRedirect
> Task :assemblePhoneRelease
> Task :utils:mergePhoneReleaseResources
> Task :talkback:syncPhoneReleaseLibJars
> Task :utils:syncPhoneReleaseLibJars
> Task :utils:bundlePhoneReleaseAar
> Task :talkback:bundlePhoneReleaseAar
> Task :utils:verifyPhoneReleaseResources
> Task :utils:assemblePhoneRelease
```
