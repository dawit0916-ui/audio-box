package com.example.audiobox

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audiobox.ui.theme.AudioBoxTheme
import com.example.audiobox.ui.theme.Coral
import com.example.audiobox.ui.theme.Peach
import com.example.audiobox.ui.theme.Plum
import com.example.audiobox.ui.theme.PlumSoft
import com.example.audiobox.ui.theme.RosePink
import java.util.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AudioBoxTheme {
                Lobby()
            }
        }
    }
}

@Composable
fun Lobby() {
    var roomId by remember { mutableStateOf("") }
    var userName by remember { mutableStateOf("") }
    val context = LocalContext.current

    val sunrise = Brush.verticalGradient(listOf(Peach, Coral, RosePink))
    val buttonBrush = Brush.horizontalGradient(listOf(Coral, RosePink))
    val buttonBrushOff = Brush.horizontalGradient(
        listOf(Coral.copy(alpha = 0.35f), RosePink.copy(alpha = 0.35f))
    )

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = Coral,
        focusedLabelColor = Coral,
        cursorColor = Coral,
        unfocusedBorderColor = Peach.copy(alpha = 0.6f),
        focusedTextColor = Plum,
        unfocusedTextColor = Plum,
        unfocusedLabelColor = PlumSoft
    )

    fun openRoom(isHost: Boolean, id: String) {
        val intent = Intent(context, LiveAudioRoomActivity::class.java)
        intent.putExtra("userId", userName.trim())
        intent.putExtra("roomId", id)
        intent.putExtra("isHost", isHost)
        context.startActivity(intent)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(sunrise)
            .systemBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(84.dp)
                    .background(Color.White.copy(alpha = 0.22f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("🎧", fontSize = 40.sp)
            }
            Spacer(Modifier.height(16.dp))
            Text(
                "AudioBox",
                color = Color.White,
                fontSize = 36.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                "Talk live with friends, anywhere.",
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 15.sp,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(28.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    OutlinedTextField(
                        value = userName,
                        onValueChange = { userName = it },
                        label = { Text("Your name") },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = fieldColors,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(
                        value = roomId,
                        onValueChange = { roomId = it },
                        label = { Text("Room ID (to join)") },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = fieldColors,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(20.dp))

                    val canStart = userName.isNotBlank()
                    Button(
                        onClick = {
                            val id = generateRoomID()
                            roomId = id
                            openRoom(true, id)
                        },
                        enabled = canStart,
                        shape = RoundedCornerShape(16.dp),
                        elevation = null,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Transparent,
                            contentColor = Color.White,
                            disabledContainerColor = Color.Transparent,
                            disabledContentColor = Color.White.copy(alpha = 0.8f)
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .background(
                                if (canStart) buttonBrush else buttonBrushOff,
                                RoundedCornerShape(16.dp)
                            )
                    ) {
                        Text("Start a room", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    }

                    Spacer(Modifier.height(10.dp))

                    val canJoin = userName.isNotBlank() && roomId.isNotBlank()
                    OutlinedButton(
                        onClick = { openRoom(false, roomId.trim()) },
                        enabled = canJoin,
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Coral),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                    ) {
                        Text("Join a room", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

fun generateRoomID(): String {
    val id = StringBuilder()
    while (id.length < 5) {
        id.append(Random().nextInt(10))
    }
    return id.toString()
}