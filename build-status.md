# Build status

| Field | Value |
|---|---|
| State | running |
| Current step | build.sh (live) |
| Commit | `96870e1b73c6d33aa10595f3abe1cf4dc74e1c82` |
| Ref | `master` |
| Updated (UTC) | 2026-12-22T20:09:54Z |
| Run | https://github.com/masum425357-lab/talkback/actions/runs/51157542761 |

## What is happening
Gradle is still running. Latest log lines are shown below.

## Build log tail (last 120 lines)
```text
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
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Programs/menu.c:42:2: warning: file globbing support not available on this platform [-W#warnings]
C/C++: #warning file globbing support not available on this platform
C/C++:  ^
C/C++: 1 warning generated.
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/FreedomScientific/braille.c:651:13: warning: initializer overrides prior initialization of this subobject [-Winitializer-overrides]
C/C++:     .baud = 57600
C/C++:             ^~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/FreedomScientific/braille.c:650:5: note: previous initialization is here
C/C++:     SERIAL_DEFAULT_PARAMETERS,
C/C++:     ^~~~~~~~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:73:11: note: expanded from macro 'SERIAL_DEFAULT_PARAMETERS'
C/C++:   .baud = SERIAL_DEFAULT_BAUD, \
C/C++:           ^~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:66:29: note: expanded from macro 'SERIAL_DEFAULT_BAUD'
C/C++: #define SERIAL_DEFAULT_BAUD 9600
C/C++:                             ^~~~
C/C++: 1 warning generated.
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/HumanWare/braille.c:965:13: warning: initializer overrides prior initialization of this subobject [-Winitializer-overrides]
C/C++:     .baud = 115200,
C/C++:             ^~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/HumanWare/braille.c:964:5: note: previous initialization is here
C/C++:     SERIAL_DEFAULT_PARAMETERS,
C/C++:     ^~~~~~~~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:73:11: note: expanded from macro 'SERIAL_DEFAULT_PARAMETERS'
C/C++:   .baud = SERIAL_DEFAULT_BAUD, \
C/C++:           ^~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:66:29: note: expanded from macro 'SERIAL_DEFAULT_BAUD'
C/C++: #define SERIAL_DEFAULT_BAUD 9600
C/C++:                             ^~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/HumanWare/braille.c:966:15: warning: initializer overrides prior initialization of this subobject [-Winitializer-overrides]
C/C++:     .parity = SERIAL_PARITY_EVEN
C/C++:               ^~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/HumanWare/braille.c:964:5: note: previous initialization is here
C/C++:     SERIAL_DEFAULT_PARAMETERS,
C/C++:     ^~~~~~~~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:76:13: note: expanded from macro 'SERIAL_DEFAULT_PARAMETERS'
C/C++:   .parity = SERIAL_DEFAULT_PARITY, \
C/C++:             ^~~~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:69:31: note: expanded from macro 'SERIAL_DEFAULT_PARITY'
C/C++: #define SERIAL_DEFAULT_PARITY SERIAL_PARITY_NONE
C/C++:                               ^~~~~~~~~~~~~~~~~~
C/C++: 2 warnings generated.
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/Baum/braille.c:3337:21: warning: initializer overrides prior initialization of this subobject [-Winitializer-overrides]
C/C++:             .baud = brl->data->protocol->serialBaud,
C/C++:                     ^~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/Baum/braille.c:3336:13: note: previous initialization is here
C/C++:             SERIAL_DEFAULT_PARAMETERS,
C/C++:             ^~~~~~~~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:73:11: note: expanded from macro 'SERIAL_DEFAULT_PARAMETERS'
C/C++:   .baud = SERIAL_DEFAULT_BAUD, \
C/C++:           ^~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:66:29: note: expanded from macro 'SERIAL_DEFAULT_BAUD'
C/C++: #define SERIAL_DEFAULT_BAUD 9600
C/C++:                             ^~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/Baum/braille.c:3338:23: warning: initializer overrides prior initialization of this subobject [-Winitializer-overrides]
C/C++:             .parity = brl->data->protocol->serialParity
C/C++:                       ^~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/Baum/braille.c:3336:13: note: previous initialization is here
C/C++:             SERIAL_DEFAULT_PARAMETERS,
C/C++:             ^~~~~~~~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:76:13: note: expanded from macro 'SERIAL_DEFAULT_PARAMETERS'
C/C++:   .parity = SERIAL_DEFAULT_PARITY, \
C/C++:             ^~~~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:69:31: note: expanded from macro 'SERIAL_DEFAULT_PARITY'
C/C++: #define SERIAL_DEFAULT_PARITY SERIAL_PARITY_NONE
C/C++:                               ^~~~~~~~~~~~~~~~~~
C/C++: 2 warnings generated.
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/BrailleMemo/braille.c:302:13: warning: initializer overrides prior initialization of this subobject [-Winitializer-overrides]
C/C++:     .baud = 9600
C/C++:             ^~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Drivers/Braille/BrailleMemo/braille.c:301:5: note: previous initialization is here
C/C++:     SERIAL_DEFAULT_PARAMETERS,
C/C++:     ^~~~~~~~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:73:11: note: expanded from macro 'SERIAL_DEFAULT_PARAMETERS'
C/C++:   .baud = SERIAL_DEFAULT_BAUD, \
C/C++:           ^~~~~~~~~~~~~~~~~~~
C/C++: /home/runner/work/talkback/talkback/braille/brltty/src/phone/jni/brlttywrapper/third_party/brltty/Headers/serial_types.h:66:29: note: expanded from macro 'SERIAL_DEFAULT_BAUD'
C/C++: #define SERIAL_DEFAULT_BAUD 9600
C/C++:                             ^~~~
C/C++: 1 warning generated.
```
