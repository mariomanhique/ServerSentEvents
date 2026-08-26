package com.mariomanhique.serversentevents

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel: ViewModel() {
    private val ktorNetwork = KtorNetwork()
    private val _uiState = MutableStateFlow<List<Note?>>(emptyList())
    val uiState = _uiState.asStateFlow()

    init {
        getStream()
    }

    private fun getStream(){
        val list = mutableListOf<Note>()
        viewModelScope.launch {

            ktorNetwork.getStream()
                .distinctUntilChanged()
                .collect { note ->
                    println("Note: $note")
                _uiState.update { currentList ->
                    currentList + note
                }
                    println("List of notes: ${_uiState.value}")
            }
        }
    }
}