package com.gameocr.app.llm

import org.junit.Assert.assertEquals
import org.junit.Test

class LocalLlmDeviceCapabilityTest {
    @Test
    fun deviceSupport_requires64BitArm() {
        data class Case(val abis: Array<String>, val supported: Boolean)
        val cases = listOf(
            Case(arrayOf("armeabi-v7a", "armeabi"), false),
            Case(arrayOf("x86_64"), false),
            Case(arrayOf("x86"), false),
            Case(arrayOf("arm64-v8a", "armeabi-v7a"), true),
            Case(arrayOf("arm64-v8a"), true),
        )

        cases.forEach { case ->
            assertEquals(
                "abis=${case.abis.joinToString()}",
                case.supported,
                LocalLlmDeviceCapability.supportsDevice(case.abis),
            )
        }
    }
}
