package com.example.statefulandstateless

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.statefulandstateless.ui.theme.StatefulAndStatelessTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StatefulAndStatelessTheme {
            }
        }
    }
}

@Preview()
@Composable
fun HomeSmart() {
    var masterState by remember { mutableStateOf(false) }
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Cyan)
            .padding(12.dp)

    ) {
        Row() {
            StatefulBulb()

            StatelessBulb(isOn = masterState) { masterState = !masterState }
        }
    }
}

@Composable
fun StatefulBulb(modifier: Modifier = Modifier) {
    var isOn by remember { mutableStateOf(false) }
    Button(onClick = {
        isOn=!isOn
    }) {
        Text(text = if (isOn) "Light is ON" else "Light is OFF")
    }
}

@Composable
fun StatelessBulb(
    isOn: Boolean,
    onToggle: () -> Unit
) {
    Button(onClick = onToggle) {
        Text(if (isOn) "ON" else "OFF")
    }
}