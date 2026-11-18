package com.example.music_app

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.example.music_app.PlayerActivity.Companion.musicListPA
import com.example.music_app.PlayerActivity.Companion.songPosition
import com.example.music_app.databinding.FragmentNowPlayingBinding


class NowPlaying : Fragment() {

    companion object {
        @SuppressLint("StaticFieldLeak")
        lateinit var binding: FragmentNowPlayingBinding
    }


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_now_playing, container, false)
        binding.root.visibility = View.INVISIBLE
        binding.playPauseBtnNp.setOnClickListener {
            if(PlayerActivity.isPlaying) {
                pauseMusic()
            } else {playMusic()}
        }
        binding.nextBtnNP.setOnClickListener {
            setSongPostion(increment = true)
            PlayerActivity.musicService!!.createMediaPlayer()
            Glide.with(this)
                .load(musicListPA[songPosition].artUri)
                .apply ( RequestOptions().placeholder(R.drawable.splash_screen).centerCrop() )
                .into(binding.songImgNP)
            binding.songNameNP.text = musicListPA[songPosition].title
            PlayerActivity.musicService!!.showNotification(R.drawable.pause_icon)
            playMusic()
        }
        binding.root.setOnClickListener {
            val intent = Intent(requireContext() , PlayerActivity::class.java)
            intent.putExtra("index" , PlayerActivity.songPosition)
            intent.putExtra("class" , "NowPlaying")
            ContextCompat.startActivity(requireContext() , intent , null)

        }
        return view
    }

    override fun onResume() {
        super.onResume()
        if(PlayerActivity.musicService != null){
            binding.root.visibility = View.VISIBLE
            binding.songNameNP.isSelected = true
            Glide.with(this)
                .load(musicListPA[songPosition].artUri)
                .apply(RequestOptions().placeholder(R.drawable.amo_playstore))
                .into(binding.songImgNP)
            binding.songNameNP.text = PlayerActivity.musicListPA[PlayerActivity.songPosition].title
            if(PlayerActivity.isPlaying) binding.playPauseBtnNp.setIconResource(R.drawable.pause_icon)
            else binding.playPauseBtnNp.setIconResource(R.drawable.play_icon)
        }
    }

    private fun playMusic(){
        PlayerActivity.musicService!!.mediaPlayer!!.start()
        binding.playPauseBtnNp.setIconResource(R.drawable.pause_icon)
        PlayerActivity.musicService!!.showNotification(R.drawable.pause_icon)
        PlayerActivity.binding.nextBtnPA.setImageResource(R.drawable.pause_icon)
        PlayerActivity.isPlaying = true
    }

    private fun pauseMusic(){
        PlayerActivity.musicService!!.mediaPlayer!!.pause()
        binding.playPauseBtnNp.setIconResource(R.drawable.play_icon)
        PlayerActivity.musicService!!.showNotification(R.drawable.play_icon)
        PlayerActivity.binding.nextBtnPA.setImageResource(R.drawable.play_icon)
        PlayerActivity.isPlaying = false

    }
}