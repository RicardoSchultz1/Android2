package com.example.android2.telas

import android.widget.RatingBar
import androidx.compose.foundation.R
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.Button
import androidx.compose.material.Icon
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun Att5() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            Att5top()
        },
        bottomBar = {
            Att5bot()
        }
    ) { paddingValues ->
        Att5Field(paddingValues,)
    }
}

@Composable
fun Att5top() {
    Row(Modifier
        .background(Color.Black)
        .fillMaxWidth()
        .height(50.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Minhas Viagens", color = Color.White)
    }
}

@Composable
fun Att5Field(paddingValues: PaddingValues){
    Column(Modifier
        .padding(paddingValues)
        .fillMaxHeight(),
    ) {

        Row(Modifier
            .padding(20.dp)
        ) {
            Text("Time")
            Text("07:01 AM")
        }
        Row(Modifier
            .padding(20.dp)
        ) {
            Text("First Name")
            TextField(
                value = "",
                onValueChange = {},
                Modifier
                    .fillMaxWidth(0.9f)
            )

        }
        Row(Modifier
            .padding(20.dp)
        ) {
            Text("Last Name")
            TextField(
                value = "",
                onValueChange = {},
                Modifier
                    .fillMaxWidth(0.9f)
            )

        }
        Row(Modifier
            .fillMaxWidth()
            .padding(20.dp),
            horizontalArrangement = Arrangement.Center

        ) {
            repeat(5) { index ->
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    Modifier.size(50.dp)

                )
            }
        }
        Row(Modifier
            .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
        ) {
            Button(onClick = {}){
                Text("SUBMIT")
                Modifier
                    .fillMaxWidth()
            }
        }


    }
}

@Composable
fun Att5bot() {

}
