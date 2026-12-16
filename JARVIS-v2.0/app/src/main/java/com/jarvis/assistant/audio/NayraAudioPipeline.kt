package com.jarvis.assistant.audio

import android.content.Context
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import java.util.concurrent.atomic.AtomicBoolean

/**
 * Connects JARVIS [AudioRecorder] (16 kHz mono PCM, 20 ms chunks) to the NAYRA
 * voice brain. Runs Silero VAD per 512-sample frame on the audio thread and fires
 * callbacks when the user starts/stops speaking and when a wake-word is detected.
 *
 * This is the single integration point between JARVIS's existing audio capture and the
 * Maya-derived NAYRA models.
 */
class NayraAudioPipeline(context: Context) {

    private val TAG = "NayraAudioPipeline"
    private val engine = NayraVoiceEngine(context)
    private var recorder: AudioRecorder? = null

    var onSpeech: ((Boolean) -> Unit)? = null
    var onWake: (() -> Unit)? = null

    private val frame = FloatArray(512)
    private var frameIdx = 0
    private val speaking = AtomicBoolean(false)

    // Rolling 1 s buffer (16 kHz) fed to the wake-word detector while speech is active.
    private val wakeBuf = FloatArray(16000)
    private var wakePos = 0

    fun start(scope: CoroutineScope) {
        if (!engine.isReady) {
            Log.e(TAG, "NayraVoiceEngine not ready — cannot start pipeline")
            return
        }
        val rec = AudioRecorder { chunk, _, _ ->
            if (chunk.isEmpty()) return@AudioRecorder
            feedChunk(chunk)
        }
        recorder = rec
        rec.start(scope)
        Log.i(TAG, "NAYRA audio pipeline started")
    }

    @Synchronized
    private fun feedChunk(chunk: ByteArray) {
        val shorts = chunk.size / 2
        var off = 0
        for (i in 0 until shorts) {
            val s = ((chunk[off + 1].toInt() shl 8) or (chunk[off].toInt() and 0xFF)).toShort()
            off += 2
            val sample = s / 32768f
            frame[frameIdx++] = sample
            if (frameIdx == 512) {
                frameIdx = 0
                val p = engine.vadProbability(frame.copyOf())
                val nowSpeaking = p > 0.5f
                if (nowSpeaking != speaking.get()) {
                    speaking.set(nowSpeaking)
                    onSpeech?.invoke(nowSpeaking)
                }
                if (nowSpeaking) {
                    // accumulate into rolling wake buffer
                    for (x in frame) {
                        wakeBuf[wakePos] = x
                        wakePos = (wakePos + 1) % wakeBuf.size
                    }
                    if (engine.detectWake(wakeBuf)) {
                        onWake?.invoke()
                    }
                }
            }
        }
    }

    fun stop() {
        recorder?.stop()
        recorder = null
        Log.i(TAG, "NAYRA audio pipeline stopped")
    }

    fun release() {
        stop()
        engine.release()
    }
}
