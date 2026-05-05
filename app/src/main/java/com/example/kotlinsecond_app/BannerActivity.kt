package com.example.kotlinsecond_app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class BannerActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout_banner)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Banner"
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
