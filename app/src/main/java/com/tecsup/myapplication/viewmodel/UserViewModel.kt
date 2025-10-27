package com.tecsup.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tecsup.myapplication.data.model.User
import com.tecsup.myapplication.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class UserUiState {
    object Loading : UserUiState()
    data class Success(val users: List<User>) : UserUiState()
    data class Error(val message: String) : UserUiState()
}
class UserViewModel : ViewModel() {
    private val repository = UserRepository()
    private val _uiState: MutableStateFlow<UserUiState> = MutableStateFlow(UserUiState.Loading)
    val uiState: StateFlow<UserUiState> = _uiState.asStateFlow()
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    private var allUsers: List<User> = emptyList()
    private val _filteredUsers: MutableStateFlow<List<User>> = MutableStateFlow(emptyList())
    val filteredUsers: StateFlow<List<User>> = _filteredUsers.asStateFlow()
    init {
        loadUsers()
    }
    fun loadUsers() {
        viewModelScope.launch {
            _uiState.value = UserUiState.Loading
            
            try {
                allUsers = repository.getUsers()
                _uiState.value = UserUiState.Success(allUsers)
                _filteredUsers.value = allUsers

                if (_searchQuery.value.isNotEmpty()) {
                    filterUsers(_searchQuery.value)
                }
            } catch (e: Exception) {
                _uiState.value = UserUiState.Error(e.message ?: "Error desconocido al cargar usuarios")
            }
        }
    }
    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        filterUsers(query)
    }

    private fun filterUsers(query: String) {
        if (query.isEmpty()) {
            _filteredUsers.value = allUsers
        } else {
            _filteredUsers.value = allUsers.filter { user ->
                user.name.contains(query, ignoreCase = true) ||
                user.email.contains(query, ignoreCase = true) ||
                user.phone.contains(query, ignoreCase = true)
            }
        }
    }
}
