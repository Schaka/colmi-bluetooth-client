package com.github.schaka.colmi_bluetooth_client.bloodoxygen

import com.github.schaka.colmi_bluetooth_client.command.bigdata.ParsedBigDataResponse
import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders
import java.nio.ByteBuffer

data class BloodOxygenInfo(
    override val dataId: Byte,
    var daysAgo: Int = 0,
    val samples: MutableList<BloodOxygenSample> = ArrayList(),
) : ParsedBigDataResponse {

    constructor(bytes: ByteArray) : this(ProtocolHeaders.BIG_DATA_TYPE_SPO2) {
        val buffer = ByteBuffer.wrap(bytes)
        val bigDataMagic = buffer.get()
        if (bigDataMagic != ProtocolHeaders.CMD_BIG_DATA_V2) {
            throw IllegalArgumentException("First byte is not BigDataMagic - can't parse response")
        }
        val dataId = buffer.get()
        if (dataId != this.dataId) {
            throw IllegalArgumentException("DataId does not match expected BloodOxygen command")
        }

        val dataLength = buffer.get(2).toUByte().toInt()
        val crc = buffer.get(2) // unused
        val unknown = buffer.get()
        daysAgo = buffer.get().toUByte().toInt()

        while (buffer.hasRemaining()) {
            val min = buffer.get()
            if (!buffer.hasRemaining()) {
                break;
            }
            val max = buffer.get()
            samples.add(BloodOxygenSample(min.toUByte().toInt(), max.toUByte().toInt()))
        }
    }
}
