package com.example.spaceflightnews.ui.articles

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.spaceflightnews.databinding.ItemArticleBinding
import com.example.spaceflightnews.domain.model.Article

class ArticlesAdapter(
    private val onItemClick: (Long) -> Unit,
    private val onFavoriteClick: (Article, Boolean) -> Unit
) : ListAdapter<Pair<Article, Boolean>, ArticlesAdapter.ArticleViewHolder>(ArticleDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArticleViewHolder {
        val binding = ItemArticleBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ArticleViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ArticleViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ArticleViewHolder(private val binding: ItemArticleBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(pair: Pair<Article, Boolean>) {
            val (article, isFavorite) = pair
            binding.articleTitle.text = article.title
            binding.articleSummary.text = article.summary
            binding.articleImage.load(article.imageUrl) {
                crossfade(true)
            }

            binding.favoriteButton.setImageResource(
                if (isFavorite) android.R.drawable.btn_star_big_on
                else android.R.drawable.btn_star_big_off
            )

            binding.favoriteButton.setOnClickListener {
                onFavoriteClick(article, !isFavorite)
            }

            binding.root.setOnClickListener {
                onItemClick(article.id)
            }
        }
    }
}

class ArticleDiffCallback : DiffUtil.ItemCallback<Pair<Article, Boolean>>() {
    override fun areItemsTheSame(oldItem: Pair<Article, Boolean>, newItem: Pair<Article, Boolean>): Boolean {
        return oldItem.first.id == newItem.first.id
    }

    override fun areContentsTheSame(oldItem: Pair<Article, Boolean>, newItem: Pair<Article, Boolean>): Boolean {
        return oldItem == newItem
    }
}
