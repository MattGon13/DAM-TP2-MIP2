package com.catllery.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.catllery.R
import com.catllery.adapter.FavouriteImageAdapter
import com.catllery.viewmodel.FavouritesViewModel

class FavouritesFragment : Fragment() {

    private lateinit var viewModel: FavouritesViewModel
    private lateinit var favouriteImageAdapter: FavouriteImageAdapter

    private lateinit var progressBar: ProgressBar
    private lateinit var tvEmpty: TextView
    private lateinit var tvError: TextView
    private lateinit var rvFavourites: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_favourites, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[FavouritesViewModel::class.java]

        // Bind views
        progressBar = view.findViewById(R.id.progress_bar)
        tvEmpty = view.findViewById(R.id.tv_empty)
        tvError = view.findViewById(R.id.tv_error)
        rvFavourites = view.findViewById(R.id.rv_favourites)

        setupRecyclerView()
        observeViewModel()
    }

    override fun onResume() {
        super.onResume()
        // Refresh favourites when returning to this screen
        viewModel.loadFavourites()
    }

    private fun setupRecyclerView() {
        favouriteImageAdapter = FavouriteImageAdapter { favourite ->
            viewModel.removeFavourite(favourite.id)
        }
        rvFavourites.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = favouriteImageAdapter
        }
    }

    private fun observeViewModel() {
        viewModel.favourites.observe(viewLifecycleOwner) { favourites ->
            favouriteImageAdapter.submitList(favourites)
            rvFavourites.visibility = if (favourites.isNotEmpty()) View.VISIBLE else View.GONE
            tvEmpty.visibility = if (favourites.isEmpty()) View.VISIBLE else View.GONE
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            if (isLoading) {
                tvError.visibility = View.GONE
                tvEmpty.visibility = View.GONE
            }
        }

        viewModel.error.observe(viewLifecycleOwner) { error ->
            if (error != null) {
                tvError.text = error
                tvError.visibility = View.VISIBLE
            } else {
                tvError.visibility = View.GONE
            }
        }
    }
}
