package com.example.fcmeventnotify
/*
    * Nama     : Fiqri Sepdian Hermawan Putra
    * NIM      : 10122909
    * Kelas    : IF-13k
    * */
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.messaging.FirebaseMessaging

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                EventNotifyApp()
            }
        }
    }
}

@Composable
fun EventNotifyApp() {
    var token by remember { mutableStateOf("Mengambil token...") }

    LaunchedEffect(Unit) {
        FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
            if (task.isSuccessful) {
                token = task.result
                Log.d("FCM", "Token: $token")
            } else {
                token = "Gagal ambil token"
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Token FCM:", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = token, style = MaterialTheme.typography.bodyMedium)
    }
}