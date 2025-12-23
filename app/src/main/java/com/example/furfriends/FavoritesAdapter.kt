package com.example.furfriends

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class FavoritesAdapter(private val pets: List<Pet>) : RecyclerView.Adapter<FavoritesAdapter.PetViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PetViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_favorite_pet, parent, false)
        return PetViewHolder(view)
    }

    override fun onBindViewHolder(holder: PetViewHolder, position: Int) {
        val pet = pets[position]
        holder.bind(pet)
    }

    override fun getItemCount() = pets.size

    class PetViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameTextView: TextView = itemView.findViewById(R.id.tv_pet_name)
        private val detailsTextView: TextView = itemView.findViewById(R.id.tv_pet_details)
        private val imageView: ImageView = itemView.findViewById(R.id.iv_pet_image)
        private val adoptButton: Button = itemView.findViewById(R.id.btn_adopt)

        fun bind(pet: Pet) {
            nameTextView.text = pet.name
            detailsTextView.text = pet.details
            // The image is currently set in the XML, we can load it dynamically here later
        }
    }
}
