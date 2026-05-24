package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.scrollable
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(modifier: Modifier = Modifier) {
    var picture by remember() { mutableStateOf(0)}
    val image = when (picture) {
        0 -> R.drawable.monalisa
        1 -> R.drawable.dali
        2 -> R.drawable.starnight
        else -> R.drawable.girlwithpeaches
    }
    val imageText = when (picture) {
        0 -> "Мона Лиза"
        1 -> "Постоянство памяти"
        2 -> "Звездная ночь"
        else -> "Девочка с персиками"
    }
    val artist = when (picture) {
        0 -> "Леонардо да Винчи"
        1 -> "Сальвадор Дали"
        2 -> "Винсент Ван Гог"
        else -> "Валентин Александрович Серов"
    }
    val year = when (picture) {
        0 -> "1503"
        1 -> "1931"
        2 -> "1889"
        else -> "1887"
    }
    Column(
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
    ) {
        Column (
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .weight(1f)
        ){
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .shadow(6.dp)
                    .padding(30.dp)
            ) {
                Image(
                    painter = painterResource(image),
                    contentDescription = imageText,
                    contentScale = ContentScale.FillWidth,
                    modifier = Modifier
                        .fillMaxWidth()
                )
            }
        }

        Spacer(
            modifier = Modifier
                .height(15.dp)
        )
        Box(
            modifier = Modifier
                .background(color = Color(0xFFE1E2E3))
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Column() {
                Text(
                    text = imageText,
                    fontSize = 20.sp,
                )
                Row() {
                    Text(
                        text = artist,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                    )
                    Text(
                        text = " ($year)",
                        fontSize = 14.sp,
                    )
                }
            }

        }
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 15.dp, bottom = 10.dp, start = 20.dp, end = 20.dp)
        ) {
            Button(
                onClick = {picture = if (picture > 0) (picture - 1) else 3}
            ) {
                Text(text = "Предыдущее")
            }
            Button(
                onClick = {picture = (picture + 1) % 4}
            ) {
                Text(text = "Следующее")
            }
        }
    }

}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ArtSpaceTheme {
        Greeting()
    }
}