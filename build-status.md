# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `571e8eeafbb309dea72d76e4520951ad5f30a40a` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T06:28:04Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/50989870901 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/MagnificationCoordinateConfig.kt:62:73 'getter for centerY: Float' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:19:35 'getter for defaultDisplay: Display!' is deprecated. Deprecated in Java
w: file:///home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/coordinate/Util.kt:21:15 'getMetrics(DisplayMetrics!): Unit' is deprecated. Deprecated in Java

> Task :mergeExtDexPhoneRelease
> Task :braillebrltty:mergePhoneReleaseJniLibFolders

> Task :utils:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
Note: /home/runner/work/talkback/talkback/utils/src/main/java/com/google/android/accessibility/utils/ArrayUtils.java uses unchecked or unsafe operations.
Note: Recompile with -Xlint:unchecked for details.

> Task :braillebrltty:generatePhoneReleaseBuildConfig
> Task :braillebrltty:generatePhoneReleaseResValues
> Task :braillebrltty:generatePhoneReleaseResources
> Task :braillebrltty:packagePhoneReleaseResources
> Task :braillebrltty:mergePhoneReleaseNativeLibs
> Task :braillebrltty:parsePhoneReleaseLocalResources
> Task :braillebrltty:copyPhoneReleaseJniLibsProjectOnly
> Task :braillebrltty:generatePhoneReleaseRFile
> Task :materialflags:bundleLibCompileToJarPhoneRelease
> Task :utils:bundleLibCompileToJarPhoneRelease
> Task :braillebrltty:javaPreCompilePhoneRelease
> Task :brailledisplay:generatePhoneReleaseRFile
> Task :talkback:generatePhoneReleaseRFile
> Task :brailleinterfaces:compilePhoneReleaseJavaWithJavac
> Task :utils:bundleLibRuntimeToDirPhoneRelease
> Task :brailleinterfaces:bundleLibCompileToJarPhoneRelease
> Task :brailleinterfaces:bundleLibRuntimeToDirPhoneRelease
> Task :materialpreferencecompose:compilePhoneReleaseKotlin
> Task :brailletranslate:compilePhoneReleaseJavaWithJavac
> Task :materialpreferencecompose:compilePhoneReleaseJavaWithJavac
> Task :brailletranslate:bundleLibCompileToJarPhoneRelease
> Task :mergePhoneReleaseNativeLibs

> Task :stripPhoneReleaseDebugSymbols
Unable to strip the following libraries, packaging them as they are: libandroidx.graphics.path.so, libbrlttywrap.so, libc++_shared.so, liblouis.so, liblouiswrap.so. Run with --info option to learn more.

> Task :extractPhoneReleaseNativeSymbolTables
> Task :mergePhoneReleaseNativeDebugMetadata NO-SOURCE
> Task :materialpreferencecompose:bundleLibCompileToJarPhoneRelease
> Task :materialpreference:compilePhoneReleaseKotlin NO-SOURCE

> Task :materialpreference:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :materialpreference:bundleLibCompileToJarPhoneRelease
> Task :brailletranslate:bundleLibRuntimeToDirPhoneRelease
> Task :materialpreference:bundleLibRuntimeToDirPhoneRelease
> Task :materialpreferencecompose:bundleLibRuntimeToDirPhoneRelease
> Task :materialflags:bundleLibRuntimeToDirPhoneRelease
> Task :braillebrltty:writePhoneReleaseAarMetadata
> Task :checkPhoneReleaseAarMetadata

> Task :braillecommon:compilePhoneReleaseJavaWithJavac
Note: /home/runner/work/talkback/talkback/braille/common/src/phone/java/com/google/android/accessibility/braille/common/FeedbackManager.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :braillebrltty:extractDeepLinksPhoneRelease

> Task :braillebrltty:processPhoneReleaseManifest
package="com.google.android.accessibility.braille.brltty" found in source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brltty/src/main/AndroidManifest.xml.
Setting the namespace via the package attribute in the source AndroidManifest.xml is no longer supported, and the value is ignored.
Recommendation: remove package="com.google.android.accessibility.braille.brltty" from the source AndroidManifest.xml: /home/runner/work/talkback/talkback/braille/brltty/src/main/AndroidManifest.xml.

> Task :materialflags:extractDeepLinksPhoneRelease
> Task :materialflags:processPhoneReleaseManifest
> Task :braillebrltty:compilePhoneReleaseLibraryResources
> Task :mapPhoneReleaseSourceSetPaths
> Task :materialflags:compilePhoneReleaseLibraryResources
> Task :braillebrltty:preparePhoneReleaseArtProfile
> Task :brailledisplay:preparePhoneReleaseArtProfile
> Task :brailledisplayanalytics:preparePhoneReleaseArtProfile
> Task :brailleime:preparePhoneReleaseArtProfile
> Task :brailleimeanalytics:preparePhoneReleaseArtProfile
> Task :brailleinterfaces:preparePhoneReleaseArtProfile
> Task :brailletranslate:preparePhoneReleaseArtProfile
> Task :materialflags:preparePhoneReleaseArtProfile
> Task :braillecommon:bundleLibCompileToJarPhoneRelease
> Task :braillecommon:bundleLibRuntimeToDirPhoneRelease
> Task :brailledisplayanalytics:compilePhoneReleaseJavaWithJavac
> Task :brailledisplayanalytics:bundleLibCompileToJarPhoneRelease
> Task :brailleimeanalytics:compilePhoneReleaseJavaWithJavac
> Task :brailleimeanalytics:bundleLibCompileToJarPhoneRelease

> Task :braillebrltty:compilePhoneReleaseJavaWithJavac
Note: /home/runner/work/talkback/talkback/braille/brltty/src/phone/java/com/google/android/accessibility/braille/brltty/BluetoothConnection.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :braillebrltty:bundleLibCompileToJarPhoneRelease

> Task :brailleime:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailleime:bundleLibCompileToJarPhoneRelease
> Task :brailleime:bundleLibRuntimeToDirPhoneRelease
> Task :brailleimeanalytics:bundleLibRuntimeToDirPhoneRelease
> Task :braillebrltty:bundleLibRuntimeToDirPhoneRelease
> Task :brailledisplayanalytics:bundleLibRuntimeToDirPhoneRelease

> Task :brailledisplay:compilePhoneReleaseJavaWithJavac
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.

> Task :brailledisplay:bundleLibCompileToJarPhoneRelease
> Task :braillecommon:preparePhoneReleaseArtProfile
> Task :materialpreference:preparePhoneReleaseArtProfile
> Task :materialpreferencecompose:preparePhoneReleaseArtProfile
> Task :utils:preparePhoneReleaseArtProfile
> Task :brailledisplay:bundleLibRuntimeToDirPhoneRelease
> Task :brailleime:bundleLibRuntimeToJarPhoneRelease
> Task :talkback:preparePhoneReleaseArtProfile
> Task :brailleimeanalytics:bundleLibRuntimeToJarPhoneRelease
> Task :brailledisplay:bundleLibRuntimeToJarPhoneRelease
> Task :braillebrltty:bundleLibRuntimeToJarPhoneRelease
> Task :brailledisplayanalytics:bundleLibRuntimeToJarPhoneRelease
> Task :braillecommon:bundleLibRuntimeToJarPhoneRelease
```
