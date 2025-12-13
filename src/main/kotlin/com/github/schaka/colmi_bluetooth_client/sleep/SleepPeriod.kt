package com.github.schaka.colmi_bluetooth_client.sleep

data class SleepPeriod(
    val sleepType: SleepType,
    val minutes: Int,
)

enum class SleepType {
    NODATA,
    ERROR ,
    LIGHT ,
    DEEP,
    AWAKE,
}
