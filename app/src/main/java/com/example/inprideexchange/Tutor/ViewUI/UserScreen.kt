package com.example.inprideexchange.Tutor.ViewUI

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.inprideexchange.Tutor.viewmodel.HomeViewModel


import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items


@Composable
fun UserScreen(viewModel: HomeViewModel) {

    val userList = viewModel.userList.observeAsState(listOf())
    val isLoading = viewModel.isLoading.observeAsState(false)

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {

        Button(
            onClick = { viewModel.getUsers() },
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Get Users")
        }

        if (isLoading.value) {
            CircularProgressIndicator(modifier = Modifier.padding(16.dp))
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(16.dp)
            ) {
                items(userList.value) { user ->
                    Text(text = "Name: ${user.name}", color = Color.Red.copy(alpha = 0.7f))
                    Text(text = "Age: ${user.age}")
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}




/*
@Composable
fun UserScreen(viewModel: HomeViewModel) {

    val userList = viewModel.userList.observeAsState(listOf())
    val isLoading = viewModel.isLoading.observeAsState(false)

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Button(
            onClick = { viewModel.getUsers() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(text = "Get Users")
        }

        if (isLoading.value) {
            CircularProgressIndicator(modifier = Modifier.padding(16.dp))
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(16.dp)
        ) {
            items(userList.value) { user ->
                Text(text = "Name: ${user.name}", color = Color.Red.copy(alpha = 0.7f))
                Text(text = "Age: ${user.age}")
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

}
*/



/*
@Composable
fun UserScreen(viewModel: HomeViewModel) {

    val userData = viewModel.userData.observeAsState()
    val isLoading = viewModel.isLoading.observeAsState()

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        ////  we get a button to action ..
        Button(onClick = {
            viewModel.getUserData()
        }) {
            Text(text = "Get User Data")
        }
        if (isLoading.value == true) {
            CircularProgressIndicator()
        } else {
            ///  we display result on a text
            userData.value?.let { user ->
                Text(
                    modifier = Modifier.padding(20.dp),
                    text = "Name: ${user.name}", color = Color.Red.copy(alpha = 0.5f)
                )

                Spacer(modifier = Modifier.height(20.dp))
                Text(text = "Age: ${user.age}")
            }
        }

    }
}
*/
