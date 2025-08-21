package com.fixware.mvvmdemo.viewmodel

import com.fixware.mvvmdemo.model.UserData

data class HomeUiState(
    val userData: UserData? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val hasData: Boolean = false
)