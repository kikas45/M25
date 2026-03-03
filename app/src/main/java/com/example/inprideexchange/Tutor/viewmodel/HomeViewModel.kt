package com.example.inprideexchange.Tutor.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inprideexchange.Tutor.modal.UserData
import com.example.inprideexchange.Tutor.modal.UserRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class HomeViewModel: ViewModel() {
    val userRepository: UserRepository = UserRepository()

    private val _userData = MutableLiveData<UserData>()
    val userData: LiveData<UserData> = _userData

    private val _isLoading = MutableLiveData<Boolean>(false)
    val  isLoading: LiveData<Boolean> = _isLoading

    fun getUserData(){
        _isLoading.value = true
        viewModelScope.launch() {
            val userResult = userRepository.fetchUserData()
            _userData.postValue(userResult)
            _isLoading.value = false
        }
    }

    ///  if we want to use Recycler View

/*
    private val _userList = MutableLiveData<List<UserData>>(emptyList())
    val userList: LiveData<List<UserData>> = _userList

    fun getUsers() {
        _isLoading.value = true
        viewModelScope.launch {
            // Simulate fetching multiple users
            val users = listOf(
                UserData("Powell", 29),
                UserData("Alice", 25),
                UserData("Bob", 32)
            )
            delay(1000)
            _userList.postValue(users)
            _isLoading.value = false
        }
    }

*/


    //   private  val _userList = MutableLiveData<List<UserData>>() // use must  handle null exception if you do this

    private val _userList = MutableLiveData<List<UserData>>(emptyList())
    val userList: LiveData<List<UserData>> = _userList

    fun getUsers() {
        _isLoading.value = true
        viewModelScope.launch {
            val users = userRepository.fetchUserList()
            _userList.postValue(users)
            _isLoading.value = false
        }
    }



}