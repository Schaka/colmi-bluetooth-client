package com.github.schaka.colmi_bluetooth_client

fun UInt.toByteArrayLittleEndian(): ByteArray {
    return byteArrayOf(
        (this and 0xFFu).toByte(),            // Byte 0 (least significant)
        ((this shr 8) and 0xFFu).toByte(),    // Byte 1
        ((this shr 16) and 0xFFu).toByte(),   // Byte 2
        ((this shr 24) and 0xFFu).toByte()    // Byte 3 (most significant)
    )
}

// Extension function for UInt to ByteArray (Big-Endian)
fun UInt.toByteArrayBigEndian(): ByteArray {
    return byteArrayOf(
        ((this shr 24) and 0xFFu).toByte(),   // Byte 0 (most significant)
        ((this shr 16) and 0xFFu).toByte(),   // Byte 1
        ((this shr 8) and 0xFFu).toByte(),    // Byte 2
        (this and 0xFFu).toByte()             // Byte 3 (least significant)
    )
}