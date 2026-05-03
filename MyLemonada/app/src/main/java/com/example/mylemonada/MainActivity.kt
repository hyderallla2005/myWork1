package com.example.mylemonada

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mylemonada.ui.theme.MyLemonadaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyLemonadaTheme {
                MyLenmoneApp()
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyLenmoneApp(){
    var currentState by remember { mutableIntStateOf(1) }
    var squeeze by remember { mutableIntStateOf(0) }
 Scaffold(
     topBar = {
         CenterAlignedTopAppBar(
             title = {
                 Text("Lemonade", fontWeight = FontWeight.Bold)
             },
             colors = TopAppBarDefaults.largeTopAppBarColors(
                 containerColor = MaterialTheme.colorScheme.primaryContainer
             )

         )

     }


 ) {innerPadding ->innerPadding
     Surface(

         modifier = Modifier
             .fillMaxSize(),
            color= MaterialTheme.colorScheme.primary
     ){
         when(currentState){
             1 -> {
                 LemonContent(
                     textNameState =R.string.LemonTree,
                     drawResource = R.drawable.lemon_tree,
                     onImageClick = {
                         currentState=2
                         squeeze=(2..7).random()
                     }
                 ) 
             }
             2 ->
                 LemonContent(
                     textNameState = R.string.Lemon,
                     R.drawable.lemon_squeeze,
                     onImageClick = {
                         squeeze --
                         if(squeeze ==0) currentState =3

                     }
                 )
             3 -> LemonContent(
                 textNameState = R.string.GlassOfLemonade,
                 R.drawable.lemon_drink,
                 {
                     currentState =4
                 }

             )
             4->LemonContent(
                 R.string.EmptyGlass,
                 R.drawable.lemon_restart,
                 onImageClick = {currentState=1}
             )
         }
     }


 }

}
@Composable
@Preview
fun PreviewLemonade(){
    MyLemonadaTheme(){
        MyLenmoneApp()

    }

}

@Composable
fun LemonContent(
    textNameState : Int,
    drawResource : Int,
    onImageClick: () -> Unit
){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    )
    {
        Button(
            onClick = onImageClick,
            shape = RoundedCornerShape(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer, contentColor = Color.White),



        ){
            Image(
                painter = painterResource(drawResource) ,
                contentDescription = null

            )

        }
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text= stringResource(textNameState),
            style= MaterialTheme.typography.bodyLarge,
            color = Color.White
        )

    }
}

