package com.example.periodicgame

import android.content.Context
import android.media.MediaPlayer
import com.example.periodicgame.R

object MusicService {
    private var mediaPlayer: MediaPlayer? = null

    fun startMusic(context: Context) {
        if (mediaPlayer == null) {
            mediaPlayer = MediaPlayer.create(context, R.raw.gamesound)
            mediaPlayer?.isLooping = true // Set looping
            mediaPlayer?.start() // Start playback
        } else if (!mediaPlayer!!.isPlaying) {
            mediaPlayer?.start()
        }
    }

    fun stopMusic() {
        mediaPlayer?.pause() // Pause playback
    }

    fun releaseMusic() {
        mediaPlayer?.release()
        mediaPlayer = null
    }

    fun isPlaying(): Boolean {
        return mediaPlayer?.isPlaying ?: false
    }
}
