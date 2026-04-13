package com.catllery.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.catllery.R
import com.catllery.model.Favourite

class FavouriteImageAdapter(
    private val onRemoveClick: (Favourite) -> Unit
) : ListAdapter<Favourite, FavouriteImageAdapter.FavouriteViewHolder>(FavouriteDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavouriteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_favourite_image, parent, false)
        return FavouriteViewHolder(view)
    }

    override fun onBindViewHolder(holder: FavouriteViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class FavouriteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val ivCat: ImageView = itemView.findViewById(R.id.iv_cat)
        private val btnRemove: ImageButton = itemView.findViewById(R.id.btn_remove)

        fun bind(favourite: Favourite) {
            // Load image with Glide
            val imageUrl = favourite.image?.url
            if (imageUrl != null) {
                Glide.with(itemView.context)
                    .load(imageUrl)
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .centerCrop()
                    .into(ivCat)
            }

            btnRemove.setOnClickListener {
                onRemoveClick(favourite)
            }
        }
    }

    class FavouriteDiffCallback : DiffUtil.ItemCallback<Favourite>() {
        override fun areItemsTheSame(oldItem: Favourite, newItem: Favourite): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Favourite, newItem: Favourite): Boolean {
            return oldItem == newItem
        }
    }
}
