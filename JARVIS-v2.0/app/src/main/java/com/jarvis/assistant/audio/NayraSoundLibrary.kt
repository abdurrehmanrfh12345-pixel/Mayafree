package com.jarvis.assistant.audio

import android.content.Context
import android.media.MediaPlayer
import android.util.Log
import com.jarvis.assistant.R

/**
 * Plays the Maya-derived onboarding / feedback sounds now bundled in `res/raw/`
 * (welcome_perms_first, welcome_key, welcome_perms, welcome_home, sfx_win, modmc).
 * Lets NAYRA reuse Maya's polished SFX instead of only the procedural earcons.
 */
object NayraSoundLibrary {

    private const val TAG = "NayraSoundLibrary"

    fun playWelcomeHome(context: Context) = play(context, R.raw.welcome_home)
    fun playWelcomeKey(context: Context) = play(context, R.raw.welcome_key)
    fun playWelcomePerms(context: Context) = play(context, R.raw.welcome_perms)
    fun playWin(context: Context) = play(context, R.raw.sfx_win)
    fun playModMc(context: Context) = play(context, R.raw.modmc)

    private fun play(context: Context, resId: Int) {
        try {
            MediaPlayer.create(context, resId)?.apply {
                setOnCompletionListener { it.release() }
                start()
            }
        } catch (e: Exception) {
            Log.w(TAG, "play failed ($resId): ${e.message}")
        }
    }
}
