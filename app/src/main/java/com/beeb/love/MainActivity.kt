package com.beeb.love

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyLoveApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyLoveApp() {
    var name by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("Touch the heart to send love ") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFFFF0F5) // light pink
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(32.dp)
        ) {
            Text(
                text = "My First Kotlin App",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFE91E63)
            )
            Spacer(modifier = Modifier.height(20.dp))

            TextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Your beautiful name") },
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color(0xFFE91E63),
                    unfocusedIndicatorColor = Color.Gray
                )
            )
            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = {
                    message = if (name.isEmpty()) {
                        "Please write your name first "
                    } else {
                        "I love you so much $name! ❤️❤️❤️\nYou are my everything!"
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE91E63))
            ) {
                Text("Send Love ", fontSize = 20.sp)
            }

            Spacer(modifier = Modifier.height(40.dp))

            Card(
                modifier = Modifier.padding(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Text(
                    text = message,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF880E4F),
                    modifier = Modifier.padding(24.dp)
                )
            }
        }
    }
}