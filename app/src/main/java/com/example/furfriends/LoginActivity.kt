package com.example.furfriends

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {

    private var currentPageIndex = 0
    private val activities = listOf(
        MainActivity::class.java,
        RegistrationActivity::class.java,
        ForgetPass::class.java,
        LocationWithPetsActivity::class.java,
        PetDetailsActivity::class.java,
        ProfileEditActivity::class.java,
        AdoptionConfirmationActivity::class.java
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- Temporary Debug Button --- //
        val nextPageButton: Button = findViewById(R.id.btn_next_page)
        nextPageButton.setOnClickListener {
            val intent = Intent(this, activities[currentPageIndex])
            startActivity(intent)
            currentPageIndex = (currentPageIndex + 1) % activities.size // Cycle through the pages
        }
    }
}
