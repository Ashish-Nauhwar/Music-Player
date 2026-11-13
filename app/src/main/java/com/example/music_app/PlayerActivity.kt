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
    private fun createMediaPlayer(){
        try {
            if(musicService!!.mediaPlayer == null) musicService!!.mediaPlayer = MediaPlayer()
            musicService!!.mediaPlayer!!.reset()
            musicService!!.mediaPlayer!!.setDataSource(musicListPA[songPosition].path)
            musicService!!.mediaPlayer!!.prepare()
            musicService!!.mediaPlayer!!.start()
            isPlaying = true
            binding.playPauseBtnPA.setImageResource(R.drawable.pause_icon)

        }catch (e: Exception){
            return
        }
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

    private fun setSongPostion(increment: Boolean){
        if(increment){
            if(musicListPA.size -1 == songPosition){
                songPosition = 0
            }else{
                ++songPosition
            }

        }else{
            if(songPosition == 0){
                songPosition = musicListPA.size - 1
            }else{
                --songPosition
            }

        }
    }

    override fun onServiceConnected(
        name: ComponentName?,
        service: IBinder?
    ) {
        var binder = service as MusicService.MyBinder
        musicService = binder.currentService()
        createMediaPlayer()
        musicService!!.showNotification(R.drawable.pause_icon)
    }

    override fun onServiceDisconnected(name: ComponentName?) {
        musicService = null
    }
}