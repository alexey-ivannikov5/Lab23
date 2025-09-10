package ru.alexeyivannikov.lab23.network.pojo

import com.google.gson.annotations.SerializedName

data class SearchResponseDto(
    @SerializedName("items") var items: ArrayList<RepositoryItem> = arrayListOf()
)