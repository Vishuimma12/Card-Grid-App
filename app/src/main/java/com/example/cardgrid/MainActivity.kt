package com.example.cardgrid

import android.os.Bundle
import android.text.Layout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cardgrid.ui.theme.CardGridTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CardGridTheme {
                GridScreen()
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GridScreen() {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .weight(1f)
                .fillMaxSize()
                .padding(top = 30.dp)
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize(),
            ) {
                Card(
                    modifier = Modifier.fillMaxSize(),
                    shape = RectangleShape,
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFEADDFF),

                    )
                ) {
                    Column (
                        modifier = Modifier.fillMaxSize().padding(16.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally

                    ) {
                        Text(
                            "Text composable",
                            modifier = Modifier.padding(bottom = 16.dp),
                            fontWeight = Bold,
                        )
                        Text(
                            "Displays text and follows the recommended Material Design guidelines.",
                            textAlign = TextAlign.Justify
                        )
                    }

                }
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
            ) {
                Card(
                    modifier = Modifier.fillMaxSize(),
                    shape = RectangleShape,
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFD0BCFF)
                    )
                ) {
                    Column (
                        modifier = Modifier.fillMaxSize().padding(16.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally

                    ) {
                        Text(
                            "Image composable",
                            modifier = Modifier.padding(bottom = 16.dp),
                            fontWeight = Bold,
                        )
                        Text(
                            "Creates a composable that lays out and draws a given Painter class object.",
                            textAlign = TextAlign.Justify
                        )
                    }
                }
            }
        }

        Row(modifier = Modifier.weight(1f)) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
            ) {
                Card(
                    modifier = Modifier.fillMaxSize(),
                    shape = RectangleShape,
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFB69DF8)
                    )
                ) {
                    Column (
                        modifier = Modifier.fillMaxSize().padding(16.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally

                    ) {
                        Text(
                            "Row composable",
                            modifier = Modifier.padding(bottom = 16.dp),
                            fontWeight = Bold,
                        )
                        Text(
                            "A layout composable that places its children in a horizontal sequence.",
                            textAlign = TextAlign.Justify
                        )
                    }
                }
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
            ) {
                Card(
                    modifier = Modifier.fillMaxSize(),
                    shape = RectangleShape,
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFF6EDFF)
                    )
                ) {
                    Column (
                        modifier = Modifier.fillMaxSize().padding(16.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally

                    ) {
                        Text(
                            "Column composable",
                            modifier = Modifier.padding(bottom = 16.dp),
                            fontWeight = Bold,
                        )
                        Text(
                            "A layout composable that places its children in a vertical sequence.",
                            textAlign = TextAlign.Justify
                        )
                    }
                }
            }
        }
    }
}
