package com.github.schaka.colmi_bluetooth_client


import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders.CHARACTERISTIC_COMMAND
import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders.CHARACTERISTIC_NOTIFY_V1
import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders.CHARACTERISTIC_NOTIFY_V2
import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders.CHARACTERISTIC_SERVICE_V1
import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders.CHARACTERISTIC_SERVICE_V2
import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders.CHARACTERISTIC_WRITE
import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders.CMD_BATTERY
import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders.CMD_BIG_DATA_V2
import com.github.schaka.colmi_bluetooth_client.ProtocolHeaders.CMD_SYNC_ACTIVITY
import com.github.schaka.colmi_bluetooth_client.battery.BatteryInfo
import com.github.schaka.colmi_bluetooth_client.battery.BatteryRequest
import com.github.schaka.colmi_bluetooth_client.blink.BlinkTwiceRequest
import com.github.schaka.colmi_bluetooth_client.activity.ActivityDataRequest
import com.github.schaka.colmi_bluetooth_client.activity.ActivityInfo
import com.github.schaka.colmi_bluetooth_client.activity.SportsRequest
import com.github.schaka.colmi_bluetooth_client.bloodoxygen.BloodOxygenInfo
import com.github.schaka.colmi_bluetooth_client.bloodoxygen.BloodOxygenRequest
import com.github.schaka.colmi_bluetooth_client.command.ResponsePacket
import com.github.schaka.colmi_bluetooth_client.command.bigdata.BigDataResponsePacket
import com.github.schaka.colmi_bluetooth_client.event_receiver.CompletableListResponseSubscriber
import com.github.schaka.colmi_bluetooth_client.event_receiver.CompletableResponseSubscriber
import com.github.schaka.colmi_bluetooth_client.sleep.SleepInfo
import com.github.schaka.colmi_bluetooth_client.sleep.SleepInfoRequest
import org.simplejavable.Peripheral
import java.util.concurrent.Executors
import java.util.concurrent.Future
import java.util.concurrent.SubmissionPublisher

class Ring(peripheral: Peripheral) : Device(peripheral) {

    private val threadpool = Executors.newVirtualThreadPerTaskExecutor()
    private val notifications: SubmissionPublisher<ResponsePacket> = SubmissionPublisher<ResponsePacket>(threadpool, 128)

    fun pair() {
        if (!peripheral.isPaired && !peripheral.isConnected && peripheral.isConnectable) {
            println("Pairing with ${peripheral.address}")
            safeConnect(peripheral)
            subscribe(false)
        } else {
            subscribe(true)
        }
    }

    fun subscribe(connect: Boolean = false) {
        if ( connect && !peripheral.isConnected && peripheral.isConnectable) {
            println("Connecting to ${peripheral.address}")
            safeConnect(peripheral)
        }

        threadpool.run { Reconnectable(peripheral) }

        peripheral.notify(CHARACTERISTIC_SERVICE_V1, CHARACTERISTIC_NOTIFY_V1, {
            println("V1 Packet " + ResponsePacket(it))
            notifications.submit(ResponsePacket(it))
        })

        peripheral.notify(CHARACTERISTIC_SERVICE_V2, CHARACTERISTIC_NOTIFY_V2, {
            println("V2 Packet " + ResponsePacket(it))
            notifications.submit(BigDataResponsePacket(it))
        })
    }

    fun getBatteryInfo(): Future<BatteryInfo> {
        val subscriber = CompletableResponseSubscriber<BatteryInfo>(CMD_BATTERY)
        notifications.subscribe(subscriber)

        peripheral.writeCommand(CHARACTERISTIC_SERVICE_V1, CHARACTERISTIC_WRITE,BatteryRequest().packet.bytes)
        return subscriber.toCompletableFuture()
    }

    fun blinkTwice() {
        peripheral.writeCommand(CHARACTERISTIC_SERVICE_V1, CHARACTERISTIC_WRITE, BlinkTwiceRequest().packet.bytes)
    }

    fun sports() {
        peripheral.writeCommand(CHARACTERISTIC_SERVICE_V1, CHARACTERISTIC_WRITE, SportsRequest().packet.bytes)
    }

    fun activity(): Future<List<ActivityInfo>> {
        val subscriber = CompletableListResponseSubscriber<ActivityInfo>(CMD_SYNC_ACTIVITY)
        notifications.subscribe(subscriber)
        peripheral.writeCommand(CHARACTERISTIC_SERVICE_V1, CHARACTERISTIC_WRITE, ActivityDataRequest().packet.bytes)
        return subscriber.toCompletableFuture()
    }

    fun bloodOxygen(): Future<List<BloodOxygenInfo>> {
        val subscriber = CompletableListResponseSubscriber<BloodOxygenInfo>(CMD_BIG_DATA_V2, timeout = 5000L)
        notifications.subscribe(subscriber)
        peripheral.writeCommand(CHARACTERISTIC_SERVICE_V2, CHARACTERISTIC_COMMAND, BloodOxygenRequest().packet.bytes)
        return subscriber.toCompletableFuture()
    }

    fun sleepInfo(): Future<List<SleepInfo>> {
        val subscriber = CompletableListResponseSubscriber<SleepInfo>(CMD_BIG_DATA_V2, timeout = 5000L)
        notifications.subscribe(subscriber)
        peripheral.writeCommand(CHARACTERISTIC_SERVICE_V2, CHARACTERISTIC_COMMAND, SleepInfoRequest().packet.bytes)
        return subscriber.toCompletableFuture()
    }

    private fun safeConnect(peripheral: Peripheral) {
        try {
            peripheral.connect()
        } catch (e: Exception) {
            Thread.sleep(100)
            safeConnect(peripheral)
        }
    }

    /**
     * This class is responsible for keeping the connection to the Ring active.
     * The ring may lose connectivity for a variety of reasons, so restoring the connection and monitoring the connected state becomes important.
     */
    private class Reconnectable(
        val peripheral: Peripheral
    ): Runnable {


        override fun run() {
            while (true) {
                if (peripheral.isConnected) {
                    continue
                }

                if (peripheral.isConnectable) {
                    try {
                        peripheral.connect()
                    } catch (e: Exception) {
                        println("Failed to re-connect to ${peripheral.address}, trying again later")
                    }
                }

                Thread.sleep(50)
            }
        }

    }
}