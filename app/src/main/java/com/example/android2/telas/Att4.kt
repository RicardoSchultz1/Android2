package com.example.android2.telas

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.android2.R

@Composable
fun Att4() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            Att4top()
        },
        bottomBar = {
            Att4bot()
        }
    ) { paddingValues ->
        Att4Field(paddingValues)
    }
}

@Composable
private fun Att4top() {
    Row(Modifier
        .fillMaxWidth()
        .height(40.dp)
        .background(Color.DarkGray),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center

    ) {
        Text("BoaViagem", color = Color.White)
        Color.White

    }

}

@Composable
private fun Att4bot() {
    Row(
        Modifier
            .fillMaxWidth()
            .height(20.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(Modifier
            .background(Color.Blue)
            .weight(1f)
            .fillMaxHeight()
        ) { }
        Row(Modifier
            .background(Color.Blue)
            .weight(1f)
            .fillMaxHeight()
        ) { }
    }
}

@Composable
fun Att4Field(paddingValues: PaddingValues) {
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
                    .background(Color.Blue)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Novo Gasto", color = Color.White)
                AsyncImage(
                    model = R.drawable.dinehiro,
                    contentDescription = "Vish",
                    modifier = Modifier.size(100.dp),
                    contentScale = ContentScale.Crop
                )
            }
            Column(
                Modifier
                    .fillMaxWidth(1f)
                    .background(Color.Blue)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Nova Viagem", color = Color.White)
                AsyncImage(
                    model = R.drawable.mala,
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
                    .background(Color.Blue)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Minhas Viagens", color = Color.White)
                AsyncImage(
                    model = R.drawable.bandeira,
                    contentDescription = "Vish",
                    modifier = Modifier.size(100.dp),
                    contentScale = ContentScale.Crop
                )
            }
            Column(
                Modifier
                    .fillMaxWidth(1f)
                    .background(Color.Blue)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Configurações", color = Color.White)
                AsyncImage(
                    model = R.drawable.globo,
                    contentDescription = "Vish",
                    modifier = Modifier.size(100.dp),
                    contentScale = ContentScale.Crop
                )

            }
        }
    }
}