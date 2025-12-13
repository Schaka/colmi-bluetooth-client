package com.github.schaka.colmi_bluetooth_client.battery

import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders
import com.github.schaka.colmi_bluetooth_client.command.Request
import com.github.schaka.colmi_bluetooth_client.command.RequestPacket

@JvmInline
value class BatteryRequest(val packet: RequestPacket) {

    constructor() : this(Request.create(ProtocolHeaders.CMD_BATTERY)) {

    }
}