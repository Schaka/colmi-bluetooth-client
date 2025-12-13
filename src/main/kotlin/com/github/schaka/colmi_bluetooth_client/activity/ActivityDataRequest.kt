package com.github.schaka.colmi_bluetooth_client.activity

import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders
import com.github.schaka.colmi_bluetooth_client.command.Request
import com.github.schaka.colmi_bluetooth_client.command.RequestPacket

/**
 * https://colmi.puxtril.com/commands/#sport-request
 *
 * struct SportsDataRequest {
 *     uint8_t commandId = 67;
 *     uint8_t dayIndex;
 *     uint8_t unk1; // Statically set to 15
 *     uint8_t unk2; // Only ever set to 0
 *     uint8_t unk3; // Only ever set to 95
 *     char unused[10];
 *     uint8_t crc;
 * }
 *
 * struct SportsDataResponse {
 *     uint8_t commandId = 67;
 *     uint8_t year; // % 2000
 *     uint8_t month; // January = 1
 *     uint8_t day;
 *     uint8_t time;
 *     uint16_t calories;
 *     uint16_t steps;
 *     uint16_t distance;
 *     char unused[4];
 *     uint8_t crc;
 * }
 *
 */
@JvmInline
value class ActivityDataRequest (val packet: RequestPacket) {

    constructor() : this(Request.create(ProtocolHeaders.CMD_SYNC_ACTIVITY, 0, 15, 0, 95)) {

    }
}