package com.example.test2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.test2.ui.theme.Test2Theme
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.viewinterop.NoOpUpdate

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Test2Theme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize(),
                    color = Color.Cyan
                ) {
            TaskManager()
                }
            }
        }
    }
}
@Composable
@Preview
fun TaskManager(){
    Column(
    modifier = Modifier
        .fillMaxSize()
    ) {
        Row(modifier = Modifier.weight(1f)
        ) {
            Template("hyder","sdajhfiabehfhsabiqwe", background = Color.Yellow, modifier = Modifier.weight(1f))
            Template("hyder","sdajhfiabehfhsabiqwe", background = Color.Red, modifier = Modifier.weight(1f))
        }
        Row(modifier = Modifier
            .weight(1f)
        ) {
            Column (modifier = Modifier.weight(1f)){
                Template(
                    "Text Text Text text",
                    description = "DescriptionDescriptionDescriptionDescriptionDescriptionDescription",
                    background =Color.Green,
                    modifier = Modifier.weight(1f)
                )
            }
            Column (modifier = Modifier.weight(1f)){
                Template(
                    "Text Text",
                    description = "DescriptionDescriptionDescriptionDescriptionDescriptionDescription",
                    background =Color.DarkGray,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun Template(
    title: String,
    description: String,
    background: Color,
    modifier: Modifier= Modifier
    ){
Column(modifier
    .fillMaxSize()
    .background(background)
    .padding(16.dp),
    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally
) {
Text(
    text=title,
    fontWeight = FontWeight.Bold,
)
        Text(description,
            textAlign = TextAlign.Justify)
}

}












