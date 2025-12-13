package com.github.schaka.colmi_bluetooth_client.bloodoxygen

import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders
import com.github.schaka.colmi_bluetooth_client.command.bigdata.BigDataRequest
import com.github.schaka.colmi_bluetooth_client.command.bigdata.BigDataRequestPacket

@JvmInline
value class BloodOxygenRequest(val packet: BigDataRequestPacket) {

    constructor() : this(BigDataRequest.create(ProtocolHeaders.BIG_DATA_TYPE_SPO2)) {

    }
}