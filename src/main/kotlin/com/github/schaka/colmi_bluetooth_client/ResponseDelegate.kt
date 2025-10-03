package com.github.schaka.colmi_bluetooth_client

import com.github.schaka.colmi_bluetooth_client.activity.ActivityInfo
import com.github.schaka.colmi_bluetooth_client.battery.BatteryInfo

object ResponseDelegate {

    inline fun <reified T: ParsedResponse> convert(response: ResponsePacket): T {

        if (response.commandId == 0x00.toByte()) {
            throw IllegalArgumentException("Empty packet received")
        }

        return when(response.commandId) {
            ProtocolHeaders.CMD_BATTERY -> BatteryInfo(response.bytes)
            ProtocolHeaders.CMD_SYNC_ACTIVITY -> ActivityInfo(response.bytes)
            else -> IllegalStateException("ResponsePacket was not matched to any known response")
        } as T
    }
}