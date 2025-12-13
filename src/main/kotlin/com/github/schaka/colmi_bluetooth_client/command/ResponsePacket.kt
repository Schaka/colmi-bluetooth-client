package com.github.schaka.colmi_bluetooth_client.command

open class ResponsePacket(val bytes: ByteArray) {

    fun toHexString(): String {
        return bytes.joinToString(" ") { "0x%02X".format(it) }
    }

    override fun toString(): String {
        return toHexString()
    }

    val commandId: Byte
        get() = bytes.getOrNull(0) ?: 0


}