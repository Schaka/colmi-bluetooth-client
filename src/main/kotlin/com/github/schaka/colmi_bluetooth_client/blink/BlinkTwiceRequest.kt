package com.github.schaka.colmi_bluetooth_client.blink

import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders
import com.github.schaka.colmi_bluetooth_client.command.Request
import com.github.schaka.colmi_bluetooth_client.command.RequestPacket
import com.github.schaka.colmi_bluetooth_client.toByteArrayLittleEndian
import java.time.LocalDateTime
import java.time.ZoneOffset.UTC


@JvmInline
value class BlinkTwiceRequest (val packet: RequestPacket) {

    // response
    // V1 Packet 0x8F 0xEE 0x00 0x00 0x00 0x00 0x00 0x00 0x00 0x00 0x00 0x00 0x00 0x00 0x00 0x7D
    constructor()
            : this(
        Request.create(ProtocolHeaders.CMD_BLINK_TWICE,
            *LocalDateTime.now().minusHours(12).toEpochSecond(UTC).toUInt().toByteArrayLittleEndian())) {

    }
}