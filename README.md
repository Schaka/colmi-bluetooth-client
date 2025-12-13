# Colmi Bluetooth Client

Kotlin client using Simple BLE to communicate with Colmi Smart Rings. 100% interoperability with Java.
Heavily based on the [provided information here](https://colmi.puxtril.com).

Currently not in a usable state, in that I don't publish any jar files.
Once most of the base APIs are in, there will be a v0.1 

Should work on Windows and Linux, maybe MacOS. That depends on Simple BLE, who provide the Java wrapper for their native C/C++ libraries.

## Issues
V2 (Big Data) responses look like this:
- Blood oxygen: `V2 Packet 0xBC 0x2A 0x01 0x00 0x3E 0x81 0x02`
- Sleep info: `V2 Packet 0xBC 0x27 0x01 0x00 0x3E 0x81 0x02`

Needs more research on where to get real data from.