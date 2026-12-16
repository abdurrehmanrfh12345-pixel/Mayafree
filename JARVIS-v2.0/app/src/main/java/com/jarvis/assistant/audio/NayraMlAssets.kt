package com.jarvis.assistant.audio

import android.content.Context
import android.content.res.AssetManager
import android.util.Log
import java.io.File
import java.io.FileOutputStream

/**
 * NAYRA ML asset unpacker.
 *
 * Maya-derived .tflite models live in JARVIS `assets/` (wakeword/, guardian/, dtln/,
 * hasi/, mlkit_barcode_models/). TensorFlow Lite cannot read directly from the APK asset
 * stream, so we unpack them to internal storage on first launch — mirroring the proven
 * pattern from [VoskModelManager].
 *
 * Source of models: extracted `mayacode` archive (the "Maya" voice assistant app),
 * wired into NAYRA per user request.
 */
object NayraMlAssets {
    private const val TAG = "NayraMlAssets"

    private val MODEL_FOLDERS = listOf(
        "wakeword", "guardian", "dtln", "hasi", "mlkit_barcode_models"
    )

    fun unpackAll(context: Context) {
        for (folder in MODEL_FOLDERS) {
            unpackAssetFolder(context.assets, folder, File(context.filesDir, "nayra_models/$folder"))
        }
        Log.i(TAG, "NAYRA ML models unpacked -> ${context.filesDir}/nayra_models")
    }

    fun modelPath(context: Context, relative: String): String =
        File(context.filesDir, "nayra_models/$relative").absolutePath

    private fun unpackAssetFolder(am: AssetManager, from: String, to: File) {
        val list = am.list(from)
        if (list.isNullOrEmpty()) {
            // Leaf: a single file
            try {
                am.open(from).use { input ->
                    to.parentFile?.mkdirs()
                    FileOutputStream(to).use { out -> input.copyTo(out) }
                }
            } catch (e: Exception) {
                Log.w(TAG, "copy failed $from: ${e.message}")
            }
        } else {
            to.mkdirs()
            for (item in list) {
                val child = if (from.isEmpty()) item else "$from/$item"
                unpackAssetFolder(am, child, File(to, item))
            }
        }
    }
}
