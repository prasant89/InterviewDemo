package com.prasant.interviewdemo

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class MyUserViewModel(): ViewModel() {
    var _userState = MutableStateFlow<Int>(75)
    var userState = _userState.asStateFlow()

    // Function to update state
    fun updateUserState(newValue: Int) {
        _userState.value = newValue
        _userState.value = 80
        _userState.value = 85
        _userState.value = 90
    }
}