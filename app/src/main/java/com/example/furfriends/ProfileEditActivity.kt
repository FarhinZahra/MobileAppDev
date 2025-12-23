package com.example.furfriends

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileEditActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile_edit)

        // --- Click Listeners ---
        val backArrow: ImageView = findViewById(R.id.iv_back_arrow_edit)
        backArrow.setOnClickListener {
            finish() // Close the activity and go back
        }

        val saveButton: TextView = findViewById(R.id.tv_save_button)
        saveButton.setOnClickListener {
            // Handle save profile logic here
        }
    }
}
