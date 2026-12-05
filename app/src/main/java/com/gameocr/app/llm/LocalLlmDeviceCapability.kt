package com.gameocr.app.llm

import android.os.Build
import javax.inject.Inject
import javax.inject.Singleton

/** Single source of truth for native on-device LLM architecture support. */
@Singleton
class LocalLlmDeviceCapability @Inject constructor() {
    fun isSupported(): Boolean = supportsDevice(Build.SUPPORTED_ABIS)

    companion object {
        /** llama.cpp native libraries are shipped only for arm64-v8a. */
        internal fun supportsDevice(supportedAbis: Array<String>): Boolean =
            supportedAbis.any { it == "arm64-v8a" }
    }
}
