package com.example.buttonhewan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.buttonhewan.ui.theme.ButtonHewanTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ButtonHewanTheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    GambarHewan(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun GambarHewan(modifier: Modifier = Modifier) {
    var result by remember {
        mutableStateOf( value = 1 )
    }

    val hewanResource = when (result) {
        1 -> R.drawable.hewan_1
        2 -> R.drawable.hewan_2
        3 -> R.drawable.hewan_3
        4 -> R.drawable.hewan_4
        else -> R.drawable.hewan_5

    }
    Column  (

        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment =  Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource( hewanResource),
            contentDescription = result.toString()
        )
        Spacer(modifier = Modifier.height( height = 16.dp))

        Button(onClick = { result = (1..5).random() }) {
            Text(stringResource(R.string.acak_button))
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ButtonHewanTheme {
        GambarHewan()
    }
}