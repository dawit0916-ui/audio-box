package com.example.audiobox

import android.content.Intent
import android.os.Bundle
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audiobox.ui.theme.AudioBoxTheme
import java.util.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AudioBoxTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MockLogin(

                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MockLogin(modifier: Modifier){
    var roomId by remember {
        mutableStateOf("")
    }
    var userName by remember { mutableStateOf("") }
    val context = LocalContext.current;
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment  = Alignment.CenterHorizontally
    ) {
        Text("a u d i o  b o x" , fontSize = 32.sp)
        OutlinedTextField(value = roomId , onValueChange = {
            roomId = it;
        } , label = {Text("room Id")})
        OutlinedTextField(value = userName , onValueChange = {
            userName = it;
        } , label = {Text("username")})
        Spacer(modifier = Modifier.height(2.dp))
        Button(onClick = {
            roomId = generateRoomID();
            val intent = Intent(context, LiveAudioRoomActivity::class.java)
            intent.putExtra("userId", userName)
            intent.putExtra("roomId", roomId)
            intent.putExtra("isHost",true)
            context.startActivity(intent)
        } , modifier = Modifier.padding(2.dp)) {
            Text("Start Audio Boxy")
        }
        Button(onClick = {

            val intent = Intent(context, LiveAudioRoomActivity::class.java)
            intent.putExtra("userId", userName)
            intent.putExtra("roomId", roomId)
            intent.putExtra("isHost",false)
            context.startActivity(intent)
        } , modifier = Modifier.padding(2.dp)) {
            Text("Join Audio Boxy")
        }
    }
}

fun generateRoomID() : String{

    var id = StringBuilder();
    while (id.length < 5){
        var random = Random().nextInt(10)
        id.append(random)
    }
    return id.toString()
}