package com.gameocr.app.llm

import android.os.Build
import org.junit.Assert.assertEquals
import org.junit.Test

class LocalLlmDeviceCapabilityTest {
    @Test
    fun sdkSupportBoundary_isTableDriven() {
        data class Case(val sdk: Int, val supported: Boolean)
        val cases = listOf(
            Case(Build.VERSION_CODES.O, false),
            Case(Build.VERSION_CODES.S_V2, false),
            Case(Build.VERSION_CODES.TIRAMISU - 1, false),
            Case(Build.VERSION_CODES.TIRAMISU, true),
            Case(Build.VERSION_CODES.VANILLA_ICE_CREAM, true),
        )

        cases.forEach { case ->
            assertEquals(
                "sdk=${case.sdk}",
                case.supported,
                LocalLlmDeviceCapability.supportsSdk(case.sdk),
            )
        }
    }

    @Test
    fun deviceSupport_requires64BitArmAndAndroid13() {
        data class Case(val sdk: Int, val abis: Array<String>, val supported: Boolean)
        val cases = listOf(
            Case(Build.VERSION_CODES.TIRAMISU, arrayOf("armeabi-v7a", "armeabi"), false),
            Case(Build.VERSION_CODES.TIRAMISU, arrayOf("x86_64"), false),
            Case(Build.VERSION_CODES.TIRAMISU - 1, arrayOf("arm64-v8a"), false),
            Case(Build.VERSION_CODES.TIRAMISU, arrayOf("arm64-v8a", "armeabi-v7a"), true),
            Case(Build.VERSION_CODES.VANILLA_ICE_CREAM, arrayOf("arm64-v8a"), true),
        )

        cases.forEach { case ->
            assertEquals(
                "sdk=${case.sdk}, abis=${case.abis.joinToString()}",
                case.supported,
                LocalLlmDeviceCapability.supportsDevice(case.sdk, case.abis),
            )
        }
    }
}
