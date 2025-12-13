package com.github.schaka.colmi_bluetooth_client.battery

import com.github.schaka.colmi_bluetooth_client.command.ParsedResponse
import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders
import java.nio.ByteBuffer

/**
 * https://colmi.puxtril.com/commands/#battery
 */
data class BatteryInfo(
    override val commandId: Byte,
    var chargePercent: Int = 0,
    var isCharging: Boolean = false
) : ParsedResponse {

    constructor(bytes: ByteArray) : this(ProtocolHeaders.CMD_BATTERY) {
        val buffer = ByteBuffer.wrap(bytes)
        val commandId = buffer.get()
        if (commandId != this.commandId) {
            throw IllegalArgumentException("CommandId does not match expected Battery command")
        }

        chargePercent = buffer.get().toUByte().toInt()
        isCharging = buffer.get().toUByte() == 0x01u.toUByte()
    }

}