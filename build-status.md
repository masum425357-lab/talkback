# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `2b3bb3ef8611f13be244eab32ddea1df46ce0d6b` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T21:56:13Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51179522014 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
C/C++:                           ^~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/libbrltty.h:89:35: note: passing argument to parameter 'dotPattern' here
C/C++: brltty_writeWindow(unsigned char *dotPattern, size_t size);
C/C++:                                   ^
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/BrlttyWrapper.c:399:9: warning: initializing 'char *' with an expression of type 'jbyte *' (aka 'signed char *') converts between pointers to integer types with different sign [-Wpointer-sign]
C/C++:   char *writeptr = b;
C/C++:         ^          ~
C/C++: 2 warnings generated.
C/C++: In file included from /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/libbrltty.c:46:
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/config.h:534:9: warning: 'WRITABLE_DIRECTORY' macro redefined [-Wmacro-redefined]
C/C++: #define WRITABLE_DIRECTORY "/run/brltty"
C/C++:         ^
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/prologue.h:409:9: note: previous definition is here
C/C++: #define WRITABLE_DIRECTORY ""
C/C++:         ^
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/libbrltty.c:331:52: warning: passing 'char [1]' to parameter of type 'const unsigned char *' converts between pointers to integer types with different sign [-Wpointer-sign]
C/C++:       setLogKeyEventsFlag(brailleDisplay.keyTable, "");
C/C++:                                                    ^~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/ktb.h:65:72: note: passing argument to parameter 'flag' here
C/C++: extern void setLogKeyEventsFlag (KeyTable *table, const unsigned char *flag);
C/C++:                                                                        ^
C/C++: 2 warnings generated.
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/hid_android.c:60:66: warning: passing 'unsigned char []' to parameter of type 'jbyte *' (aka 'signed char *') converts between pointers to integer types with different sign [-Wpointer-sign]
C/C++:       (*env)->GetByteArrayRegion(env, reportDescriptor, 0, size, items->bytes);
C/C++:                                                                  ^~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/hid_android.c:113:60: warning: passing 'unsigned char *' to parameter of type 'jbyte *' (aka 'signed char *') converts between pointers to integer types with different sign [-Wpointer-sign]
C/C++:       (*env)->GetByteArrayRegion(env, bytes, 0, inputSize, buffer);
C/C++:                                                            ^~~~~~
C/C++: 2 warnings generated.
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

> Task :brailletranslate:buildNdkBuildRelease[arm64-v8a]
> Task :brailletranslate:configureNdkBuildRelease[armeabi-v7a]

> Task :brailletranslate:buildNdkBuildRelease[armeabi-v7a]
C/C++: /home/runner/work/talkback/talkback/braille/translate/src/phone/jni/third_party/liblouis/liblouis/metadata.c:646:41: warning: format specifies type 'long' but the argument has type 'unsigned int' [-Wformat]
C/C++:                 if (!*value) sprintf(value, "ucs%ld", CHARSIZE);
C/C++:                                                 ~~~   ^~~~~~~~
C/C++:                                                 %u
C/C++: /home/runner/work/talkback/talkback/braille/translate/src/phone/jni/third_party/liblouis/liblouis/internal.h:65:18: note: expanded from macro 'CHARSIZE'
C/C++: #define CHARSIZE sizeof(widechar)
C/C++:                  ^~~~~~~~~~~~~~~~
C/C++: 1 warning generated.

> Task :brailletranslate:prePhoneReleaseBuild
> Task :brailletranslate:mergePhoneReleaseJniLibFolders
> Task :brailletranslate:mergePhoneReleaseNativeLibs
> Task :brailletranslate:copyPhoneReleaseJniLibsProjectOnly
> Task :materialflags:preBuild UP-TO-DATE
> Task :materialflags:prePhoneReleaseBuild UP-TO-DATE
> Task :materialflags:mergePhoneReleaseJniLibFolders
> Task :materialflags:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :materialflags:copyPhoneReleaseJniLibsProjectOnly
> Task :materialpreference:preBuild UP-TO-DATE
> Task :materialpreference:prePhoneReleaseBuild UP-TO-DATE
> Task :materialpreference:mergePhoneReleaseJniLibFolders
> Task :materialpreference:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :materialpreference:copyPhoneReleaseJniLibsProjectOnly
> Task :materialpreferencecompose:preBuild UP-TO-DATE
> Task :materialpreferencecompose:prePhoneReleaseBuild UP-TO-DATE
> Task :materialpreferencecompose:mergePhoneReleaseJniLibFolders
> Task :materialpreferencecompose:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :materialpreferencecompose:copyPhoneReleaseJniLibsProjectOnly
> Task :talkback:preBuild UP-TO-DATE
> Task :talkback:prePhoneReleaseBuild UP-TO-DATE
> Task :talkback:mergePhoneReleaseJniLibFolders
> Task :talkback:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :talkback:copyPhoneReleaseJniLibsProjectOnly
> Task :utils:preBuild UP-TO-DATE
> Task :utils:prePhoneReleaseBuild UP-TO-DATE
> Task :utils:mergePhoneReleaseJniLibFolders
> Task :utils:mergePhoneReleaseNativeLibs NO-SOURCE
> Task :utils:copyPhoneReleaseJniLibsProjectOnly
> Task :braillecommon:generatePhoneReleaseResValues
> Task :braillecommon:generatePhoneReleaseResources
> Task :braillecommon:packagePhoneReleaseResources

> Task :braillebrltty:buildNdkBuildRelease[arm64-v8a]
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Programs/menu.c:42:2: warning: file globbing support not available on this platform [-W#warnings]
C/C++: #warning file globbing support not available on this platform
C/C++:  ^
C/C++: 1 warning generated.

> Task :braillecommon:parsePhoneReleaseLocalResources
> Task :brailleinterfaces:generatePhoneReleaseResValues
> Task :brailleinterfaces:generatePhoneReleaseResources
> Task :brailleinterfaces:packagePhoneReleaseResources
> Task :brailleinterfaces:parsePhoneReleaseLocalResources
> Task :utils:generatePhoneReleaseResValues
> Task :utils:generatePhoneReleaseResources
> Task :utils:packagePhoneReleaseResources
> Task :utils:parsePhoneReleaseLocalResources
```
