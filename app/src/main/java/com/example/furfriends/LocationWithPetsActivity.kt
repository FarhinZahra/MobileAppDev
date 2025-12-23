package com.example.furfriends

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip

class LocationWithPetsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_location_with_pets)

        // --- Pet List Setup ---
        val petsRecyclerView: RecyclerView = findViewById(R.id.rv_pets_in_location)
        petsRecyclerView.layoutManager = GridLayoutManager(this, 2)

        val pets = listOf(
            Pet("Gary", "Yorkshire Terrier, 3 years", ""),
            Pet("Fido", "Golden Retriever, 2 years", ""),
            Pet("Whiskers", "Siamese, 5 years", ""),
            Pet("Rex", "German Shepherd, 4 years", "")
        )
        val petsAdapter = FavoritesAdapter(pets)
        petsRecyclerView.adapter = petsAdapter

        // --- Click Listeners ---
        val backArrow = findViewById<android.widget.ImageView>(R.id.iv_back_arrow_location)
        backArrow.setOnClickListener {
            finish() // Go back to the previous screen
        }

        val chipDog: Chip = findViewById(R.id.chip_dog)
        val chipCat: Chip = findViewById(R.id.chip_cat)

        chipDog.setOnClickListener {
            // Handle dog filter logic here
        }

        chipCat.setOnClickListener {
            // Handle cat filter logic here
        }
    }
}
