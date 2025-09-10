package ru.alexeyivannikov.lab23

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.ViewModelProvider
import ru.alexeyivannikov.lab23.databinding.ActivityMainBinding
import androidx.core.net.toUri
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    private val viewModel by lazy {
        ViewModelProvider(this)[MainViewModel::class.java]
    }

    private val adapter = RepositoryAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setupRv()
        observeViewModel()
    }

    private fun setupRv() {
        adapter.onNameClickListener = {
            val uri =
                it.htmlUrl?.toUri()
            val intent = Intent(Intent.ACTION_VIEW, uri)
            startActivity(intent)
        }

        adapter.onAuthorClickListener = {
            val uri =
                it.owner.htmlUrl?.toUri()
            val intent = Intent(Intent.ACTION_VIEW, uri)
            startActivity(intent)
        }

        binding.rvContacts.adapter = adapter

        binding.etSearchRepos.setOnEditorActionListener { v, actionId, event ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                val searchString = binding.etSearchRepos.text.toString()
                if (searchString.isEmpty()) {
                    adapter.submitList(listOf())
                } else {
                    lifecycleScope.launch {
                        binding.progressBar.visibility = View.VISIBLE
                        delay(1500)
                        if (binding.etSearchRepos.text.toString() == searchString) {
                            viewModel.search(searchString)
                        }
                        binding.progressBar.visibility = View.INVISIBLE
                    }
                }
                true
            } else {
                false
            }

        }
    }

    private fun observeViewModel() {
        viewModel.data.observe(this) {
            adapter.submitList(it)
        }
    }
}