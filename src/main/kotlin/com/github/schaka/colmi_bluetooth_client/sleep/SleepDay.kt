package com.github.schaka.colmi_bluetooth_client.sleep

data class SleepDay(
    val daysAgo: Int,
    val curDayBytes: Int,
    val sleepStart: Int, // minutes after midnight
    val sleepEnd: Int, // minutes after midnight
    val sleepPeriods: List<SleepPeriod>
)
