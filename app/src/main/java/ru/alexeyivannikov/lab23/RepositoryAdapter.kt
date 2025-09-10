package ru.alexeyivannikov.lab23

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import ru.alexeyivannikov.lab23.databinding.RepositoryItemBinding
import ru.alexeyivannikov.lab23.network.pojo.RepositoryItem

class RepositoryAdapter() : RecyclerView.Adapter<RepositoryAdapter.RepositoryViewHolder>() {
    private var repositories: List<RepositoryItem> = listOf()

    fun submitList(repositories: List<RepositoryItem>) {
        this.repositories = repositories
        notifyDataSetChanged()
    }

    lateinit var onAuthorClickListener: ((RepositoryItem) -> Unit)
    lateinit var onNameClickListener: ((RepositoryItem) -> Unit)

    class RepositoryViewHolder(val binding: RepositoryItemBinding) : ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RepositoryViewHolder {
        val binding = RepositoryItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return RepositoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RepositoryViewHolder, position: Int) {
        val repository = repositories[position]
        holder.binding.tvRepoName.text = repository.name
        holder.binding.tvRepoName.setOnClickListener {
            onNameClickListener(repository)
        }
        holder.binding.tvRepoAuthor.text = repository.owner.login
        holder.binding.tvRepoAuthor.setOnClickListener {
            onAuthorClickListener(repository)
        }

        holder.binding.tvRepoLang.text = repository.language
        holder.binding.tvDescription.text = repository.description
    }

    override fun getItemCount(): Int {
        return repositories.size
    }

}