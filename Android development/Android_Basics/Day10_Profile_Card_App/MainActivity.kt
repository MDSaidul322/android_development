
package com.example.myapplication

// Android basic imports
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

// Jetpack Compose UI imports
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Main Activity: App-এর প্রবেশদ্বার
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Compose UI চালু করা
        setContent {
            MaterialTheme {
                StudentProfileScreen()
            }
        }
    }
}

// Student Profile Screen
@Composable
fun StudentProfileScreen() {

    // Button click করলে Message পরিবর্তন হবে
    var message by remember {
        mutableStateOf("Welcome to my profile!")
    }

    // পুরো Screen-এর Layout
    Column(
        modifier = Modifier
            .fillMaxSize() // সম্পূর্ণ Screen ব্যবহার
            .background(Color(0xFFEAF2FF)) // Background Color
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Profile Card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White)
                .padding(20.dp),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Student Profile Image
            Image(
                painter = painterResource(R.drawable.student_photo),
                contentDescription = "Student Profile Image",
                modifier = Modifier
                    .size(110.dp)
                    .clip(RoundedCornerShape(55.dp))
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Student Name
            Text(
                text = "MD Saidul Islam",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Student ID
            Text(
                text = "ID: 250016",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Department
            Text(
                text = "Department of CSE",
                fontSize = 16.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Semester and Section
            Text(
                text = "2nd Semester | Section A",
                fontSize = 14.sp,
                color = Color.Blue
            )

            Spacer(modifier = Modifier.height(8.dp))

            // University Name
            Text(
                text = "Daffodil Institute of IT",
                fontSize = 16.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Interactive Button
            Button(
                onClick = {
                    message = "Thanks for visiting my profile!"
                }
            ) {
                Text("Show Details")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Button Click-এর পর পরিবর্তিত Message
            Text(
                text = message,
                fontSize = 14.sp,
                color = Color(0xFF008000)
            )
        }
    }
}
