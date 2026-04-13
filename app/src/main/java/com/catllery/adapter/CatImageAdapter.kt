package com.catllery.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.catllery.R
import com.catllery.model.CatImage

class CatImageAdapter(
    private val onFavouriteClick: (CatImage) -> Unit
) : ListAdapter<CatImage, CatImageAdapter.CatImageViewHolder>(CatImageDiffCallback()) {

    private var favouriteIds: Set<String> = emptySet()

    fun updateFavouriteIds(ids: Set<String>) {
        favouriteIds = ids
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CatImageViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cat_image, parent, false)
        return CatImageViewHolder(view)
    }

    override fun onBindViewHolder(holder: CatImageViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class CatImageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val ivCat: ImageView = itemView.findViewById(R.id.iv_cat)
        private val btnFavourite: ImageButton = itemView.findViewById(R.id.btn_favourite)
        private val tvCategory: TextView = itemView.findViewById(R.id.tv_category)

        fun bind(catImage: CatImage) {
            // Load image with Glide
            Glide.with(itemView.context)
                .load(catImage.url)
                .transition(DrawableTransitionOptions.withCrossFade())
                .centerCrop()
                .into(ivCat)

            // Set category text
            val categoryName = catImage.categories?.firstOrNull()?.name
                ?: catImage.breeds?.firstOrNull()?.name
                ?: itemView.context.getString(R.string.no_category)
            tvCategory.text = categoryName

            // Set favourite button state
            val isFavourite = favouriteIds.contains(catImage.id)
            btnFavourite.setImageResource(
                if (isFavourite) android.R.drawable.btn_star_big_on
                else android.R.drawable.btn_star_big_off
            )

            btnFavourite.setOnClickListener {
                onFavouriteClick(catImage)
            }
        }
    }

    class CatImageDiffCallback : DiffUtil.ItemCallback<CatImage>() {
        override fun areItemsTheSame(oldItem: CatImage, newItem: CatImage): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: CatImage, newItem: CatImage): Boolean {
            return oldItem == newItem
        }
    }
}
