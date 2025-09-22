package com.example.periodicgame

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.periodicgame.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set up Navigation
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController



        // Start the background music when the app starts
        MusicService.startMusic(this)
    }

    override fun onResume() {
        super.onResume()
        // Ensure music continues playing when returning to the app
        MusicService.startMusic(this)
    }

    override fun onPause() {
        super.onPause()
        // Pause music when leaving the app
        MusicService.stopMusic()
    }

    override fun onDestroy() {
        super.onDestroy()
        // Release the music player resources when the app is closed
        MusicService.releaseMusic()
    }
}
