package org.disspair.disspair

import android.bluetooth.BluetoothDevice
import org.junit.Assert.assertEquals
import org.junit.Test

class DeviceItemTest {
    private fun paired(bluetoothType: Int) =
        DeviceItem("Mouse", "00:00:00:00:00:00", "PAIRED", 0, bluetoothType = bluetoothType)

    @Test fun pairedLeOpensGattAndKeepsPairedLabel() {
        val device = paired(BluetoothDevice.DEVICE_TYPE_LE)
        assertEquals(AnalysisMode.GATT, device.analysisMode)
        assertEquals("PAIRED", device.type)
    }

    @Test fun pairedClassicKeepsClassicAnalysis() {
        assertEquals(AnalysisMode.CLASSIC, paired(BluetoothDevice.DEVICE_TYPE_CLASSIC).analysisMode)
    }

    @Test fun ambiguousBondsRequireAChoice() {
        assertEquals(AnalysisMode.CHOOSE, paired(BluetoothDevice.DEVICE_TYPE_DUAL).analysisMode)
        assertEquals(AnalysisMode.CHOOSE, paired(BluetoothDevice.DEVICE_TYPE_UNKNOWN).analysisMode)
    }

    @Test fun scanResultsKeepTheirTransportEvenOnDualModeDevices() {
        val device = paired(BluetoothDevice.DEVICE_TYPE_DUAL)
        assertEquals(AnalysisMode.GATT, device.copy(type = "BLE").analysisMode)
        assertEquals(AnalysisMode.CLASSIC, device.copy(type = "Classic").analysisMode)
    }
}
