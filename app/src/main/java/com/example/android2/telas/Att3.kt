package com.example.android2.telas

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.android2.R

@Composable
fun Att3() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            Att3top()
        },
        bottomBar = {
            Att3bot()
        }
    ) { paddingValues ->
        Att3Field(paddingValues)
    }
}

@Composable
private fun Att3top() {
    Row(Modifier
        .fillMaxWidth()
        .height(40.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Categories")
    }

}

@Composable
private fun Att3bot() {
    Row(
        Modifier
            .fillMaxWidth()
            .height(20.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(Modifier
            .background(Color.White)
            .weight(1f)
            .fillMaxHeight()
        ) { }
        Row(Modifier
            .background(Color.Yellow)
            .weight(1f)
            .fillMaxHeight()
        ) { }
    }
}

@Composable
fun Att3Field(paddingValues: PaddingValues) {
    Column(
        Modifier
            .padding(paddingValues)
            .fillMaxHeight(),
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(Modifier.
            weight(1f)
        ){
            Column(
                Modifier
                    .fillMaxWidth(0.5f)
                    .background(Color.Gray)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Woman")
                Image(
                    painter = painterResource(id = R.drawable.sapate),
                    contentDescription = "Vish",
                    modifier = Modifier.size(100.dp),
                    contentScale = ContentScale.Crop
                )
            }
            Column(
                Modifier
                    .fillMaxWidth(1f)
                    .background(Color.LightGray)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Man")
                Image(
                    painter = painterResource(id = R.drawable.gravata),
                    contentDescription = "Vish",
                    modifier = Modifier.size(100.dp),
                    contentScale = ContentScale.Crop
                )
            }
        }

        Row(Modifier.
        weight(1f)
            ){
            Column(
                Modifier
                    .fillMaxWidth(0.5f)
                    .background(Color.Cyan)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Baby")
                Image(
                    painter = painterResource(id = R.drawable.chupeta),
                    contentDescription = "Vish",
                    modifier = Modifier.size(100.dp),
                    contentScale = ContentScale.Crop
                )
            }
            Column(
                Modifier
                    .fillMaxWidth(1f)
                    .background(Color.Black)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Travel")
                Image(
                    painter = painterResource(id = R.drawable.plane),
                    contentDescription = "Vish",
                    modifier = Modifier.size(100.dp),
                    contentScale = ContentScale.Crop
                )
            }
        }

        Row(Modifier.
            weight(1f)
            ){
            Column(
                Modifier
                    .fillMaxWidth(0.5f)
                    .background(Color.Gray)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Woman")
                Image(
                    painter = painterResource(id = R.drawable.sapate),
                    contentDescription = "Vish",
                    modifier = Modifier.size(100.dp),
                    contentScale = ContentScale.Crop
                )
            }
            Column(
                Modifier
                    .fillMaxWidth(1f)
                    .background(Color.LightGray)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Man")
                Image(
                    painter = painterResource(id = R.drawable.gravata),
                    contentDescription = "Vish",
                    modifier = Modifier.size(100.dp),
                    contentScale = ContentScale.Crop
                )
            }
        }
    }
}
