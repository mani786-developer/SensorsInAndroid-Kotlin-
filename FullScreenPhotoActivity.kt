package com.example.hardwareandsensors

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class FullScreenPhotoActivity : AppCompatActivity() {

    private lateinit var fullScreenImage: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_full_screen_photo)

        fullScreenImage = findViewById(R.id.fullScreenImage)

        // Get photo path from intent
        val photoPath = intent.getStringExtra("photoPath")
        photoPath?.let {
            Glide.with(this)
                .load(it)
                .into(fullScreenImage)
        }
    }
}
