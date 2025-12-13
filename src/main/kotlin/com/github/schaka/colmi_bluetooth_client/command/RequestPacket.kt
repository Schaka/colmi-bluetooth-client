package com.github.schaka.colmi_bluetooth_client.command

@JvmInline
value class RequestPacket(val bytes: ByteArray) {

    fun toHexString(): String {
        return bytes.joinToString("") { "%02X".format(it) }
    }

    val commandId: UByte
        get() = bytes.getOrNull(0)?.toUByte() ?: 0u

}