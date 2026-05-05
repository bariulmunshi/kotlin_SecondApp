package com.example.kotlinsecond_app

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.kotlinsecond_app.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        // Profile বাটন ক্লিক করলে ProfileActivity-তে যাবে
        binding.contentMain.btnProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

        // Banner বাটন ক্লিক করলে BannerActivity-তে যাবে
        binding.contentMain.btnBanner.setOnClickListener {
            val intent = Intent(this, BannerActivity::class.java)
            startActivity(intent)
        }

        // Marksheet বাটন ক্লিক করলে MarksheetActivity-তে যাবে
        binding.contentMain.btnMarksheet.setOnClickListener {
            val intent = Intent(this, MarksheetActivity::class.java)
            startActivity(intent)
        }

        binding.fab.setOnClickListener {
            // FAB action
        }
    }
}
