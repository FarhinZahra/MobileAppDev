package com.example.furfriends

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.furfriends.Location // Import the Location data class

class LocationFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_location, container, false)

        val locationsRecyclerView: RecyclerView = view.findViewById(R.id.rv_locations)
        locationsRecyclerView.layoutManager = LinearLayoutManager(context)

        val locations = listOf(
            Location("Yıldırım Belediyesi Hayvan Barınağı", "10km", ""),
            Location("Dr. Stone", "10km", ""),
            Location("Dr. Stone", "10km", "")
            // Add more locations here
        )

        val adapter = LocationAdapter(locations)
        locationsRecyclerView.adapter = adapter

        return view
    }
}
