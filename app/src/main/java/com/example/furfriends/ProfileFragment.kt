package com.example.furfriends

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)

        val myPetsRecyclerView: RecyclerView = view.findViewById(R.id.rv_my_pets)
        myPetsRecyclerView.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)

        // Sample data for the user's pets
        val myPets = listOf(
            Pet("Kartopu", "Terrier, 10kg", ""),
            Pet("Pamuk", "Siamese, 5kg", "")
            // Add more user pets here
        )

        val adapter = MyPetsAdapter(myPets)
        myPetsRecyclerView.adapter = adapter

        return view
    }
}
