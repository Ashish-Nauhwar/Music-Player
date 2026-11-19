package com.example.music_app

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.music_app.MainActivity.Companion.MusicListMA
import com.example.music_app.databinding.ActivityPlaylistBinding

class PlaylistActivity : AppCompatActivity() {
    private lateinit var adapter: PlaylistViewAdapter
    private lateinit var binding: ActivityPlaylistBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setTheme(R.style.coolPink)
        binding = ActivityPlaylistBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.playlistRv.setHasFixedSize(true)
        binding.playlistRv.setItemViewCacheSize(13)
        binding.playlistRv.layoutManager = GridLayoutManager(this@PlaylistActivity, 2)
        adapter = PlaylistViewAdapter(this, MusicListMA )
        binding.playlistRv.adapter = adapter
        binding.backBtnPLA.setOnClickListener { finish() }

    }
}