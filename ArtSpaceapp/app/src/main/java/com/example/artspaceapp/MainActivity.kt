package com.example.artspaceapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspaceapp.ui.theme.ArtSpaceAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceAppTheme {
                Surface (modifier = Modifier.fillMaxSize()) {

                    ArtSpaceLayout()



                }
            }
        }
    }
}
@Composable
fun ArtSpaceLayout(){
var currentArt by rememberSaveable { mutableIntStateOf(0) }
    var artist by remember { mutableIntStateOf(0) }
    var year by remember { mutableIntStateOf(0) }

Column(modifier = Modifier
    .fillMaxSize(),
    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally
) {
    when(currentArt){
        0->
            Image(
            painter = painterResource(R.drawable.nothing),
            contentDescription = null,
            modifier = Modifier
                .size(350.dp)
                .background(Color.White)
                .shadow(
                    elevation = 8.dp
                )            .padding(24.dp)
        )
        1->
            Column() {
                Image(
                    painter = painterResource(R.drawable.artest3),
                    contentDescription = null,
                    modifier = Modifier
                        .size(350.dp)
                        .background(Color.White)
                        .shadow(
                            elevation = 8.dp
                        )            .padding(24.dp)


                )
                Spacer(modifier = Modifier.height(22.dp))
                Text(
                    buildAnnotatedString {
                        append("Example ")
                        withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                            append("hyder")
                        }
                        append(" alaa jassm")

                    }
                ) }


    2->Image(
        painter = painterResource(R.drawable.images),
        contentDescription = null,
        modifier = Modifier
            .size(350.dp)
            .background(Color.White)
            .shadow(
                elevation = 8.dp
            )            .padding(24.dp)


    )
        3->Image(
            painter = painterResource(R.drawable.iraqartest1),
            contentDescription = null,
            modifier = Modifier
                .size(350.dp)
                .background(Color.White)
                .shadow(
                    elevation = 8.dp
                )            .padding(24.dp)


        )
        4 ->
            Image(
            painter = painterResource(R.drawable.artest2),
            contentDescription = null,
            modifier = Modifier
                .size(350.dp)
                .background(Color.White)
                .shadow(
                    elevation = 8.dp
                )            .padding(24.dp)
        )
    }


    Spacer(modifier = Modifier.height(22.dp))

    Row(
        modifier = Modifier
            .padding(12.dp)
            ,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Button(
            onClick = {
                if(currentArt <4){
                    currentArt++
                }
                else currentArt =0
            }
        ) {
            Text("Next ")
        }
    Spacer(modifier = Modifier.width(22.dp))
        Button(
            onClick = {

                if(currentArt >0){
                    currentArt--
                }
                else currentArt = 4

            }
        ) {
            Text("Previous")
        }
    }
}

}


@Composable
fun img(){

}
@Preview(showBackground = true)
@Composable
fun ArtPreview(){
ArtSpaceLayout()

}

