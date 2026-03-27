package com.example.myapplication.common

object Validation {

    fun validateName(name: String): String? {
        return if (name.trim().isEmpty()) "Name is required" else null
    }

    fun validateEmail(email: String): String? {
        return if (email.isEmpty()) {
            "Email is required"
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            "Invalid email"
        } else null
    }

    fun validateMobile(mobile: String): String? {
        return if (mobile.length != 10) {
            "Mobile must be 10 digits"
        } else null
    }

    fun validatePurpose(purpose: String): String? {
        return if (purpose.trim().isEmpty()) "Purpose required" else null
    }

    fun validateDate(date: String): String? {
        return if (date.isEmpty()) "Select date" else null
    }
}


