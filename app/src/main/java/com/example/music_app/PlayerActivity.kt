package com.example.music_app

import android.annotation.SuppressLint
import android.content.ComponentName
import android.content.Intent
import android.content.ServiceConnection
import android.media.MediaPlayer
import android.os.Bundle
import android.os.IBinder
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.example.music_app.databinding.ActivityPlayerBinding

class PlayerActivity : AppCompatActivity() , ServiceConnection{

    companion object {
        lateinit var musicListPA : ArrayList<Music>
        var songPosition: Int = 0

        var isPlaying: Boolean = false

        var musicService: MusicService? = null

        @SuppressLint("StaticFieldLeak")
        lateinit var binding: ActivityPlayerBinding

    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setTheme(R.style.coolPink)
        binding = ActivityPlayerBinding.inflate((layoutInflater))
        setContentView(binding.root)
        val intent = Intent(this , MusicService::class.java)
        bindService(intent , this , BIND_AUTO_CREATE)
        startService(intent)
        initializeLayout()
        binding.playPauseBtnPA.setOnClickListener {
            if(isPlaying) pauseMusic()
            else playMusic()

        }
        binding.previousBtnPA.setOnClickListener {
            preNextSong(false)

        }
        binding.nextBtnPA.setOnClickListener {
            preNextSong(true)

        }

    }
    private fun setLayout(){
        Glide.with(this)
            .load(musicListPA[songPosition].artUri)
            .apply(RequestOptions().placeholder(R.drawable.amo_playstore))
            .into(binding.songImgPA)
        binding.songNamePA.text = musicListPA[songPosition].title

    }

    private fun initializeLayout(){
        songPosition = intent.getIntExtra("index", 0)
        when(intent.getStringExtra("class")){
            "MusicAdapter" -> {
                musicListPA = ArrayList()
                musicListPA.addAll(MainActivity.MusicListMA)
                setLayout()

            }
            "MainActivity"-> {
                musicListPA = ArrayList()
                musicListPA.addAll(MainActivity.MusicListMA)
                musicListPA.shuffle()
                setLayout()

            }
        }
    }
    private fun playMusic(){
        binding.playPauseBtnPA.setImageResource(R.drawable.pause_icon)
        musicService!!.showNotification(R.drawable.pause_icon)
        isPlaying = true
        musicService!!.mediaPlayer!!.start()

    }
    private fun pauseMusic(){
        binding.playPauseBtnPA.setImageResource(R.drawable.play_icon)
        musicService!!.showNotification(R.drawable.play_icon)
        isPlaying =false
        musicService!!.mediaPlayer!!.pause()

    }

    private fun preNextSong(increment: Boolean) {
        if(increment){
            setSongPostion(true)
            ++songPosition
            setLayout()
            createMediaPlayer()

        } else{
            setSongPostion(false)
            --songPosition
            setLayout()
            createMediaPlayer()
        }
    }



    override fun onServiceConnected(
        name: ComponentName?,
        service: IBinder?
    ) {
        var binder = service as MusicService.MyBinder
        musicService = binder.currentService()
        createMediaPlayer()

    }

    override fun onServiceDisconnected(name: ComponentName?) {
        musicService = null
    }
}