package com.github.schaka.colmi_bluetooth_client.sleep

import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders
import com.github.schaka.colmi_bluetooth_client.command.bigdata.BigDataRequest
import com.github.schaka.colmi_bluetooth_client.command.bigdata.BigDataRequestPacket

@JvmInline
value class SleepInfoRequest(val packet: BigDataRequestPacket) {

    constructor() : this(BigDataRequest.create(ProtocolHeaders.BIG_DATA_TYPE_SLEEP)) {

    }
}