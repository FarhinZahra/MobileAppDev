package com.example.furfriends

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class FavoritesFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_favorites, container, false)

        val favoritesRecyclerView: RecyclerView = view.findViewById(R.id.rv_favorite_pets)
        favoritesRecyclerView.layoutManager = GridLayoutManager(context, 2) // 2 columns

        val pets = listOf(
            Pet("Gary", "Yorkshire Terrier, 3 years", ""),
            Pet("Fido", "Golden Retriever, 2 years", ""),
            Pet("Whiskers", "Siamese, 5 years", ""),
            Pet("Rex", "German Shepherd, 4 years", "")
            // Add more pets here
        )

        val adapter = FavoritesAdapter(pets)
        favoritesRecyclerView.adapter = adapter

        return view
    }
}
