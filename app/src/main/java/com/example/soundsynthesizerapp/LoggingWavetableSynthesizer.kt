package com.example.soundsynthesizerapp

import android.util.Log

class LoggingWavetableSynthesizer: WavetableSynthesizer {
    private var isPlaying = false
    private val TAG = "LoggingWavetableSynthesizer"

    override suspend fun play() {
        Log.d(TAG, "play() called.")
    }

    override suspend fun stop() {
        TODO("Not yet implemented")
    }

    override suspend fun isPlaying() {
        TODO("Not yet implemented")
    }

    override suspend fun setFrequency(frequencyInHz: Float) {
        TODO("Not yet implemented")
    }

    override suspend fun stop(volumeInDb: Float) {
        TODO("Not yet implemented")
    }

    override suspend fun setWavetable(wavetable: Wavetable) {
        TODO("Not yet implemented")
    }
}