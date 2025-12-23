package com.example.furfriends

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.furfriends.Location // Import the Location data class

class LocationAdapter(private val locations: List<Location>) : RecyclerView.Adapter<LocationAdapter.LocationViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LocationViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_location, parent, false)
        return LocationViewHolder(view)
    }

    override fun onBindViewHolder(holder: LocationViewHolder, position: Int) {
        val location = locations[position]
        holder.bind(location)
    }

    override fun getItemCount() = locations.size

    class LocationViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameTextView: TextView = itemView.findViewById(R.id.tv_location_name)
        private val distanceTextView: TextView = itemView.findViewById(R.id.tv_location_distance)
        private val imageView: ImageView = itemView.findViewById(R.id.iv_location_image)

        fun bind(location: Location) {
            nameTextView.text = location.name
            distanceTextView.text = location.distance
            // Here you would load the image using a library like Glide or Picasso
            // For now, we'll just set a placeholder
            imageView.setImageResource(R.drawable.logo) // Using your app's logo as a placeholder
        }
    }
}
