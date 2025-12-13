package com.github.schaka.colmi_bluetooth_client.command

@OptIn(ExperimentalUnsignedTypes::class)
object Request {

    fun create(command: Byte, vararg content: Byte): RequestPacket {
        if (content.size == 14) {
            return RequestPacket(byteArrayOf(command, *content, calculateCrc(command.toUByte(), content.toUByteArray()).toByte() ))
        }
        val newContent = ByteArray(14)
        content.copyInto(newContent)
        return RequestPacket(byteArrayOf(command, *newContent, calculateCrc(command.toUByte(), newContent.toUByteArray()).toByte() ))
    }

    fun create(command: Byte): RequestPacket {
        return RequestPacket(byteArrayOf(command, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, command))
    }

    fun calculateCrc(commandId: UByte, data: UByteArray): UByte {
        require(data.size == 14) { "Data array must be 14 bytes long for CRC calculation." }

        var sum: UInt = commandId.toUInt() // Start with commandId

        for (byte in data) {
            sum += byte.toUInt() // Add each byte in data
        }

        // Apply the & 0xFF (which is equivalent to taking the lowest 8 bits for UByte)
        return (sum and 0xFFu).toUByte()
    }

    fun getErrorStatus(commandId: UByte): Boolean {
        return (commandId and 0x80u).toUInt() shr 7 == 1u
    }

}