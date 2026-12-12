package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/**
 * 100% offline synthesized game sound effects using Android AudioTrack PCM generation.
 * No external audio files required.
 */
class SoundEffectPlayer {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val sampleRate = 22050

    @Volatile
    var isEnabled: Boolean = true

    fun playTap() {
        if (!isEnabled) return
        playSequence(listOf(660.0 to 35))
    }

    fun playTick() {
        if (!isEnabled) return
        playSequence(listOf(920.0 to 28))
    }

    fun playCorrect() {
        if (!isEnabled) return
        playSequence(
            listOf(
                523.25 to 70, // C5
                659.25 to 70, // E5
                783.99 to 120 // G5
            )
        )
    }

    fun playWrong() {
        if (!isEnabled) return
        playSequence(
            listOf(
                240.0 to 110,
                175.0 to 180
            )
        )
    }

    fun playCoin() {
        if (!isEnabled) return
        playSequence(
            listOf(
                1046.5 to 55, // C6
                1318.5 to 110 // E6
            )
        )
    }

    fun playLevelUp() {
        if (!isEnabled) return
        playSequence(
            listOf(
                523.25 to 80,
                659.25 to 80,
                783.99 to 80,
                1046.5 to 200
            )
        )
    }

    private fun playSequence(notes: List<Pair<Double, Int>>) {
        scope.launch {
            runCatching {
                val totalSamples = notes.sumOf { (_, ms) -> (sampleRate * ms) / 1000 }
                if (totalSamples <= 0) return@runCatching
                val pcm = ShortArray(totalSamples)
                var offset = 0
                for ((freq, ms) in notes) {
                    val count = (sampleRate * ms) / 1000
                    for (i in 0 until count) {
                        val t = i.toDouble() / sampleRate
                        val envelope = exp(-4.5 * i / count.coerceAtLeast(1))
                        val wave = sin(2.0 * PI * freq * t)
                        pcm[offset + i] = (wave * envelope * 0.35 * Short.MAX_VALUE).toInt().toShort()
                    }
                    offset += count
                }

                val attributes = AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_GAME)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()

                val format = AudioFormat.Builder()
                    .setSampleRate(sampleRate)
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()

                val track = AudioTrack.Builder()
                    .setAudioAttributes(attributes)
                    .setAudioFormat(format)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .setBufferSizeInBytes(pcm.size * 2)
                    .build()

                track.write(pcm, 0, pcm.size)
                track.play()
                val totalMs = notes.sumOf { it.second }.toLong()
                Thread.sleep(totalMs + 60L)
                track.stop()
                track.release()
            }
        }
    }
}
