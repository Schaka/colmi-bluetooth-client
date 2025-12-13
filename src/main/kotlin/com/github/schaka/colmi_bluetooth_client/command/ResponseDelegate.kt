package com.github.schaka.colmi_bluetooth_client.command

import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders
import com.github.schaka.colmi_bluetooth_client.activity.ActivityInfo
import com.github.schaka.colmi_bluetooth_client.battery.BatteryInfo
import com.github.schaka.colmi_bluetooth_client.bloodoxygen.BloodOxygenInfo
import com.github.schaka.colmi_bluetooth_client.command.bigdata.BigDataResponsePacket
import com.github.schaka.colmi_bluetooth_client.sleep.SleepInfo

object ResponseDelegate {

    inline fun <reified T: ParsedResponse> convert(response: ResponsePacket): T {

        if (response.commandId == 0x00.toByte()) {
            throw IllegalArgumentException("Empty packet received")
        }

        if (response.commandId == ProtocolHeaders.CMD_BIG_DATA_V2) {
            if (response !is BigDataResponsePacket) {
                throw IllegalStateException("Response with CommandId CMD_BIG_DATA_V2 needs to be BigDataResponse")
            }

            return when(response.dataId) {
                ProtocolHeaders.BIG_DATA_TYPE_SPO2 -> BloodOxygenInfo(response.bytes)
                ProtocolHeaders.BIG_DATA_TYPE_SLEEP -> SleepInfo(response.bytes)
                else -> throw IllegalStateException("ResponsePacket was not matched to any known response")
            } as T
        }

        return when(response.commandId) {
            ProtocolHeaders.CMD_BATTERY -> BatteryInfo(response.bytes)
            ProtocolHeaders.CMD_SYNC_ACTIVITY -> ActivityInfo(response.bytes)
            else -> throw IllegalStateException("ResponsePacket was not matched to any known response")
        } as T
    }
}