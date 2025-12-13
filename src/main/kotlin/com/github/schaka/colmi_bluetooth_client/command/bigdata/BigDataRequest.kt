package com.github.schaka.colmi_bluetooth_client.command.bigdata

import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders

@OptIn(ExperimentalUnsignedTypes::class)
object BigDataRequest {

    fun create(dataId: Byte): BigDataRequestPacket {
        val newContent = ByteArray(1 + 1 + 2 + 2)
        newContent[0] = ProtocolHeaders.CMD_BIG_DATA_V2
        newContent[1] = dataId
        newContent[2] = 0.toByte()
        newContent[3] = 0.toByte()
        newContent[4] = 0.toByte()
        newContent[5] = 0.toByte()
        return BigDataRequestPacket(newContent )
    }
}