package com.example.studentrecords.util

fun validateStudent(
    name: String,
    course: String,
    yearText: String,
): String? {
    if (name.isBlank()) {
        return "Name cannot be empty."
    }

    if (course.isBlank()) {
        return "Course cannot be empty."
    }

    if (yearText.isBlank()) {
        return "Year level cannot be empty."
    }

    val year = yearText.trim().toIntOrNull()
        ?: return "Year level must be a number."

    if (year < 1 || year > 5) {
        return "Year level must be between 1 and 5."
    }

    return null
}
