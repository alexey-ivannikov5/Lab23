package ru.alexeyivannikov.lab23

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import ru.alexeyivannikov.lab23.network.ApiFactory
import ru.alexeyivannikov.lab23.network.pojo.RepositoryItem

class MainViewModel : ViewModel() {

    private val apiService = ApiFactory.apiService

    private val _data: MutableLiveData<List<RepositoryItem>> = MutableLiveData()
    val data: LiveData<List<RepositoryItem>>
        get() = _data

    fun search(query: String) {
        viewModelScope.launch {
            _data.value = apiService.searchRepositories(query).items
        }
    }
}