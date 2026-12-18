
package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

// MainActivity হলো App-এর প্রধান Activity
class MainActivity : ComponentActivity() {

    // App চালু হলে এই Function কাজ করবে
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Compose UI শুরু হচ্ছে
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    CounterApp()
                }
            }
        }
    }
}

// Counter App-এর মূল UI Function
@Composable
fun CounterApp() {

    // State তৈরি করা হয়েছে, Counter-এর শুরুতে মান 0
    // remember State-এর মান মনে রাখে
    // mutableStateOf মান পরিবর্তন হলে UI আপডেট করে
    val counter = remember { mutableStateOf(0) }

    // Column দিয়ে UI উপর থেকে নিচে সাজানো হচ্ছে
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // App-এর Title
        Text(
            text = "Counter App",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(30.dp))

        // বর্তমান Counter-এর সংখ্যা দেখানো হচ্ছে
        Text(
            text = counter.value.toString(),
            fontSize = 60.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Counter-এর অবস্থা অনুযায়ী Message দেখানো
        when (counter.value) {
            0 -> Text(text = "Minimum Limit Reached!")
            10 -> Text(text = "Maximum Limit Reached!")
            else -> Text(text = "Keep Counting!")
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Increment এবং Decrement Button একই Row-তে থাকবে
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Decrement Button
            Button(
                onClick = {
                    // Counter 0-এর বেশি হলে কমবে
                    if (counter.value > 0) {
                        counter.value--
                    }
                },

                // Counter 0 হলে Button Disabled থাকবে
                enabled = counter.value > 0
            ) {
                Text(text = "-")
            }

            // Increment Button
            Button(
                onClick = {
                    // Counter 10-এর কম হলে বাড়বে
                    if (counter.value < 10) {
                        counter.value++
                    }
                },

                // Counter 10 হলে Button Disabled থাকবে
                enabled = counter.value < 10
            ) {
                Text(text = "+")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Reset Button
        OutlinedButton(
            onClick = {
                // Counter আবার 0 করা হচ্ছে
                counter.value = 0
            }
        ) {
            Text(text = "Reset")
        }
    }
}

// Android Studio Preview
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CounterAppPreview() {
    MaterialTheme {
        CounterApp()
    }
}
