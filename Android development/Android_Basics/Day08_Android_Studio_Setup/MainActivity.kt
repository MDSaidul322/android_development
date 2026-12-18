
package com.example.myapplication

// Android-এর Activity এবং প্রয়োজনীয় Component
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

// Jetpack Compose-এর প্রয়োজনীয় UI Components
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// MainActivity হলো আমাদের Android App-এর প্রধান Activity
class MainActivity : ComponentActivity() {

    // App চালু হলে onCreate() Function প্রথমে কাজ করে
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // setContent() দিয়ে Android App-এর UI তৈরি করা হয়
        setContent {
            // MaterialTheme UI-তে Material Design-এর Style প্রয়োগ করে
            MaterialTheme {
                // Surface হলো UI-এর একটি Container
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    // আমাদের তৈরি Composable Function কল করা হচ্ছে
                    FirstAppScreen()
                }
            }
        }
    }
}

// @Composable দিয়ে বোঝানো হয় এটি একটি Compose UI Function
@Composable
fun FirstAppScreen() {

    // বর্তমান Android Context সংগ্রহ করা হচ্ছে
    val context = LocalContext.current

    // Column ব্যবহার করে UI-কে উপর থেকে নিচে সাজানো হয়
    Column(
        modifier = Modifier
            // পুরো Screen-এর জায়গা ব্যবহার করবে
            .fillMaxSize()

            // Screen-এর চারপাশে 24 dp ফাঁকা রাখবে
            .padding(24.dp),

        // Column-এর ভিতরের সব উপাদান মাঝখানে থাকবে
        horizontalAlignment = Alignment.CenterHorizontally,

        // উপাদানগুলো Screen-এর মাঝামাঝি অবস্থানে থাকবে
        verticalArrangement = Arrangement.Center
    ) {

        // প্রথম Text: App-এর Heading
        Text(
            text = "Welcome to Android Development",
            style = MaterialTheme.typography.headlineSmall
        )

        // দুটি UI Element-এর মাঝে ফাঁকা জায়গা
        Spacer(modifier = Modifier.height(16.dp))

        // দ্বিতীয় Text: পরিচিতি
        Text(
            text = "My First Jetpack Compose App",
            style = MaterialTheme.typography.bodyLarge
        )

        // Text এবং Button-এর মাঝে ফাঁকা জায়গা
        Spacer(modifier = Modifier.height(24.dp))

        // Button তৈরি করা হচ্ছে
        Button(
            onClick = {
                // Button-এ Click করলে Toast Message দেখাবে
                Toast.makeText(
                    context,
                    "Welcome! Your App is Working.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        ) {
            // Button-এর ভিতরের লেখা
            Text(text = "Click Me")
        }
    }
}

// Android Studio Preview-এর জন্য এই Function
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FirstAppScreenPreview() {

    // Preview-তে আমাদের UI দেখা যাবে
    MaterialTheme {
        FirstAppScreen()
    }
}
