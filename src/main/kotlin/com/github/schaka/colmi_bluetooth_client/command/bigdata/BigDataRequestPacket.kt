package com.github.schaka.colmi_bluetooth_client.command.bigdata

@JvmInline
value class BigDataRequestPacket(val bytes: ByteArray) {

    fun toHexString(): String {
        return bytes.joinToString("") { "%02X".format(it) }
    }

    val dataId: UByte
        get() = bytes.getOrNull(1)?.toUByte() ?: 0u

}