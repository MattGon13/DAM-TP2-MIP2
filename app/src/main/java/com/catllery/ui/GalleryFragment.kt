package com.catllery.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.ImageButton
import android.widget.ProgressBar
import android.widget.TextView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.catllery.R
import com.catllery.adapter.CatImageAdapter
import com.catllery.model.Breed
import com.catllery.viewmodel.GalleryViewModel

class GalleryFragment : Fragment() {

    private lateinit var viewModel: GalleryViewModel
    private lateinit var catImageAdapter: CatImageAdapter

    private lateinit var searchAutoComplete: AutoCompleteTextView
    private lateinit var btnRefresh: ImageButton
    private lateinit var progressBar: ProgressBar
    private lateinit var tvError: TextView
    private lateinit var rvCatImages: RecyclerView

    private var breedsList: List<Breed> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_gallery, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[GalleryViewModel::class.java]

        // Bind views
        searchAutoComplete = view.findViewById(R.id.search_autocomplete)
        btnRefresh = view.findViewById(R.id.btn_refresh)
        progressBar = view.findViewById(R.id.progress_bar)
        tvError = view.findViewById(R.id.tv_error)
        rvCatImages = view.findViewById(R.id.rv_cat_images)

        setupRecyclerView()
        setupSearch()
        setupRefresh()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        catImageAdapter = CatImageAdapter { catImage ->
            viewModel.toggleFavourite(catImage.id)
        }
        rvCatImages.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = catImageAdapter
        }
    }

    private fun setupSearch() {
        searchAutoComplete.setOnItemClickListener { _, _, position, _ ->
            val selectedBreed = breedsList[position]
            viewModel.loadImages(breedId = selectedBreed.id)
        }
    }

    private fun setupRefresh() {
        btnRefresh.setOnClickListener {
            searchAutoComplete.text.clear()
            viewModel.loadImages()
        }
    }

    private fun observeViewModel() {
        viewModel.images.observe(viewLifecycleOwner) { images ->
            catImageAdapter.submitList(images)
            rvCatImages.visibility = if (images.isNotEmpty()) View.VISIBLE else View.GONE
        }

        viewModel.breeds.observe(viewLifecycleOwner) { breeds ->
            breedsList = breeds
            val breedNames = breeds.map { it.name }
            val adapter = ArrayAdapter(
                requireContext(),
                android.R.layout.simple_dropdown_item_1line,
                breedNames
            )
            searchAutoComplete.setAdapter(adapter)
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            if (isLoading) {
                tvError.visibility = View.GONE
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

        viewModel.favouriteIds.observe(viewLifecycleOwner) { ids ->
            catImageAdapter.updateFavouriteIds(ids)
        }
    }
}
