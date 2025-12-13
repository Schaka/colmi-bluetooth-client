package com.github.schaka.colmi_bluetooth_client.activity

import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders
import com.github.schaka.colmi_bluetooth_client.command.Request
import com.github.schaka.colmi_bluetooth_client.command.RequestPacket

/**
 * https://colmi.puxtril.com/commands/#sport-request
 *
 * struct SportRequest {
 *     uint8_t commandId = 7;
 *     uint8_t dayOffset;
 *     char unused[13];
 *     uint8_t crc;
 * }
 */
@JvmInline
value class SportRequest (val packet: RequestPacket) {

    constructor() : this(Request.create(ProtocolHeaders.CMD_SPORT, 1)) {

    }
}