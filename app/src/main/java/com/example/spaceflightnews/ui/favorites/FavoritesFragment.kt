package com.example.spaceflightnews.ui.favorites

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.spaceflightnews.databinding.FragmentFavoritesBinding
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import org.koin.androidx.viewmodel.ext.android.viewModel

class FavoritesFragment : Fragment() {

    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: FavoritesViewModel by viewModel()
    private val favoritesAdapter by lazy {
        FavoritesAdapter(
            onItemClick = {
                val action = FavoritesFragmentDirections.actionFavoritesFragmentToArticleDetailFragment(it)
                findNavController().navigate(action)
            },
            onFavoriteClick = {
                article -> viewModel.onFavoriteClick(article)
            }
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()

        viewModel.favoriteArticles.onEach { articles ->
            binding.emptyText.isVisible = articles.isEmpty()
            binding.favoritesRecyclerView.isVisible = articles.isNotEmpty()
            favoritesAdapter.submitList(articles)
        }.launchIn(viewLifecycleOwner.lifecycleScope)
    }

    private fun setupRecyclerView() {
        binding.favoritesRecyclerView.apply {
            adapter = favoritesAdapter
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}