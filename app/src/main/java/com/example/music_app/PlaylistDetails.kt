package com.example.music_app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.music_app.databinding.ActivityPlaylistDetailsBinding

class PlaylistDetails : AppCompatActivity() {

    lateinit var binding : ActivityPlaylistDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.coolPink)
        binding = ActivityPlaylistDetailsBinding.inflate(layoutInflater)
        setContentView(R.layout.activity_playlist_details2)
        setContentView(binding.root)

    }
}