package com.example.android2.telas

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
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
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
        Att5Field(paddingValues)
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
        verticalArrangement = Arrangement.SpaceBetween
    ) {

    }
}

@Composable
fun Att5bot() {

}
