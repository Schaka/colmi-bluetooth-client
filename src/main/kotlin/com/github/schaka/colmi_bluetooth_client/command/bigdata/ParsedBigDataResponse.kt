package com.github.schaka.colmi_bluetooth_client.command.bigdata

import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders
import com.github.schaka.colmi_bluetooth_client.command.ParsedResponse

interface ParsedBigDataResponse : ParsedResponse {

    val dataId: Byte

    override val commandId: Byte
        get() = ProtocolHeaders.CMD_BIG_DATA_V2

}