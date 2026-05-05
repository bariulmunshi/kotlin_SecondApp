package com.example.kotlinsecond_app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MarksheetActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout_marksheet)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Marksheet"
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
