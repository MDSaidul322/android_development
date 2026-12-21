
# Day 11: Jetpack Compose Layouts

**Student Name:** MD Saidul Islam  
**Student ID:** 250016  
**Department:** CSE  
**Section:** A  
**Semester:** 2nd

---

## Learning Objectives

In this lesson, I learned:

- Column, Row, and Box layouts.
- Arrangement and Alignment.
- Modifier and Nested Layouts.
- Reusable Composable Functions.
- Function Parameters.
- Card and Spacer.
- remember and mutableStateOf.
- Button click events.
- Conditional UI using if.
- Modifier.weight().

---

## Task 01: Student Profile

Created a Composable function to display student information.

```kotlin
@Composable
fun StudentProfile() {
    Column {
        Text("MD Saidul Islam")
        Text("Student ID: 250016")
        Text("Department: CSE")
        Text("Semester: 2nd")
    }
}
```

## Task 02: Function Parameters

Created a reusable function using String parameters.

```kotlin
@Composable
fun StudentInfo(
    name: String,
    department: String
) {
    Column {
        Text(name)
        Text(department)
    }
}
```

## Task 03: Calling a Function

Called StudentInfo() with student information.

```kotlin
StudentInfo("MD Saidul Islam", "CSE")
```

## Task 04: Function Reusability

Used the same function for multiple students.

```kotlin
StudentInfo("Safwan bin Shafiq", "CSE")
StudentInfo("Thuhidur Rahman Fahim", "CSE")
```

## Task 05: Adding Integer Parameter

Added semester as an Int parameter.

```kotlin
@Composable
fun StudentInfo(
    name: String,
    department: String,
    semester: Int
) {
    Column {
        Text(name)
        Text(department)
        Text(semester.toString())
    }
}

StudentInfo("MD Saidul Islam", "CSE", 2)
```

**Important:** `toString()` converts an Integer into a String so that it can be displayed using Text().

---

## Main Project: Student Dashboard

### Features

- Student Profile Card
- Student ID and Department
- Semester Information
- Dashboard Statistics
- Reusable Dashboard Cards
- Show More / Hide Details Button

### Layout Concepts

**Column:** Arranges elements vertically.

**Row:** Arranges elements horizontally.

**Box:** Places content inside the same layout area.

**Arrangement:** Controls spacing between child elements.

**Alignment:** Controls the position of child elements.

**Modifier:** Controls size, padding, background and layout behaviour.

**weight(1f):** Distributes available space proportionally.

---

## State Management

Used remember and mutableStateOf to manage UI state.

```kotlin
var showMore by remember {
    mutableStateOf(false)
}
```

### Button Click Event

```kotlin
Button(
    onClick = {
        showMore = !showMore
    }
) {
    Text("Show More")
}
```

### Conditional UI

```kotlin
if (showMore) {
    Text("Additional Information")
}
```

When showMore is true, additional information is displayed.

---

## Project Information

**Project Name:** Student Dashboard  
**Platform:** Android  
**Language:** Kotlin  
**UI Framework:** Jetpack Compose  
**Lesson:** Day 11

## Learning Summary

By completing Day 11, I practised building Android UI with Jetpack Compose.

I learned how to arrange UI elements, create reusable composable functions, pass parameters, manage simple UI states, and build a student dashboard.

---

## Completion Checklist

- [x] Column
- [x] Row
- [x] Box
- [x] Arrangement
- [x] Alignment
- [x] Modifier
- [x] Nested Layout
- [x] Reusable Functions
- [x] String and Int Parameters
- [x] Dashboard Cards
- [x] State Management
- [x] Button Click Events
- [x] Conditional UI

---

**Next Lesson:** Day 12 – LazyColumn, LazyRow and Lists.
