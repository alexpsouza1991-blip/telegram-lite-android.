package com.telegramlite.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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
            TelegramLiteApp()
        }
    }
}

data class Chat(
    val name: String,
    val message: String,
    val time: String,
    val initials: String
)

@Composable
fun TelegramLiteApp() {
    val chats = listOf(
        Chat("Mensagens salvas", "Suas mensagens pessoais", "17:40", "★"),
        Chat("Telegram", "Bem-vindo ao Telegram Lite", "16:25", "T"),
        Chat("Grupo de amigos", "Últimas mensagens", "15:10", "G"),
        Chat("Família", "Tudo bem por aí?", "Ontem", "F")
    )

    var search by remember { mutableStateOf("") }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF17212B)
        ) {
            Column {
                Text(
                    text = "Telegram",
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(20.dp)
                )

                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    placeholder = { Text("Buscar") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    singleLine = true
                )

                LazyColumn {
                    items(chats.filter {
                        it.name.contains(search, ignoreCase = true)
                    }) { chat ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { }
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .background(
                                        Color(0xFF3390EC),
                                        CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = chat.initials,
                                    color = Color.White,
                                    fontSize = 22.sp
                                )
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = chat.name,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )

                                Text(
                                    text = chat.message,
                                    color = Color(0xFFAAAAAA),
                                    fontSize = 14.sp
                                )
                            }

                            Text(
                                text = chat.time,
                                color = Color(0xFFAAAAAA),
                                fontSize = 12.sp
                            )
                        }

                        HorizontalDivider(
                            color = Color(0xFF263746)
                        )
                    }
                }
            }
        }
    }
}
