package com.example.spaceflightnews.ui.articles

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.spaceflightnews.R
import com.example.spaceflightnews.databinding.FragmentArticlesBinding
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import org.koin.androidx.viewmodel.ext.android.viewModel

class ArticlesFragment : Fragment() {

    private var _binding: FragmentArticlesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ArticlesViewModel by viewModel()
    private val articlesAdapter by lazy {
        ArticlesAdapter(
            onItemClick = {
                val action = ArticlesFragmentDirections.actionArticlesFragmentToArticleDetailFragment(it)
                findNavController().navigate(action)
            },
            onFavoriteClick = {
                article, isFavorite -> viewModel.onFavoriteClick(article, isFavorite)
            }
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentArticlesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()

        viewModel.uiState.onEach { state ->
            when (state) {
                is ArticlesUiState.Loading -> {
                    binding.progressBar.isVisible = true
                    binding.articlesRecyclerView.isVisible = false
                }
                is ArticlesUiState.Success -> {
                    binding.progressBar.isVisible = false
                    binding.articlesRecyclerView.isVisible = true
                    articlesAdapter.submitList(state.articles)
                }
                is ArticlesUiState.Error -> {
                    binding.progressBar.isVisible = false
                    val errorMessage = getString(R.string.error_message, state.message)
                    Toast.makeText(requireContext(), errorMessage, Toast.LENGTH_LONG).show()
                }
            }
        }.launchIn(viewLifecycleOwner.lifecycleScope)
    }

    private fun setupRecyclerView() {
        binding.articlesRecyclerView.apply {
            adapter = articlesAdapter
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
