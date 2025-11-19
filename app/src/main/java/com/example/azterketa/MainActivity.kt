package com.example.azterketa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AzterketaPantaila() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Cyan),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(25.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 40.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(width = 200.dp, height = 120.dp)
                    .background(Color.Gray)
            ) {
                Text(
                    "Hello Android!",
                    modifier = Modifier.background(Color.Red),

                )
            }

            Box(
                modifier = Modifier
                    .size(width = 200.dp, height = 120.dp)
                    .background(Color.Gray)
            ) {
                Text(
                    "Hello Android!\nHello Android!\nHello Android!",
                    modifier = Modifier.background(Color.Red),

                    )
            }
        }

        Box(
            modifier = Modifier
                .background(Color.White)
                .padding(vertical = 40.dp, horizontal = 47.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Hello Android!")
        }


        Row(
            modifier = Modifier
                .background(Color.Green)
                .padding(horizontal = 18.dp),
        ) {
            Column(
                modifier = Modifier
                    .background(Color.Blue),

                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                NumButton(1)
                NumButton(2)
                NumButton(3)
            }

            Spacer(modifier = Modifier.width(18.dp))

            Column(
                modifier = Modifier
                    .background(Color.Magenta)
                    .padding(horizontal = 40.dp),

                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                NumButton(4)
                NumButton(5)
                NumButton(6)
            }

            Spacer(modifier = Modifier.width(18.dp))

            Column(
                modifier = Modifier
                    .background(Color.Black),

                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                NumButton(7)
                NumButton(8)
                NumButton(9)
            }
        }


        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 40.dp)
                .height(470.dp)
                .background(Color.Yellow),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Resultado", fontSize = 16.sp)
                Text("666", fontSize = 16.sp)
            }
        }
    }
}

@Composable
fun NumButton(num: Int) {
    Button(
        onClick = {},
        modifier = Modifier
            .size(60.dp),
        shape = CircleShape
    ) {
        Text(num.toString())
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewPantaila() {
    AzterketaPantaila()
}
