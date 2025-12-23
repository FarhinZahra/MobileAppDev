package com.example.furfriends

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.google.android.material.floatingactionbutton.FloatingActionButton

class PetDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pet_details)

        // --- Toolbar Setup ---
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false) // Hide the default title

        toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed() // Handle back button press
        }

        // --- FAB Click Listener ---
        val fab: FloatingActionButton = findViewById(R.id.fab_adopt)
        fab.setOnClickListener {
            // Handle adoption logic here
        }
    }
}
