
package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                StudentDashboard()
            }
        }
    }
}

// Task 01: Student Profile
@Composable
fun StudentProfile() {

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("MD Saidul Islam")
        Text("Student ID: 250016")
        Text("Department: CSE")
        Text("Semester: 2nd")
    }
}

// Task 02-05: Reusable Student Information Function
@Composable
fun StudentInfo(
    name: String,
    department: String,
    semester: Int
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(name)
        Text(department)
        Text("Semester: ${semester}")
    }
}

// Extra Task: Student information with Section
@Composable
fun StudentInfoWithSection(
    name: String,
    department: String,
    semester: Int,
    section: String
) {
    Column {
        Text(name)
        Text(department)
        Text("Semester: $semester")
        Text("Section: $section")
    }
}

// Reusable Dashboard Card
@Composable
fun DashboardCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.height(100.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = title,
                fontSize = 13.sp,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = value,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF123B63)
            )
        }
    }
}

// Main Project: Student Dashboard
@Composable
fun StudentDashboard() {

    // Stores whether additional information is visible
    var showMore by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3F4F6))
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {

        // Dashboard heading
        Text(
            text = "Student Dashboard",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF123B63)
        )

        // Student profile card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "MD Saidul Islam",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Text("Student ID: 250016")
                Text("Department: CSE")
                Text("Semester: 2nd")
                Text("Section: A")
            }
        }

        // First row of dashboard cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DashboardCard(
                title = "Semester",
                value = "2nd",
                modifier = Modifier.weight(1f)
            )

            DashboardCard(
                title = "Courses",
                value = "6",
                modifier = Modifier.weight(1f)
            )
        }

        // Second row of dashboard cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DashboardCard(
                title = "GPA",
                value = "3.75",
                modifier = Modifier.weight(1f)
            )

            DashboardCard(
                title = "Credits",
                value = "18",
                modifier = Modifier.weight(1f)
            )
        }

        // Button to show or hide extra information
        Button(
            onClick = {
                showMore = !showMore
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (showMore) "Hide Details"
                else "Show More"
            )
        }

        // Display extra information only when showMore is true
        if (showMore) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFE4EEF8)
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        "Additional Information",
                        fontWeight = FontWeight.Bold
                    )

                    Text("Department: Computer Science and Engineering")
                    Text("Section: A")
                    Text("Student ID: 250016")
                }
            }
        }
    }
}


//Add Box 
// Task 03 — Box Practice

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .background(Color.LightGray)
    ){
        Text(
            text = "C++",
            modifier = Modifier.align(Alignment.TopCenter)
        )
        Text(
            text = "PYTHON",
            modifier = Modifier.align(Alignment.BottomEnd)
        )
    }
