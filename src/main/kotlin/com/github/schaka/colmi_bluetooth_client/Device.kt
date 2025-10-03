package com.github.schaka.colmi_bluetooth_client

import org.simplejavable.Peripheral

open class Device(
    protected val peripheral: Peripheral,
) {

    fun getMACAddress(): String {
        return peripheral.address.toString()
    }

    fun getName(): String {
        return peripheral.identifier.toString()
    }
}