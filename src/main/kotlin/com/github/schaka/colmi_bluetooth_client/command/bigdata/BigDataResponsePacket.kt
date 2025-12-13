package com.github.schaka.colmi_bluetooth_client.command.bigdata

import com.github.schaka.colmi_bluetooth_client.command.ResponsePacket

class BigDataResponsePacket(bytes: ByteArray): ResponsePacket(bytes) {

    val dataId: Byte
        get() = bytes.getOrNull(1) ?: 0

}