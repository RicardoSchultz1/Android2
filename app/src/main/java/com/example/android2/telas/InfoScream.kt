package com.example.android2.telas

import android.widget.Space
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.android2.R

@Composable
fun InfoScream() {

    Image(
        painter = painterResource(id =
        R.drawable.florest),
        contentDescription = "Vish",
        modifier = Modifier.size(200.dp),
        contentScale = ContentScale.Crop)
    Text(
        text = "Ricardo Schultz",
        fontSize = 26.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center
    )
    Row() {

        Image(imageVector = Icons.Default.Email, contentDescription = "")
        Spacer(modifier = Modifier.size(4.dp))
        Text(
            text = "schultz.dauer@gmail.com"
        )
    }

}