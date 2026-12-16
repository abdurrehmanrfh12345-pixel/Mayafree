package com.jarvis.assistant.audio

import android.content.Context
import android.util.Log
import org.tensorflow.lite.DataType
import org.tensorflow.lite.Interpreter
import java.io.File

/**
 * NAYRA on-device voice brain — loads the Maya-derived models and runs the offline
 * voice pipeline:
 *
 *  1. Silero VAD  (guardian/silero_vad.tflite)  — WORKING: 16 kHz mono PCM -> speech prob
 *  2. Wake-word   (wakeword folder)             — SCAFFOLD: mel -> embedding -> stage2 -> hey/wake
 *
 * The wake-word preprocessing (mel-spectrogram params, frame size, classifier wiring) is
 * verified at runtime via [logTensorInfo]. Until those shapes are confirmed against the
 * unpacked models (or the obfuscated Maya core staged in `maya_source_reference/`),
 * [detectWake] safely returns false. VAD is fully operational.
 *
 * Models trained for "Maya"; pipeline is drop-in. Retrain weights Maya->NAYRA for the
 * actual wake phrase later.
 */
class NayraVoiceEngine(context: Context) {

    private val TAG = "NayraVoiceEngine"

    private var vad: Interpreter? = null
    private var vadStateI: IntArray? = null        // [1][128][2] int state
    private var vadStateF: FloatArray? = null      // [1][128][2] float state (alt dtype)

    private var mel: Interpreter? = null
    private var embed: Interpreter? = null
    private var stage2: Interpreter? = null
    private var wake: Interpreter? = null

    var isReady = false
        private set

    init {
        try {
            NayraMlAssets.unpackAll(context)
            val base = context.filesDir.path + "/nayra_models/"

            vad = Interpreter(File(base + "guardian/silero_vad.tflite"))
            logTensorInfo("silero_vad", vad!!)

            mel = Interpreter(File(base + "wakeword/melspectrogram.tflite"))
            embed = Interpreter(File(base + "wakeword/embedding_model.tflite"))
            stage2 = Interpreter(File(base + "wakeword/stage2_v7.tflite"))
            wake = Interpreter(File(base + "wakeword/hey_maya.tflite"))
            logTensorInfo("melspectrogram", mel!!)
            logTensorInfo("embedding", embed!!)
            logTensorInfo("stage2", stage2!!)
            logTensorInfo("hey_maya", wake!!)

            // Pre-allocate Silero VAD state (1,128,2). Dtype resolved lazily in vadProbability().
            vadStateI = IntArray(1 * 128 * 2)
            vadStateF = FloatArray(1 * 128 * 2)

            isReady = true
            Log.i(TAG, "NayraVoiceEngine ready")
        } catch (e: Exception) {
            Log.e(TAG, "Init failed: ${e.message}", e)
        }
    }

    /**
     * Silero VAD. Feed exactly 512 mono 16 kHz samples normalised to [-1,1].
     * Returns speech probability in [0,1]. Maintains internal recurrent state.
     */
    fun vadProbability(frame512: FloatArray): Float {
        val interp = vad ?: return 0f
        return try {
            val inX = arrayOf(frame512)
            val inputs = arrayOfNulls<Any>(3)
            val outputs = HashMap<Int, Any>()

            val stateType = interp.getInputTensor(1).dataType()
            val srType = interp.getInputTensor(2).dataType()
            val newStateOut: Any

            if (stateType == DataType.FLOAT32) {
                val inState = Array(1) { Array(128) { FloatArray(2) } }
                vadStateF?.let { st ->
                    var k = 0
                    for (i in 0 until 128) for (j in 0 until 2) inState[0][i][j] = st[k++]
                }
                inputs[1] = inState
                newStateOut = Array(1) { Array(128) { FloatArray(2) } }
            } else {
                val inState = Array(1) { Array(128) { IntArray(2) } }
                vadStateI?.let { st ->
                    var k = 0
                    for (i in 0 until 128) for (j in 0 until 2) inState[0][i][j] = st[k++]
                }
                inputs[1] = inState
                newStateOut = Array(1) { Array(128) { IntArray(2) } }
            }
            inputs[0] = inX
            inputs[2] = if (srType == DataType.FLOAT32) floatArrayOf(16000f) else intArrayOf(16000)
            outputs[0] = arrayOf(FloatArray(1))
            outputs[1] = newStateOut

            interp.runForMultipleInputsOutputs(inputs, outputs)

            // Persist new state
            if (stateType == DataType.FLOAT32) {
                val o = outputs[1] as Array<*>
                val arr = (o[0] as Array<*>)
                vadStateF?.let { st ->
                    var k = 0
                    for (i in 0 until 128) for (j in 0 until 2) {
                        st[k++] = (arr[i] as FloatArray)[j]
                    }
                }
            } else {
                val o = outputs[1] as Array<*>
                val arr = (o[0] as Array<*>)
                vadStateI?.let { st ->
                    var k = 0
                    for (i in 0 until 128) for (j in 0 until 2) {
                        st[k++] = (arr[i] as IntArray)[j]
                    }
                }
            }
            ((outputs[0] as Array<*>)[0] as FloatArray)[0].coerceIn(0f, 1f)
        } catch (e: Exception) {
            Log.e(TAG, "vadProbability error: ${e.message}", e)
            0f
        }
    }

    /**
     * Wake-word detection SCAFFOLD. [pcm16kMono] is normalised [-1,1] 16 kHz audio.
     * TODO: confirm melspectrogram input shape + chain mel -> embed -> stage2 -> hey/wake
     * from the logged tensor shapes or `maya_source_reference/`. Returns false until tuned.
     */
    fun detectWake(pcm16kMono: FloatArray): Boolean {
        if (mel == null || embed == null || stage2 == null || wake == null) return false
        Log.v(TAG, "detectWake(${pcm16kMono.size} samples) — scaffold, not yet active")
        return false
    }

    private fun logTensorInfo(name: String, interp: Interpreter) {
        try {
            val sb = StringBuilder("$name in:")
            for (i in 0 until interp.inputTensorCount) {
                interp.getInputTensor(i).let { sb.append(" [${it.shape().contentToString()} ${it.dataType()}]") }
            }
            sb.append(" out:")
            for (i in 0 until interp.outputTensorCount) {
                interp.getOutputTensor(i).let { sb.append(" [${it.shape().contentToString()} ${it.dataType()}]") }
            }
            Log.i(TAG, sb.toString())
        } catch (e: Exception) {
            Log.w(TAG, "tensor info failed for $name")
        }
    }

    fun release() {
        vad?.close(); mel?.close(); embed?.close(); stage2?.close(); wake?.close()
        vad = null; mel = null; embed = null; stage2 = null; wake = null
        isReady = false
    }
}
