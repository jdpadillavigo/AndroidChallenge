package com.example.androidchallenge

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.androidchallenge.card.domain.Card
import com.example.androidchallenge.card.presentation.CardScreen
import com.example.androidchallenge.ui.theme.AndroidChallengeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val cardTest = Card(
            type = "OMEGA",
            flight = "Flight 673",
            date = "Nov. 3, 2018",
            passenger = "Solange Ora",
            boardingTime = "11:37AM EST",
            gate = "F-35",
            classPassenger = "Priority",
            zone = "3",
            seat = "23D",
            ori = "JFK",
            origin = "New York, NY",
            dest = "MCO",
            destiny = "Orlando, FL",
            QR = R.drawable.qr
        )

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidChallengeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CardScreen(
                        modifier = Modifier.padding(innerPadding),
                        card = cardTest
                    )
                }
            }
        }
    }
}
