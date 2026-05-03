package com.example.tipcalculaterpart1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.KeyboardOptions.Companion
import androidx.compose.foundation.text.input.InputTransformation.Companion.keyboardOptions
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tipcalculaterpart1.ui.theme.TipCalculaterPart1Theme
import java.text.NumberFormat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TipCalculaterPart1Theme {

            }
        }
    }
}

@Composable
@Preview
fun TipCalculater(){
var amountInput  by rememberSaveable() { mutableStateOf("") }
    val amountDouble =amountInput .toDoubleOrNull() ?:0.0
    val tip =calculateTip(amountDouble)
Column(modifier = Modifier
    .fillMaxSize()
    .background(Color.Gray)
    .padding(16.dp),
    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally
) {
    Text(stringResource(R.string.calculate_tip))
    Spacer(modifier = Modifier.height(13.dp))
    EditNumberValue(value =amountInput ) {amountInput  =it }
    Spacer(modifier = Modifier.height(112.dp))
    Text(
        stringResource(R.string.tip_amount,tip) ,
                fontWeight = FontWeight.Bold,
                fontStyle = FontStyle.Italic)
}
}

@Composable
fun EditNumberValue(value: String,
    onValueChange:(String) -> Unit ,

){
    TextField(
        singleLine = true,
        value = value,
        onValueChange = onValueChange,
        placeholder = {Text("0.00")},
        label = {Text(stringResource(R.string.bill_amount)) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
    )

HiScreen()
}

private fun calculateTip(amount: Double =0.00 ,tipPrecent: Double=15.0 ):String{
    val tip = tipPrecent /100 * amount
    return NumberFormat.getCurrencyInstance().format(tip)

}


@Composable
fun HiScreen(){
var name by remember { mutableStateOf("") }

    HiTemplate(name=name){name = it}
}

@Composable
fun HiTemplate(name: String,onNameChange:(String) -> Unit){

    Column(
        modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {
        Text("Hello my friend $name")
        TextField(
            value = name,
            onValueChange = onNameChange,
            placeholder = {Text("name")}
        )
    }

}
