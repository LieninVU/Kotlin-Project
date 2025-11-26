package com.example.spaceflightnews.ui.favorites

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.spaceflightnews.databinding.ItemArticleBinding
import com.example.spaceflightnews.domain.model.Article

class FavoritesAdapter(
    private val onItemClick: (Long) -> Unit,
    private val onFavoriteClick: (Article) -> Unit
) : ListAdapter<Article, FavoritesAdapter.FavoriteViewHolder>(FavoriteDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavoriteViewHolder {
        val binding = ItemArticleBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FavoriteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FavoriteViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class FavoriteViewHolder(private val binding: ItemArticleBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(article: Article) {
            binding.articleTitle.text = article.title
            binding.articleSummary.text = article.summary
            binding.articleImage.load(article.imageUrl) {
                crossfade(true)
            }
            
            binding.favoriteButton.setImageResource(android.R.drawable.btn_star_big_on)

            binding.favoriteButton.setOnClickListener {
                onFavoriteClick(article)
            }

            binding.root.setOnClickListener {
                onItemClick(article.id)
            }
        }
    }
}

class FavoriteDiffCallback : DiffUtil.ItemCallback<Article>() {
    override fun areItemsTheSame(oldItem: Article, newItem: Article): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Article, newItem: Article): Boolean {
        return oldItem == newItem
    }
}
