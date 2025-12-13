package com.github.schaka.colmi_bluetooth_client

fun main() {

    val adapter = AdapterUtil.getAdapter()
    val scanner = Scanner(adapter)

    // real usage is scanning all devices, finding the ring
    // remembering MAC and pairing status, then subscribing instead of original pairing
    //
    /*
    val ringMac = "30:32:41:31:CC:06";
    val device = scanner.findDevice(ringMac).get()
    val ring = Ring(device.peripheral)
    */

    val ring = scanner.findRing().get()
    ring.pair()
    println(ring.getName())

    val batteryInfo = ring.getBatteryInfo().get()
    println(batteryInfo)
    ring.blinkTwice()
    val activityInfo = ring.activity().get()
    println(activityInfo)
    val bloodOxygenInfo = ring.bloodOxygen().get()
    println(bloodOxygenInfo)
    val sleepInfo = ring.sleepInfo().get()
    println(sleepInfo)

    val unfortunateHook = Thread { ring.peripheral.disconnect() }
    Runtime.getRuntime().addShutdownHook(unfortunateHook)

}