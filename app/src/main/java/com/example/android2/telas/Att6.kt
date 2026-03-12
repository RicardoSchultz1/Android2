package com.example.android2.telas

import android.widget.Button
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Button
import androidx.compose.material.Icon
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.android2.R

@Composable
fun Att6() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            Att6top()
        },
        bottomBar = {
            Att6bot()
        }
    ) { paddingValues ->
        Att6Field(paddingValues)
    }
}

@Composable
fun Att6top() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.whats),
            contentDescription = "",
            modifier = Modifier
                .size(200.dp)
                .padding(16.dp)
        )
        Text(
            text = "Chatt",
            fontSize = 30.sp
        )
        Text(
            text = "Simple Mobile Chat and Notes"
        )
    }
}

@Composable
fun Att6Field(paddingValues: PaddingValues) {

    Column(Modifier
        .padding(paddingValues)
        .fillMaxHeight()
        .fillMaxWidth(0.9f),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceAround
    ) {
        Row(
            Modifier
                .fillMaxWidth(0.9f),
                horizontalArrangement = Arrangement.SpaceAround) {
            Button(onClick = {},
                Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(5.dp)
            ){
                Text("Sign in with")

            }
            Button(onClick = {},
                    Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(5.dp)
            ){
                Text("Sign in with")

            }
        }
        Text("or")
        TextField(
            value = "Email",
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(0.9f),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = null
                )
            }
        )
        TextField(
            value = "Password",
            onValueChange = {},
            modifier = Modifier .fillMaxWidth(0.9f),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = null
                )
            }
        )
        Row(Modifier
            .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Button(onClick = {},
                Modifier
                .fillMaxWidth(0.9f)
            ){
                Text("Register")

            }
        }


    }
}

@Composable
fun Att6bot() {
    Column(
        modifier = Modifier.fillMaxWidth()
        .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Text(
            text = "Log in",
            fontSize = 30.sp,
            color = Color.Green
        )
        Text("I've forgotten my password")
    }

}
