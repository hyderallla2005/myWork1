package com.example.testdigitallemonade

import android.R
import android.media.Image
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp




class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
            }
        }
    }
}

@Composable
@Preview

fun Show(){
    val focusManager = LocalFocusManager.current
    var name by remember {mutableStateOf(value="")}
    var names by remember { mutableStateOf(listOf<String>()) }
    Column(modifier = Modifier
        .clickable(
            onClick = {
                    focusManager.clearFocus()
            }
        )
        .fillMaxSize()
        .padding(16.dp)
    ) {
        Row(
            Modifier.fillMaxWidth()
        ) {

            OutlinedTextField(
                value =name,
                onValueChange ={name =it

                },
                modifier = Modifier.weight(1f),
               // placeholder = {Text("Hyder Alaa")},
               label = {Text("Name ")},
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Go), //Input Method Editor  = Ime
                keyboardActions = KeyboardActions(
                    onGo = {
                        if(name.isNotBlank()){
                            names =names+name
                            name =""
                        }
                    }
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    selectionColors = TextSelectionColors(
                        handleColor = Color.Green,
                        backgroundColor = Color.Red
                    ),
                    unfocusedContainerColor = Color.Cyan,
                    cursorColor = Color.Cyan,
                    unfocusedPlaceholderColor = Color.Blue,
                    focusedPlaceholderColor = Color.Magenta,
                    disabledPlaceholderColor = Color.Green,
                    errorPlaceholderColor = Color.Red,
                    unfocusedBorderColor = Color.Yellow,
                    focusedBorderColor = Color.Cyan
                ),
                //isError = true
//                enabled = false
            )

            Spacer(modifier = Modifier.width(16.dp))
            Button(
                onClick ={
                    focusManager.clearFocus()
                    if(name.isNotBlank()){
                        names =names+name
                        name =""
                    }
                } ){
                Text(text="+")}
        }




NamesList(names=names)

    }
}

@Composable
fun NamesList(
    modifier: Modifier = Modifier,
    names: List<String>) {
    LazyColumn {
        items(names){ currentName ->
            Text(
                currentName,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)


            )
        }
    }


}

