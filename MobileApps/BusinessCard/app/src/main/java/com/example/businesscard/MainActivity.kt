package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import com.example.businesscard.ui.theme.BusinessCardTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Page(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Page(modifier: Modifier = Modifier) {
    val andrLogo = painterResource(R.drawable.android_logo)
    val phoneLogo = painterResource(R.drawable.baseline_phone_24)
    val shareLogo = painterResource(R.drawable.share)
    val letterLogo = painterResource(R.drawable.letter)
    Column (
        verticalArrangement = Arrangement.SpaceBetween,
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFD2E8D4))


    ){
        Column (
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ){
            Image(
                painter = andrLogo,
                contentDescription = null,
                modifier = Modifier
                    .background(color = Color(0xFF073042))
                    .width(100.dp)
                    .height(100.dp)
            )
            Text(
                text = "Jennifer Doe",
                textAlign = TextAlign.Center,
                fontSize = 11.em,
                modifier = Modifier
                    .padding(bottom = 10.dp, top = 5.dp)
            )
            Text(
                text = "Android Developer Extraordinaire",
                fontWeight = FontWeight.Bold,
                color = Color(0xFF006D3B)

            )
        }
        Column (
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(40.dp)
        ){
            Row (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 40.dp, end = 40.dp, top = 10.dp)
            ){
                Image(
                    painter = phoneLogo,
                    contentDescription = null
                )
                Spacer(
                    modifier = Modifier
                        .width(25.dp)
                )
                Text(
                    text = "+11 (123) 444 555 666"
                )
            }
            Row (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 40.dp, end = 40.dp, top = 10.dp)
            ){
                Image(
                    painter = shareLogo,
                    contentDescription = null
                )
                Spacer(
                    modifier = Modifier
                        .width(25.dp)
                )
                Text(
                    text = "@AndroidDev"
                )
            }
            Row (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 40.dp, end = 40.dp, top = 10.dp)
            ){
                Image(
                    painter = letterLogo,
                    contentDescription = null
                )
                Spacer(
                    modifier = Modifier
                        .width(25.dp)
                )
                Text(
                    text = "jen.doe@android.com"
                )
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BusinessCardTheme {
        Page()
    }
}