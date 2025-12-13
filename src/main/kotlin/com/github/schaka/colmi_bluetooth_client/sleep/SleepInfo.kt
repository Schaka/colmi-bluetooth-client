package com.github.schaka.colmi_bluetooth_client.sleep

import com.github.schaka.colmi_bluetooth_client.command.bigdata.ParsedBigDataResponse
import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders
import java.nio.ByteBuffer

data class SleepInfo(
    override val dataId: Byte,
    var numSleepDays: Int = 0,
    val sleepDays: MutableList<SleepDay> = ArrayList(),
) : ParsedBigDataResponse {

    constructor(bytes: ByteArray) : this(ProtocolHeaders.BIG_DATA_TYPE_SLEEP) {
        val buffer = ByteBuffer.wrap(bytes)
        val bigDataMagic = buffer.get()
        if (bigDataMagic != ProtocolHeaders.CMD_BIG_DATA_V2) {
            throw IllegalArgumentException("First byte is not BigDataMagic - can't parse response")
        }
        val dataId = buffer.get()
        if (dataId != this.dataId) {
            throw IllegalArgumentException("DataId does not match expected Sleep command")
        }

        val dataLength = buffer.get(2).toUByte().toInt()
        val crc = buffer.get(2) // unused
        val unknown = buffer.get()
        numSleepDays = buffer.get().toUByte().toInt()

        for(i in 0 until numSleepDays) {
            val daysAgo = buffer.get().toUByte().toInt()
            val curDayBytes = buffer.get().toUByte().toInt() // index?
            val sleepStart = buffer.get(2).toUByte().toInt()
            val sleepEnd = buffer.get(2).toUByte().toInt()
            val sleepPeriods = ArrayList<SleepPeriod>()
            while (buffer.hasRemaining()) {
                // TODO: figure out when SleepPeriods array ends
                val type = SleepType.entries[buffer.get().toUByte().toInt()]
                val minutes = buffer.get().toUByte().toInt()
                sleepPeriods.add(SleepPeriod(type, minutes))
            }
            sleepDays.add(SleepDay(daysAgo, curDayBytes, sleepStart, sleepEnd, sleepPeriods))
        }
    }
}
