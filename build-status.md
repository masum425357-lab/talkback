# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `61ed918b93b5a4df51544a8fe8adac5385507ae4` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T20:04:09Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51154961988 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
> Task :brailledisplay:mergePhoneReleaseAssets UP-TO-DATE
> Task :brailledisplayanalytics:mergePhoneReleaseShaders UP-TO-DATE
> Task :brailledisplayanalytics:compilePhoneReleaseShaders NO-SOURCE
> Task :brailledisplayanalytics:generatePhoneReleaseAssets UP-TO-DATE
> Task :brailledisplayanalytics:mergePhoneReleaseAssets UP-TO-DATE
> Task :brailleime:mergePhoneReleaseShaders UP-TO-DATE
> Task :brailleime:compilePhoneReleaseShaders NO-SOURCE
> Task :brailleime:generatePhoneReleaseAssets UP-TO-DATE
> Task :brailleime:mergePhoneReleaseAssets UP-TO-DATE
> Task :brailleimeanalytics:mergePhoneReleaseShaders UP-TO-DATE
> Task :brailleimeanalytics:compilePhoneReleaseShaders NO-SOURCE
> Task :brailleimeanalytics:generatePhoneReleaseAssets UP-TO-DATE
> Task :brailleimeanalytics:mergePhoneReleaseAssets UP-TO-DATE
> Task :brailleinterfaces:mergePhoneReleaseShaders UP-TO-DATE
> Task :brailleinterfaces:compilePhoneReleaseShaders NO-SOURCE
> Task :brailleinterfaces:generatePhoneReleaseAssets UP-TO-DATE
> Task :brailleinterfaces:mergePhoneReleaseAssets UP-TO-DATE
> Task :brailletranslate:mergePhoneReleaseShaders UP-TO-DATE
> Task :brailletranslate:compilePhoneReleaseShaders NO-SOURCE
> Task :brailletranslate:generatePhoneReleaseAssets UP-TO-DATE
> Task :brailletranslate:mergePhoneReleaseAssets UP-TO-DATE
> Task :materialflags:mergePhoneReleaseShaders UP-TO-DATE
> Task :materialflags:compilePhoneReleaseShaders NO-SOURCE
> Task :materialflags:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialflags:mergePhoneReleaseAssets UP-TO-DATE
> Task :materialpreference:mergePhoneReleaseShaders UP-TO-DATE
> Task :materialpreference:compilePhoneReleaseShaders NO-SOURCE
> Task :materialpreference:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialpreference:mergePhoneReleaseAssets UP-TO-DATE
> Task :materialpreferencecompose:mergePhoneReleaseShaders UP-TO-DATE
> Task :materialpreferencecompose:compilePhoneReleaseShaders NO-SOURCE
> Task :materialpreferencecompose:generatePhoneReleaseAssets UP-TO-DATE
> Task :materialpreferencecompose:mergePhoneReleaseAssets UP-TO-DATE
> Task :utils:mergePhoneReleaseShaders UP-TO-DATE
> Task :utils:compilePhoneReleaseShaders NO-SOURCE
> Task :utils:generatePhoneReleaseAssets UP-TO-DATE
> Task :utils:mergePhoneReleaseAssets UP-TO-DATE
> Task :extractPhoneReleaseVersionControlInfo
> Task :braillebrltty:processPhoneReleaseJavaRes UP-TO-DATE
> Task :braillecommon:processPhoneReleaseJavaRes UP-TO-DATE
> Task :brailledisplay:processPhoneReleaseJavaRes UP-TO-DATE
> Task :brailledisplayanalytics:processPhoneReleaseJavaRes UP-TO-DATE
> Task :brailleime:processPhoneReleaseJavaRes UP-TO-DATE
> Task :brailleimeanalytics:processPhoneReleaseJavaRes UP-TO-DATE
> Task :brailleinterfaces:processPhoneReleaseJavaRes UP-TO-DATE
> Task :brailletranslate:processPhoneReleaseJavaRes UP-TO-DATE
> Task :materialflags:processPhoneReleaseJavaRes UP-TO-DATE
> Task :materialpreference:processPhoneReleaseJavaRes UP-TO-DATE
> Task :materialpreferencecompose:processPhoneReleaseJavaRes UP-TO-DATE
> Task :utils:processPhoneReleaseJavaRes UP-TO-DATE
> Task :collectPhoneReleaseDependencies UP-TO-DATE
> Task :sdkPhoneReleaseDependencyData UP-TO-DATE
> Task :validateSigningPhoneRelease UP-TO-DATE
> Task :writePhoneReleaseAppMetadata UP-TO-DATE
> Task :writePhoneReleaseSigningConfigVersions UP-TO-DATE
> Task :braillebrltty:stripPhoneReleaseDebugSymbols UP-TO-DATE
> Task :braillebrltty:copyPhoneReleaseJniLibsProjectAndLocalJars UP-TO-DATE
> Task :braillebrltty:extractDeepLinksForAarPhoneRelease UP-TO-DATE
> Task :braillebrltty:extractPhoneReleaseAnnotations UP-TO-DATE
> Task :braillebrltty:mergePhoneReleaseGeneratedProguardFiles
> Task :braillebrltty:mergePhoneReleaseConsumerProguardFiles
> Task :braillebrltty:prepareLintJarForPublish
> Task :braillebrltty:mergePhoneReleaseJavaResource
> Task :braillebrltty:syncPhoneReleaseLibJars
> Task :braillebrltty:bundlePhoneReleaseAar
> Task :braillebrltty:mapPhoneReleaseSourceSetPaths

> Task :talkback:compilePhoneReleaseJavaWithJavac
/home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/Feedback.java:2459: warning: [AutoValueMutable] An @AutoValue property that is a primitive array returns the original array, which can therefore be modified by the caller. If this is OK, you can suppress this warning with @SuppressWarnings("mutable"). Otherwise, you should replace the property with an immutable type, perhaps a simple wrapper around the original array.
    public abstract byte[] imageBytes();
                           ^

> Task :braillebrltty:mergePhoneReleaseResources

> Task :talkback:compilePhoneReleaseJavaWithJavac
/home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/MasumTalkBackService.java:44: error: onKeyEvent(KeyEvent) in MasumTalkBackService cannot override onKeyEvent(KeyEvent) in TalkBackService
  public boolean onKeyEvent(KeyEvent event) {
                 ^
  overridden method is final
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
1 error
1 warning

> Task :talkback:compilePhoneReleaseJavaWithJavac FAILED
> Task :braillebrltty:verifyPhoneReleaseResources

[Incubating] Problems report is available at: file:///home/runner/work/talkback/talkback/build/reports/problems/problems-report.html

FAILURE: Build failed with an exception.

* What went wrong:
Execution failed for task ':talkback:compilePhoneReleaseJavaWithJavac'.
> Compilation failed; see the compiler output below.
  /home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/Feedback.java:2459: warning: [AutoValueMutable] An @AutoValue property that is a primitive array returns the original array, which can therefore be modified by the caller. If this is OK, you can suppress this warning with @SuppressWarnings("mutable"). Otherwise, you should replace the property with an immutable type, perhaps a simple wrapper around the original array.
      public abstract byte[] imageBytes();
                             ^
  /home/runner/work/talkback/talkback/talkback/src/main/java/com/google/android/accessibility/talkback/MasumTalkBackService.java:44: error: onKeyEvent(KeyEvent) in MasumTalkBackService cannot override onKeyEvent(KeyEvent) in TalkBackService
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

BUILD FAILED in 10s
320 actionable tasks: 26 executed, 294 up-to-date

#### Gradle failed with exit code 1; retrying in 180s
```
