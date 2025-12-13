package com.github.schaka.colmi_bluetooth_client.activity

import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders
import com.github.schaka.colmi_bluetooth_client.command.Request
import com.github.schaka.colmi_bluetooth_client.command.RequestPacket

/**
 * https://colmi.puxtril.com/commands/#sport-request
 *
 * struct SportsRequest {
 *     uint8_t commandId = 19;
 *     uint32_t time;
 *     uint8_t unused[13];
 *     uint8_t crc;
 * }
 */
@JvmInline
value class SportsRequest (val packet: RequestPacket) {

    // response
    // V1 Packet 0x8F 0xEE 0x00 0x00 0x00 0x00 0x00 0x00 0x00 0x00 0x00 0x00 0x00 0x00 0x00 0x7D
    constructor() : this(Request.create(ProtocolHeaders.CMD_SPORTS)) {

    }
}