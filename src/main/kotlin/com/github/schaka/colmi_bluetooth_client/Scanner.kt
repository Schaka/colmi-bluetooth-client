package com.github.schaka.colmi_bluetooth_client

import org.simplejavable.Adapter
import org.simplejavable.Peripheral
import java.util.concurrent.Callable
import java.util.concurrent.CopyOnWriteArraySet
import java.util.concurrent.Executors
import java.util.concurrent.Future
import java.util.function.Predicate

class Scanner(
    private val adapter: Adapter
) {

    val threadpool = Executors.newVirtualThreadPerTaskExecutor()

    fun findAllDevices(): Future<Set<Device>> {
        assertNoScanInProgress()

        val listScanable = ListScanable()
        adapter.setEventListener(listScanable)
        adapter.scanFor(30000) // seems to actually block - what good is the callback then?
        return threadpool.submit(listScanable)
    }

    fun findDevice(deviceId: String): Future<Device> {
        assertNoScanInProgress()

        val deviceScanable = DeviceScanable (
            {it.identifier.toString() == deviceId},
            {adapter.scanStop()},
            { Device(it) } )
        adapter.setEventListener(deviceScanable)
        adapter.scanStart()
        return threadpool.submit(deviceScanable)
    }

    fun findRing(): Future<Ring> {
        assertNoScanInProgress()

        val deviceScanable = DeviceScanable ({
            device -> !device.identifier.toString().isEmpty() && Rings.entries.any { device.identifier.toString().startsWith(it.name) }},
            {adapter.scanStop()} ,
            { Ring(it) }
        )
        adapter.setEventListener(deviceScanable)
        adapter.scanStart()
        return threadpool.submit(deviceScanable)
    }

    private fun assertNoScanInProgress() {
        if (adapter.scanIsActive)
            throw IllegalStateException("Scanning is already in progress.")
    }

    private class ListScanable: Adapter.EventListener, Callable<Set<Device>> {

        private var scanDone = false
        var devices = CopyOnWriteArraySet<Device>()

        override fun onScanStart() {

        }

        override fun onScanStop() {
            scanDone = true
        }

        override fun onScanUpdated(p0: Peripheral) {
            devices.add(Device(p0))
        }

        override fun onScanFound(p0: Peripheral) {
            devices.add(Device(p0))
        }

        override fun call(): Set<Device> {
            while (!scanDone) {
                Thread.sleep(100)
            }
            return devices
        }

    }

    private class DeviceScanable<T : Device>(
        val predicate: Predicate<Peripheral>,
        val scanstop: Runnable,
        val mapper: (Peripheral) -> T,
        val timeout: Long = 30000): Adapter.EventListener, Callable<T> {

        private var device: Peripheral? = null

        override fun onScanStart() {
        }

        override fun onScanStop() {
        }

        override fun onScanUpdated(p0: Peripheral) {
            if (predicate.test(p0)) {
                device = p0
            }
        }

        override fun onScanFound(p0: Peripheral) {
            if (predicate.test(p0)) {
                device = p0
            }
        }

        override fun call(): T {
            var timePassed: Long = 0
            while (device == null && timePassed < timeout) {
                Thread.sleep(100)
                timePassed+=100
            }
            if (timePassed >= timeout) {
                throw IllegalStateException("Device not found. Ran into timeout.")
            }
            scanstop.run()
            return mapper.invoke(device!!)
        }

    }
}