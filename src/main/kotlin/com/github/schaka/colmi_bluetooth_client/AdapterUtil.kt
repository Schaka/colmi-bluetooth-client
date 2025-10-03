package com.github.schaka.colmi_bluetooth_client

import org.simplejavable.Adapter

object AdapterUtil {

    @JvmStatic
    fun getAdapter(): Adapter {
        val adapters = Adapter.getAdapters()

        if (adapters.isEmpty()) {
            throw IllegalStateException("No bluetooth adapters found.")
        }

        return adapters.first(this::isValid)
    }

    private fun isValid(adapter: Adapter): Boolean {
        try {
            adapter.address
        }
        catch (e: Exception) {
            return false
        }
        return true
    }
}