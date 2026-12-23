
package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll

import androidx.compose.material3.*

import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Android App চালু হলে Registration Screen দেখাবে
        setContent {
            MaterialTheme {
                Day12Screen()
            }
        }
    }
}


// ==========================================
// MAIN SCREEN
// Day 12-এর সব Homework এখানে দেখানো হবে
// ==========================================

@Composable
fun Day12Screen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF2F2F2))
            .verticalScroll(rememberScrollState())
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Android Development - Day 12",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Task 01
        SimpleTextFieldTask()

        Spacer(modifier = Modifier.height(20.dp))

        // Task 02
        MultipleInputTask()

        Spacer(modifier = Modifier.height(20.dp))

        // Task 03
        StatePracticeTask()

        Spacer(modifier = Modifier.height(20.dp))

        // Task 04
        StudentRegistrationTask()

        Spacer(modifier = Modifier.height(20.dp))
    }
}


// ==========================================
// TASK 01 - SIMPLE TEXTFIELD
// User-এর Name Input নিয়ে নিচে দেখানো
// ==========================================

@Composable
fun SimpleTextFieldTask() {

    // Name-এর State
    var name by rememberSaveable {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color.White,
                RoundedCornerShape(12.dp)
            )
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Task 01 - Simple TextField",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        // User এখানে নিজের Name লিখবে
        OutlinedTextField(
            value = name,

            // User-এর নতুন Input State-এ রাখবে
            onValueChange = {
                name = it
            },

            label = {
                Text("Enter Your Name")
            },

            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Input করা Name দেখাবে
        Text(
            text = "Your Name: $name",
            fontSize = 16.sp
        )
    }
}


// ==========================================
// TASK 02 - MULTIPLE INPUT
// Name ও Department Input নিয়ে Button Click
// করলে দুটি তথ্য দেখাবে
// ==========================================

@Composable
fun MultipleInputTask() {

    // দুটি আলাদা State
    var name by rememberSaveable {
        mutableStateOf("")
    }

    var department by rememberSaveable {
        mutableStateOf("")
    }

    // Result-এর State
    var result by rememberSaveable {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color.White,
                RoundedCornerShape(12.dp)
            )
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Task 02 - Multiple Input",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Name Input
        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
            },
            label = {
                Text("Your Name")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Department Input
        OutlinedTextField(
            value = department,
            onValueChange = {
                department = it
            },
            label = {
                Text("Your Department")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Button Click করলে তথ্য দেখাবে
        Button(
            onClick = {

                if (
                    name.isNotBlank() &&
                    department.isNotBlank()
                ) {
                    result = "Name: $name\nDepartment: $department"
                } else {
                    result = "Please fill both fields!"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Show Information")
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Button Click-এর Result
        Text(
            text = result,
            fontSize = 16.sp
        )
    }
}


// ==========================================
// TASK 03 - STATE PRACTICE
// Button Click করলে Text পরিবর্তন হবে
// ==========================================

@Composable
fun StatePracticeTask() {

    // প্রথমে Welcome দেখাবে
    var message by rememberSaveable {
        mutableStateOf("Welcome")
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color.White,
                RoundedCornerShape(12.dp)
            )
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Task 03 - State Practice",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        // State-এর বর্তমান Value দেখাবে
        Text(
            text = message,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {

                // Button Click করলে State পরিবর্তন হবে
                message = "Hello Saidul"
            }
        ) {
            Text("Click Me")
        }
    }
}


// ==========================================
// TASK 04 - STUDENT REGISTRATION
// Name, ID, Department ও Semester Input
// সব তথ্য পূরণ হলে Registration Successful
// ==========================================

@Composable
fun StudentRegistrationTask() {

    // Student Information-এর State

    var name by rememberSaveable {
        mutableStateOf("")
    }

    var studentId by rememberSaveable {
        mutableStateOf("")
    }

    var department by rememberSaveable {
        mutableStateOf("")
    }

    var semester by rememberSaveable {
        mutableStateOf("")
    }

    // Registration Result
    var message by rememberSaveable {
        mutableStateOf("")
    }

    var isSuccess by rememberSaveable {
        mutableStateOf(false)
    }


    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color.White,
                RoundedCornerShape(12.dp)
            )
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Form Title
        Text(
            text = "Task 04 - Student Registration",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(15.dp))


        // Student Name Input
        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
            },
            label = {
                Text("Student Name")
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(10.dp))


        // Student ID Input
        OutlinedTextField(
            value = studentId,
            onValueChange = {
                studentId = it
            },
            label = {
                Text("Student ID")
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(10.dp))


        // Department Input
        OutlinedTextField(
            value = department,
            onValueChange = {
                department = it
            },
            label = {
                Text("Department")
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(10.dp))


        // Semester Input
        OutlinedTextField(
            value = semester,
            onValueChange = {
                semester = it
            },
            label = {
                Text("Semester")
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(15.dp))


        // Registration Button
        Button(
            onClick = {

                // সব Field পূরণ করা হয়েছে কি না পরীক্ষা
                if (
                    name.isNotBlank() &&
                    studentId.isNotBlank() &&
                    department.isNotBlank() &&
                    semester.isNotBlank()
                ) {

                    // সব তথ্য পূরণ হলে Success
                    isSuccess = true

                    message = """
                        Registration Successful!
                        
                        Name: $name
                        ID: $studentId
                        Department: $department
                        Semester: $semester
                    """.trimIndent()

                } else {

                    // কোনো Field খালি থাকলে Error
                    isSuccess = false

                    message = "Please fill all fields!"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Register")
        }

        Spacer(modifier = Modifier.height(15.dp))


        // Registration Result
        if (message.isNotEmpty()) {

            Text(
                text = message,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,

                // Success হলে Green, Error হলে Red
                color = if (isSuccess) {
                    Color(0xFF16803C)
                } else {
                    Color.Red
                }
            )
        }
    }
}
