package com.example.spaceflightnews.ui.detail

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.navArgs
import coil.load
import com.example.spaceflightnews.R
import com.example.spaceflightnews.databinding.FragmentArticleDetailBinding
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.core.parameter.parametersOf
import java.text.SimpleDateFormat
import java.util.*

class ArticleDetailFragment : Fragment() {

    private var _binding: FragmentArticleDetailBinding? = null
    private val binding get() = _binding!!

    private val args: ArticleDetailFragmentArgs by navArgs()
    private val viewModel: ArticleDetailViewModel by viewModel { parametersOf(args.articleId) }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentArticleDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.uiState.onEach { state ->
            when (state) {
                is ArticleDetailUiState.Loading -> {
                    // Could show a progress bar here if needed
                }
                is ArticleDetailUiState.Success -> {
                    val article = state.article
                    binding.detailImage.load(article.imageUrl)
                    binding.detailTitle.text = article.title
                    binding.detailAuthor.text = article.newsSite
                    binding.detailDate.text = formatDate(article.publishedAt)
                    binding.detailSummary.text = article.summary

                    binding.detailFavoriteButton.setImageResource(
                        if (state.isFavorite) android.R.drawable.btn_star_big_on
                        else android.R.drawable.btn_star_big_off
                    )

                    binding.detailFavoriteButton.setOnClickListener {
                        viewModel.onFavoriteClick()
                    }

                    binding.openInBrowserButton.setOnClickListener {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(article.url))
                        startActivity(intent)
                    }
                }
                is ArticleDetailUiState.Error -> {
                    val errorMessage = getString(R.string.error_message, state.message)
                    Toast.makeText(requireContext(), errorMessage, Toast.LENGTH_LONG).show()
                }
            }
        }.launchIn(viewLifecycleOwner.lifecycleScope)
    }

    private fun formatDate(dateString: String): String {
        if (dateString.isEmpty()) return ""
        return try {
            val inputFormat = SimpleDateFormat(getString(R.string.date_format_input), Locale.US)
            val outputFormat = SimpleDateFormat(getString(R.string.date_format_output), Locale.US)
            val date = inputFormat.parse(dateString)
            date?.let { outputFormat.format(it) } ?: dateString
        } catch (e: Exception) {
            dateString // Return original string if parsing fails
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
