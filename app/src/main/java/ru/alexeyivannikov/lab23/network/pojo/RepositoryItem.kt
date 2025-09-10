package ru.alexeyivannikov.lab23.network.pojo

import com.google.gson.annotations.SerializedName


data class RepositoryItem(
    @SerializedName("name") var name: String? = null,
    @SerializedName("owner") var owner: Owner,
    @SerializedName("html_url") var htmlUrl: String? = null,
    @SerializedName("description") var description: String? = null,
    @SerializedName("language") var language: String? = null
)