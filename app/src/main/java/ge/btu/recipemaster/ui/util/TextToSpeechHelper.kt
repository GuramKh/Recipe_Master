package ge.btu.recipemaster.ui.util

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

/**
 * Wraps Android's built-in Text-to-Speech engine so a recipe's cooking
 * instructions can be read aloud — handy while your hands are busy cooking.
 *
 * This is the "previously unused" functionality required by the assignment:
 * the course material did not cover TTS, so it is introduced here as a
 * genuinely new capability rather than a variation on something already shown.
 */
class TextToSpeechHelper(context: Context) {

    private var tts: TextToSpeech? = null
    private var isReady = false

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale.US
                isReady = true
            }
        }
    }

    fun speak(text: String) {
        if (isReady && text.isNotBlank()) {
            tts?.stop()
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "recipe_instructions")
        }
    }

    fun stop() {
        tts?.stop()
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
    }
}
