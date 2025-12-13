package com.github.schaka.colmi_bluetooth_client.activity

import com.github.schaka.colmi_bluetooth_client.command.ParsedResponse
import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders
import java.nio.ByteBuffer

/**
 * https://colmi.puxtril.com/commands/#battery
 */
data class ActivityInfo(
    override val commandId: Byte,
    var year: Int = 0,
    var month: Int = 0,
    var day: Int = 0,
    var time: Int = 0,
    var calories: Int = 0,
    var steps: Int = 0,
    var distance: Int = 0,

) : ParsedResponse {

    constructor(bytes: ByteArray) : this(ProtocolHeaders.CMD_SYNC_ACTIVITY) {
        val buffer = ByteBuffer.wrap(bytes)
        val commandId = buffer.get()
        if (commandId != this.commandId) {
            throw IllegalArgumentException("CommandId does not match expected Battery command")
        }

        year = parseBcdByte(buffer.get()) + 2000
        month = parseBcdByte(buffer.get())
        day = parseBcdByte(buffer.get())
        time = parseBcdByte(buffer.get())

        calories = buffer.get(2).toUByte().toInt()
        steps = buffer.get(2).toUByte().toInt()
        distance = buffer.get(2).toUByte().toInt()
    }

    fun parseBcdByte(bcdByte: Byte): Int {
        val highNibble = (bcdByte.toUByte().toInt() shr 4) and 0x0F
        val lowNibble = bcdByte.toUByte().toInt() and 0x0F
        return highNibble * 10 + lowNibble
    }

}