# Build status

| Field | Value |
|---|---|
| State | failed |
| Current step | build.sh |
| Commit | `5e1bc82da794f81c72c6ae8653c6c8ad4bc7551b` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T18:36:46Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51137145908 |

## What is happening
Build failed. The last 120 log lines are shown below.

## Build log tail (last 120 lines)
```text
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
> Task :braillebrltty:processPhoneReleaseJavaRes
> Task :braillecommon:processPhoneReleaseJavaRes
> Task :brailledisplay:processPhoneReleaseJavaRes
> Task :brailledisplayanalytics:processPhoneReleaseJavaRes
> Task :brailleime:processPhoneReleaseJavaRes
> Task :brailleimeanalytics:processPhoneReleaseJavaRes
> Task :brailleinterfaces:processPhoneReleaseJavaRes
> Task :brailletranslate:processPhoneReleaseJavaRes
> Task :materialflags:processPhoneReleaseJavaRes
> Task :materialpreference:processPhoneReleaseJavaRes
> Task :materialpreferencecompose:processPhoneReleaseJavaRes
> Task :utils:processPhoneReleaseJavaRes
> Task :braillebrltty:stripPhoneReleaseDebugSymbols
> Task :braillebrltty:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :braillebrltty:extractDeepLinksForAarPhoneRelease
> Task :braillecommon:stripPhoneReleaseDebugSymbols NO-SOURCE
> Task :braillecommon:copyPhoneReleaseJniLibsProjectAndLocalJars
> Task :braillecommon:extractDeepLinksForAarPhoneRelease

> Task :talkback:compilePhoneReleaseKotlin
w: file:///home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/actor/gemini/ui/ImageQnAChatController.kt:55:39 Enum argument can be null in Java, but exhaustive when contains no null branch

> Task :talkback:compilePhoneReleaseJavaWithJavac
/home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/Feedback.java:2459: warning: [AutoValueMutable] An @AutoValue property that is a primitive array returns the original array, which can therefore be modified by the caller. If this is OK, you can suppress this warning with @SuppressWarnings("mutable"). Otherwise, you should replace the property with an immutable type, perhaps a simple wrapper around the original array.
    public abstract byte[] imageBytes();
                           ^

> Task :braillebrltty:extractPhoneReleaseAnnotations
> Task :braillecommon:extractPhoneReleaseAnnotations
> Task :braillebrltty:mergePhoneReleaseGeneratedProguardFiles
> Task :braillebrltty:mergePhoneReleaseConsumerProguardFiles
> Task :braillebrltty:prepareLintJarForPublish
> Task :braillebrltty:mergePhoneReleaseJavaResource
> Task :braillebrltty:syncPhoneReleaseLibJars
> Task :braillebrltty:bundlePhoneReleaseAar
> Task :braillebrltty:mapPhoneReleaseSourceSetPaths
> Task :processPhoneReleaseMainManifest
> Task :processPhoneReleaseManifest
> Task :mergePhoneReleaseResources
> Task :processPhoneReleaseManifestForPackage
> Task :mergePhoneReleaseArtProfile
> Task :braillecommon:mergePhoneReleaseGeneratedProguardFiles
> Task :braillecommon:mergePhoneReleaseConsumerProguardFiles
> Task :braillecommon:prepareLintJarForPublish
> Task :braillecommon:mergePhoneReleaseJavaResource
> Task :braillecommon:syncPhoneReleaseLibJars
> Task :braillecommon:bundlePhoneReleaseAar
> Task :braillecommon:mapPhoneReleaseSourceSetPaths

> Task :talkback:compilePhoneReleaseJavaWithJavac
/home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/MasumTalkBackService.java:30: error: onKeyEvent(KeyEvent) in MasumTalkBackService cannot override onKeyEvent(KeyEvent) in TalkBackService
  public boolean onKeyEvent(KeyEvent event) {
                 ^
  overridden method is final

> Task :braillebrltty:mergePhoneReleaseResources
> Task :braillecommon:mergePhoneReleaseResources
> Task :mergePhoneReleaseShaders
> Task :compilePhoneReleaseShaders NO-SOURCE
> Task :generatePhoneReleaseAssets UP-TO-DATE

> Task :talkback:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
1 error
1 warning

> Task :talkback:compilePhoneReleaseJavaWithJavac FAILED
> Task :mergePhoneReleaseAssets
> Task :braillebrltty:verifyPhoneReleaseResources
> Task :processPhoneReleaseResources

[Incubating] Problems report is available at: file:///home/runner/work/talkback/talkback/build/reports/problems/problems-report.html

FAILURE: Build failed with an exception.

* What went wrong:
Execution failed for task ':talkback:compilePhoneReleaseJavaWithJavac'.
> Compilation failed; see the compiler output below.
  /home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/Feedback.java:2459: warning: [AutoValueMutable] An @AutoValue property that is a primitive array returns the original array, which can therefore be modified by the caller. If this is OK, you can suppress this warning with @SuppressWarnings("mutable"). Otherwise, you should replace the property with an immutable type, perhaps a simple wrapper around the original array.
      public abstract byte[] imageBytes();
                             ^
  /home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/MasumTalkBackService.java:30: error: onKeyEvent(KeyEvent) in MasumTalkBackService cannot override onKeyEvent(KeyEvent) in TalkBackService
    public boolean onKeyEvent(KeyEvent event) {
                   ^
    overridden method is final
  Note: Some input files use or override a deprecated API.
  Note: Recompile with -Xlint:deprecation for details.
  1 error
  1 warning

* Try:
> Check your code and dependencies to fix the compilation error(s)
> Run with --scan to get full insights.

Deprecated Gradle features were used in this build, making it incompatible with Gradle 9.0.

You can use '--warning-mode all' to show the individual deprecation warnings and determine if they come from your own scripts or plugins.

For more on this, please refer to https://docs.gradle.org/8.13/userguide/command_line_interface.html#sec:command_line_warnings in the Gradle documentation.

BUILD FAILED in 3m 53s
339 actionable tasks: 339 executed

#### Build took this many seconds: 235
```
