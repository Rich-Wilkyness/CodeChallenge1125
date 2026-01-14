package com.tc.codechallenge1125

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import java.util.Locale.getDefault

@Composable
fun DashboardScreen(navController: NavController) {
    LazyColumn(
        modifier = Modifier
            .padding(15.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(destinations) { dest ->
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.Blue),
                modifier = Modifier
                    .padding(15.dp)
                    .fillMaxWidth(),
                onClick = {
                    navController.navigate(dest.module)
            }) {
                Row(
                    modifier = Modifier
                        .padding(15.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = dest.module.uppercase(getDefault()),
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Image(
                        alignment = Alignment.Center,
                        painter = painterResource(dest.moduleIcon),
                        contentDescription = null
                    )
                }
            }
        }
    }
}

data class Destination(
    val module: String,
    val moduleIcon: Int
)

val destinations = listOf(
    Destination(module = "fitness", moduleIcon = R.drawable.icon_fitness),
    Destination(module = "task", moduleIcon = R.drawable.icon_task),
    Destination(module = "user", moduleIcon = R.drawable.icon_user)
)

@Preview(showBackground = true)
@Composable
private fun DashboardPreview() {
    val navController = rememberNavController()
    DashboardScreen(navController = navController)
}