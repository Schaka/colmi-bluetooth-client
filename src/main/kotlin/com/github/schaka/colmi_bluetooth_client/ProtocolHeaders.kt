package com.github.schaka.colmi_bluetooth_client

import org.simplejavable.BluetoothUUID

object ProtocolHeaders {

    val CHARACTERISTIC_SERVICE_V1: BluetoothUUID = BluetoothUUID("6e40fff0-b5a3-f393-e0a9-e50e24dcca9e")
    val CHARACTERISTIC_SERVICE_V2: BluetoothUUID = BluetoothUUID("de5bf728-d711-4e47-af26-65e3012a5dc7") // Big-Data
    val CHARACTERISTIC_WRITE: BluetoothUUID = BluetoothUUID("6e400002-b5a3-f393-e0a9-e50e24dcca9e")
    val CHARACTERISTIC_COMMAND: BluetoothUUID = BluetoothUUID("de5bf72a-d711-4e47-af26-65e3012a5dc7")
    val CHARACTERISTIC_NOTIFY_V1: BluetoothUUID = BluetoothUUID("6e400003-b5a3-f393-e0a9-e50e24dcca9e")
    val CHARACTERISTIC_NOTIFY_V2: BluetoothUUID = BluetoothUUID("de5bf729-d711-4e47-af26-65e3012a5dc7")

    const val CMD_SET_DATE_TIME: Byte = 0x01
    const val CMD_BATTERY: Byte = 0x03
    const val CMD_PHONE_NAME: Byte = 0x04
    const val CMD_DISPLAY_PREF: Byte = 0x05
    const val CMD_POWER_OFF: Byte = 0x08
    const val CMD_BLINK_TWICE: Byte = 0x0F
    const val CMD_SPORT: Byte = 0x07
    const val CMD_SPORTS: Byte = 0x13
    const val CMD_PREFERENCES: Byte = 0x0a
    const val CMD_SYNC_HEART_RATE: Byte = 0x15
    const val CMD_AUTO_HR_PREF: Byte = 0x16
    const val CMD_REALTIME_HEART_RATE: Byte = 0x1e
    const val CMD_GOALS: Byte = 0x21
    const val CMD_AUTO_SPO2_PREF: Byte = 0x2c
    const val CMD_PACKET_SIZE: Byte = 0x2f
    const val CMD_AUTO_STRESS_PREF: Byte = 0x36
    const val CMD_SYNC_STRESS: Byte = 0x37
    const val CMD_AUTO_HRV_PREF: Byte = 0x38
    const val CMD_SYNC_HRV: Byte = 0x39
    const val CMD_AUTO_TEMP_PREF: Byte = 0x3a
    const val CMD_SYNC_ACTIVITY: Byte = 0x43
    const val CMD_TODAYS_SPORTS: Byte = 0x48
    const val CMD_FIND_DEVICE: Byte = 0x50
    const val CMD_MANUAL_HEART_RATE: Byte = 0x69
    const val CMD_NOTIFICATION: Byte = 0x73
    const val CMD_BIG_DATA_V2: Byte = 0xbc.toByte()
    const val CMD_FACTORY_RESET: Byte = 0xff.toByte()

    const val PREF_READ: Byte = 0x01
    const val PREF_WRITE: Byte = 0x02
    const val PREF_DELETE: Byte = 0x03

    const val NOTIFICATION_NEW_HR_DATA: Byte = 0x01
    const val NOTIFICATION_NEW_SPO2_DATA: Byte = 0x03
    const val NOTIFICATION_NEW_STEPS_DATA: Byte = 0x04
    const val NOTIFICATION_BATTERY_LEVEL: Byte = 0x0c
    const val NOTIFICATION_LIVE_ACTIVITY: Byte = 0x12

    const val BIG_DATA_TYPE_TEMPERATURE: Byte = 0x25
    const val BIG_DATA_TYPE_SLEEP: Byte = 0x27
    const val BIG_DATA_TYPE_SPO2: Byte = 0x2a

    const val SLEEP_TYPE_LIGHT: Byte = 0x02
    const val SLEEP_TYPE_DEEP: Byte = 0x03
    const val SLEEP_TYPE_REM: Byte = 0x04
    const val SLEEP_TYPE_AWAKE: Byte = 0x05
}