package com.tc.users.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tc.users.domain.Post
import kotlinx.coroutines.delay
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems


@Composable
fun UsersListScreen(userViewModel: UserViewModel, navController: NavController) {

    val postListUiState by userViewModel.postListUiState.collectAsState()

    // TODO: why cant we delegate by here vs above?
    // You don't need to handle states in a when expression for postsFlow.
    // The collectAsLazyPagingItems() already provides built-in state handling through LoadState.
    val postsFlow = userViewModel.postsFlow.collectAsLazyPagingItems()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        /*
        ValidButtonCounter()
        Spacer(modifier = Modifier.height(15.dp))
         */

        // Load Users?
//    Button(onClick = {
//        userViewModel.loadUsers()
//    }) {
//        Text("Load Users")
//    }
//    Spacer(modifier = Modifier.height(15.dp))

        /*
        when (val state = postListUiState){
            is PostListUiState.Loading -> LoadingState({ userViewModel.loadPosts() })
            is PostListUiState.Success -> SuccessListOfPosts(state.posts)
            is PostListUiState.Error -> ErrorState(state.message, { userViewModel.loadPosts() })
        }
         */

        PostsFlow(postsFlow)

    }


}

@Composable
private fun ValidButtonCounter(){
    var validButtonClicks by remember { mutableStateOf(0) }
    var disableButtonClick by remember { mutableStateOf(0) }
    var totalButtonClicks by remember { mutableStateOf(0) }

    LaunchedEffect(disableButtonClick) {
        while (disableButtonClick > 0) {
            delay(2000L)
            disableButtonClick = 0
        }
    }

    // example of using derivedStateOf to not re-concat this string every time totalButtonClicks changes the state
    val validClicksText by remember {
        derivedStateOf { "Valid button clicks: $validButtonClicks" }
    }


    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(15.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(validClicksText)
        Text("Total button clicks: $totalButtonClicks")
        Button(
            onClick = {
                if (disableButtonClick <= 0) {
                    validButtonClicks++
                    disableButtonClick = 2
                }
                totalButtonClicks++
            },
            enabled = true
        ) {
            Text("Rate Limit Tracker")
        }
    }
}

@Composable
private fun LoadingState(onClickRetryLoadPost: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CircularProgressIndicator()
        Spacer(modifier = Modifier.height(8.dp))
        Text("Loading...")
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = { onClickRetryLoadPost() }
        ) {
            Text("Reload Posts")
        }
    }
}

@Composable
private fun ErrorState(message: String?, onClickRetryLoadPost: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally    ) {
        Text("Error: $message")
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = {
            onClickRetryLoadPost()
        }) {
            Text("Retry")
        }
    }
}

@Composable
private fun SuccessListOfPosts(posts: List<Post>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(items = posts, key = { it.id }) { post ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Text(post.title)
                Spacer(modifier = Modifier.height(4.dp))
                Text(post.body)
            }
        }
    }
}

/*
The LoadState properties (refresh, append, prepend) handle loading, error, and pagination states automatically.
You only need to add UI elements if you want custom loading/error indicators.
 */
@Composable
private fun PostsFlow(postsFlow: LazyPagingItems<Post>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(postsFlow.itemCount) { index ->
            postsFlow[index]?.let { post ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Text(post.title)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(post.body)
                }
            }
        }
    }
}