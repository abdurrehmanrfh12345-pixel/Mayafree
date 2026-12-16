package com.jarvis.assistant.audio

/**
 * NAYRA voice persona library — sourced from Maya's 43 voice presets, now bundled in
 * `assets/voices` OGG files (venom ×17, maya ×13, friday ×13). Star-themed names.
 *
 * These are selectable voice identities for NAYRA. Wire into the persona/voice UI and
 * play the matching .ogg as the persona's signature sound.
 */
object NayraVoicePersonas {

    data class Persona(val id: String, val family: String, val display: String, val asset: String)

    private val VENOM = listOf(
        "Achernar", "Achird", "Algenib", "Algieba", "Alnilam", "Charon", "Enceladus",
        "Fenrir", "Iapetus", "Orus", "Puck", "Rasalgethi", "Sadachbia", "Sadaltager",
        "Schedar", "Umbriel", "Zubenelgenubi"
    )
    private val SHARED = listOf(
        "Aoede", "Autonoe", "Callirrhoe", "Despina", "Erinome", "Gacrux", "Kore",
        "Laomedeia", "Leda", "Pulcherrima", "Sulafat", "Vindemiatrix", "Zephyr"
    )

    val ALL: List<Persona> = buildList {
        for (n in VENOM) add(Persona("venom_$n", "venom", n, "voices/venom_$n.ogg"))
        for (n in SHARED) add(Persona("maya_$n", "maya", n, "voices/maya_$n.ogg"))
        for (n in SHARED) add(Persona("friday_$n", "friday", n, "voices/friday_$n.ogg"))
    }

    val families: Set<String> get() = ALL.map { it.family }.toSet()

    fun byFamily(family: String): List<Persona> = ALL.filter { it.family == family }
}
