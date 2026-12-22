# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `e9367bda376dcd33f6e7eff1ef318fe626ee7799` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T04:11:18Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/50969405111 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
C/C++: 2 warnings generated.
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/hid_android.c:60:66: warning: passing 'unsigned char []' to parameter of type 'jbyte *' (aka 'signed char *') converts between pointers to integer types with different sign [-Wpointer-sign]
C/C++:       (*env)->GetByteArrayRegion(env, reportDescriptor, 0, size, items->bytes);
C/C++:                                                                  ^~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/hid_android.c:113:60: warning: passing 'unsigned char *' to parameter of type 'jbyte *' (aka 'signed char *') converts between pointers to integer types with different sign [-Wpointer-sign]
C/C++:       (*env)->GetByteArrayRegion(env, bytes, 0, inputSize, buffer);
C/C++:                                                            ^~~~~~
C/C++: 2 warnings generated.

> Task :brailleinterfaces:parsePhoneReleaseLocalResources
> Task :utils:generatePhoneReleaseResValues
> Task :braillecommon:parsePhoneReleaseLocalResources
> Task :utils:generatePhoneReleaseResources
> Task :braillecommon:generatePhoneReleaseBuildConfig
> Task :braillecommon:javaPreCompilePhoneRelease
> Task :brailleinterfaces:generatePhoneReleaseBuildConfig
> Task :brailleinterfaces:javaPreCompilePhoneRelease
> Task :brailledisplay:generatePhoneReleaseBuildConfig
> Task :brailledisplay:generatePhoneReleaseResValues
> Task :brailledisplay:generatePhoneReleaseResources
> Task :utils:packagePhoneReleaseResources
> Task :utils:parsePhoneReleaseLocalResources
> Task :brailledisplay:packagePhoneReleaseResources

> Task :braillebrltty:buildNdkBuildRelease[arm64-v8a]
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Programs/gio_hid.c:98:10: warning: returning 'const HidItemsDescriptor *' from a function with result type 'HidItemsDescriptor *' discards qualifiers [-Wincompatible-pointer-types-discards-qualifiers]
C/C++:   return hidGetItems(handle->device);
C/C++:          ^~~~~~~~~~~~~~~~~~~~~~~~~~~
C/C++: 1 warning generated.
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Programs/usb.c:235:22: warning: taking address of packed member 'wValue' of class or structure 'UsbSetupPacket' may result in an unaligned pointer value [-Waddress-of-packed-member]
C/C++:   putLittleEndian16(&setup->wValue, value);
C/C++:                      ^~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Programs/usb.c:236:22: warning: taking address of packed member 'wIndex' of class or structure 'UsbSetupPacket' may result in an unaligned pointer value [-Waddress-of-packed-member]
C/C++:   putLittleEndian16(&setup->wIndex, index);
C/C++:                      ^~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Programs/usb.c:237:22: warning: taking address of packed member 'wLength' of class or structure 'UsbSetupPacket' may result in an unaligned pointer value [-Waddress-of-packed-member]
C/C++:   putLittleEndian16(&setup->wLength, length);
C/C++:                      ^~~~~~~~~~~~~~
C/C++: 3 warnings generated.
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Programs/usb_cp2101.c:260:22: warning: taking address of packed member 'handshakeOptions' of class or structure 'USB_CP2101_FlowControl' may result in an unaligned pointer value [-Waddress-of-packed-member]
C/C++:   putLittleEndian32(&newSettings.handshakeOptions, newSettings.handshakeOptions);
C/C++:                      ^~~~~~~~~~~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Programs/usb_cp2101.c:261:22: warning: taking address of packed member 'dataFlowOptions' of class or structure 'USB_CP2101_FlowControl' may result in an unaligned pointer value [-Waddress-of-packed-member]
C/C++:   putLittleEndian32(&newSettings.dataFlowOptions, newSettings.dataFlowOptions);
C/C++:                      ^~~~~~~~~~~~~~~~~~~~~~~~~~~
C/C++: 2 warnings generated.
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Programs/usb_cp2110.c:84:21: warning: taking address of packed member 'baudRate' of class or structure 'USB_CP2110_UartConfigurationReport' may result in an unaligned pointer value [-Waddress-of-packed-member]
C/C++:     putBigEndian32(&report.baudRate, baud);
C/C++:                     ^~~~~~~~~~~~~~~
C/C++: 1 warning generated.
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Programs/usb_cdc_acm.c:139:22: warning: taking address of packed member 'dwDTERate' of class or structure 'USB_CDC_ACM_LineCoding' may result in an unaligned pointer value [-Waddress-of-packed-member]
C/C++:   putLittleEndian32(&lineCoding.dwDTERate, baud);
C/C++:                      ^~~~~~~~~~~~~~~~~~~~
C/C++: 1 warning generated.

> Task :brailledisplay:parsePhoneReleaseLocalResources
> Task :brailledisplayanalytics:generatePhoneReleaseResValues
> Task :brailledisplayanalytics:generatePhoneReleaseResources
> Task :brailledisplayanalytics:packagePhoneReleaseResources
> Task :brailledisplayanalytics:parsePhoneReleaseLocalResources
> Task :brailledisplay:javaPreCompilePhoneRelease
> Task :brailledisplayanalytics:generatePhoneReleaseBuildConfig
> Task :brailledisplayanalytics:javaPreCompilePhoneRelease
> Task :brailleime:generatePhoneReleaseBuildConfig
> Task :brailleime:generatePhoneReleaseResValues
> Task :brailleime:generatePhoneReleaseResources
> Task :brailleime:packagePhoneReleaseResources
> Task :brailletranslate:buildNdkBuildRelease[arm64-v8a]
> Task :brailletranslate:prePhoneReleaseBuild
> Task :brailleime:parsePhoneReleaseLocalResources
> Task :brailletranslate:mergePhoneReleaseJniLibFolders
> Task :brailleimeanalytics:generatePhoneReleaseResValues
> Task :brailleimeanalytics:generatePhoneReleaseResources
> Task :brailleimeanalytics:packagePhoneReleaseResources
> Task :brailletranslate:generatePhoneReleaseResValues
> Task :brailletranslate:generatePhoneReleaseResources
> Task :brailletranslate:packagePhoneReleaseResources
> Task :brailletranslate:mergePhoneReleaseNativeLibs
> Task :brailletranslate:parsePhoneReleaseLocalResources
> Task :brailleimeanalytics:parsePhoneReleaseLocalResources
> Task :brailletranslate:generatePhoneReleaseBuildConfig
> Task :brailletranslate:javaPreCompilePhoneRelease
> Task :brailleime:javaPreCompilePhoneRelease
> Task :brailletranslate:copyPhoneReleaseJniLibsProjectOnly
> Task :materialflags:checkKotlinGradlePluginConfigurationErrors
> Task :brailleimeanalytics:generatePhoneReleaseBuildConfig
> Task :materialflags:generatePhoneReleaseBuildConfig
> Task :materialflags:generatePhoneReleaseResValues
> Task :brailleimeanalytics:javaPreCompilePhoneRelease
> Task :materialpreference:checkKotlinGradlePluginConfigurationErrors
> Task :materialflags:generatePhoneReleaseResources
> Task :materialpreference:generatePhoneReleaseBuildConfig
> Task :materialpreference:generatePhoneReleaseResValues
> Task :materialpreference:generatePhoneReleaseResources
> Task :materialflags:packagePhoneReleaseResources
> Task :materialpreference:packagePhoneReleaseResources
> Task :materialpreference:parsePhoneReleaseLocalResources
> Task :materialflags:parsePhoneReleaseLocalResources
> Task :materialpreferencecompose:generatePhoneReleaseResValues
> Task :materialflags:javaPreCompilePhoneRelease
> Task :materialpreferencecompose:generatePhoneReleaseResources
> Task :materialpreferencecompose:packagePhoneReleaseResources
> Task :materialpreferencecompose:parsePhoneReleaseLocalResources
> Task :materialpreferencecompose:checkKotlinGradlePluginConfigurationErrors
> Task :materialpreferencecompose:generatePhoneReleaseBuildConfig
> Task :materialpreferencecompose:javaPreCompilePhoneRelease
> Task :materialpreference:javaPreCompilePhoneRelease
> Task :talkback:checkKotlinGradlePluginConfigurationErrors
> Task :talkback:generatePhoneReleaseBuildConfig
> Task :talkback:generatePhoneReleaseResValues
> Task :talkback:generatePhoneReleaseResources
> Task :talkback:packagePhoneReleaseResources
> Task :talkback:parsePhoneReleaseLocalResources
> Task :talkback:javaPreCompilePhoneRelease

> Task :braillebrltty:buildNdkBuildRelease[arm64-v8a]
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Programs/menu.c:42:2: warning: file globbing support not available on this platform [-W#warnings]
C/C++: #warning file globbing support not available on this platform
C/C++:  ^
C/C++: 1 warning generated.
```
