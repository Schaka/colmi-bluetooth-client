package com.github.schaka.colmi_bluetooth_client

fun main() {

    val adapter = AdapterUtil.getAdapter()
    val scanner = Scanner(adapter)

    val ring = scanner.findRing().get()

    ring.pair()
    val batteryInfo = ring.getBatteryInfo().get()
    println(ring.getName())
    println(batteryInfo)
    ring.blinkTwice()
    val activityInfo = ring.activity().get()
    println(activityInfo)
    val bloodOxygenInfo = ring.bloodOxygen().get()
    println(bloodOxygenInfo)


}