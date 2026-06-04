package com.example.styleqapp

import android.R.attr.fontFamily
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.styleqapp.ui.theme.StyleQAppTheme
import kotlinx.coroutines.delay
import com.example.styleqapp.ui.theme.StyleQAppTheme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StyleQAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SplashScreen(
                        modifier = Modifier.padding(innerPadding),
                        onNavigate = TODO(),
                    )
                }
            }
        }
    }
}
val PlayfairDisplay = FontFamily(
Font (R.font.Playfair)
)

@Composable
fun SplashScreen(modifier: Modifier = Modifier,onNavigate: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(3000)
        onNavigate()
    }
    Box(
        modifier = Modifier.fillMaxSize().background(
            Brush.verticalGradient(listOf(Color(0xFF0D47A1), Color(0xFF001F54)))
        ),
        contentAlignment = Alignment.Center
    ) {
        Row {
            Text("Style",
                fontSize = 40.sp,
                color = Color.White,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.SansSerif
            )
            Text("Q",
                fontSize = 40.sp,
                color = Color.Yellow,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.SansSerif
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    StyleQAppTheme {
        SplashScreen(
            modifier = TODO(),
            onNavigate = TODO()
        )
    }
}
