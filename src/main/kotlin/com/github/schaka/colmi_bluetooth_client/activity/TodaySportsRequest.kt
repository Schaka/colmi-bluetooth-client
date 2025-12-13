package com.github.schaka.colmi_bluetooth_client.activity

import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders
import com.github.schaka.colmi_bluetooth_client.command.Request
import com.github.schaka.colmi_bluetooth_client.command.RequestPacket

/**
 * https://colmi.puxtril.com/commands/#sport-request
 *
 * struct TodaySportsResponse {
 *     uint8_t commandId = 72;
 *     uint32_t totalSteps : 24;
 *     uint32_t runningSteps : 24;
 *     uint32_t calories : 24;
 *     uint32_t walkingDistance : 24;
 *     uint16_t activityDuration;
 *     uint8_t crc;
 * }
 */
@JvmInline
value class TodaySportsRequest (val packet: RequestPacket) {

    // Request unknown?
    constructor() : this(Request.create(ProtocolHeaders.CMD_TODAYS_SPORTS)) {

    }
}