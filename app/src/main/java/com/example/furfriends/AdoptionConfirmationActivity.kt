package com.example.furfriends

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class AdoptionConfirmationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_adoption_confirmation)

        // --- Click Listeners ---
        val backArrow: ImageView = findViewById(R.id.iv_back_arrow_confirm)
        backArrow.setOnClickListener {
            finish() // Close the activity and go back
        }

        val confirmButton: Button = findViewById(R.id.btn_confirm_adoption)
        confirmButton.setOnClickListener {
            // Handle final adoption request logic here
            // For example, send data to a server and then show a success message.
        }
    }
}
