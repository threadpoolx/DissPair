package org.disspair.disspair

import android.bluetooth.BluetoothDevice

internal enum class AnalysisMode { GATT, CLASSIC, CHOOSE }

data class DeviceItem(
    val name: String,
    val mac: String,
    val type: String,
    val rssi: Int,
    val deviceClass: Int? = null,
    val hasSpp: Boolean = false,
    val bluetoothType: Int = BluetoothDevice.DEVICE_TYPE_UNKNOWN
) {
    // A scan identifies the transport. A bond alone does not.
    internal val analysisMode: AnalysisMode
        get() = when (type) {
            "BLE" -> AnalysisMode.GATT
            "Classic" -> AnalysisMode.CLASSIC
            else -> when (bluetoothType) {
                BluetoothDevice.DEVICE_TYPE_LE -> AnalysisMode.GATT
                BluetoothDevice.DEVICE_TYPE_CLASSIC -> AnalysisMode.CLASSIC
                else -> AnalysisMode.CHOOSE
            }
        }
}
