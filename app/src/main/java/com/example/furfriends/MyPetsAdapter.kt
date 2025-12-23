package com.example.furfriends

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MyPetsAdapter(private val pets: List<Pet>) : RecyclerView.Adapter<MyPetsAdapter.MyPetViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyPetViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_my_pet, parent, false)
        return MyPetViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyPetViewHolder, position: Int) {
        val pet = pets[position]
        holder.bind(pet)
    }

    override fun getItemCount() = pets.size

    class MyPetViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameTextView: TextView = itemView.findViewById(R.id.tv_my_pet_name)
        private val imageView: ImageView = itemView.findViewById(R.id.iv_my_pet_image)

        fun bind(pet: Pet) {
            nameTextView.text = pet.name
            // We can load a real image here later using a library like Glide or Picasso
            imageView.setImageResource(R.drawable.logo) // Using logo as a placeholder
        }
    }
}
