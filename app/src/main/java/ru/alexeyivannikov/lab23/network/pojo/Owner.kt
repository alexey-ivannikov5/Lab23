package ru.alexeyivannikov.lab23.network.pojo

import com.google.gson.annotations.SerializedName


data class Owner (

  @SerializedName("login"               ) var login             : String?  = null,
  @SerializedName("html_url"            ) var htmlUrl           : String?  = null

)