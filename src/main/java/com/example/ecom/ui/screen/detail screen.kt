package com.example.ecom.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage

@Composable
fun DetailScreen(image: String, title: String, price: String, desc: String) {

    Column(modifier = Modifier.padding(16.dp)) {

        AsyncImage(
            model = image,
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().height(250.dp)
        )

        Text(title, fontSize = 22.sp)
        Text(desc)
        Text("$$price", fontSize = 20.sp)

        Button(onClick = { }) {
            Text("Add to cart")
        }
    }
}