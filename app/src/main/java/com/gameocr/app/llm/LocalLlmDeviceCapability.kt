package com.gameocr.app.llm

import android.os.Build
import javax.inject.Inject
import javax.inject.Singleton

/** Single source of truth for the native on-device LLM runtime requirement. */
@Singleton
class LocalLlmDeviceCapability @Inject constructor() {
    fun isSupported(): Boolean = supportsDevice(Build.VERSION.SDK_INT, Build.SUPPORTED_ABIS)

    companion object {
        internal fun supportsSdk(sdkInt: Int): Boolean =
            sdkInt >= Build.VERSION_CODES.TIRAMISU

        /** llama.cpp native libraries are currently shipped only for 64-bit ARM. */
        internal fun supportsDevice(sdkInt: Int, supportedAbis: Array<String>): Boolean =
            supportsSdk(sdkInt) && supportedAbis.any { it == "arm64-v8a" }
    }
}
