package com.example.music_app

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.music_app.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Base_Theme_MusicApp)
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.shuffleBtn.setOnClickListener {
            android.util.Log.d("MusicApp", "The shuffle button was successfully clicked!")
            Toast.makeText(this@MainActivity, "Button Clicked" , Toast.LENGTH_SHORT).show()
        }

    }
}