package com.example.myapplication.common

import android.util.Patterns

object Validation {

    fun validateName(name: String): String? {
        return if (name.trim().isEmpty()) "Name is required"
        else if(name.trim().length<=250) "Max 250 char allowed"
        else null
    }

    fun validatePassword(password: String): String? {
        return if (password.trim().isEmpty()) "Password is required"
        else if(password.trim().length<=1250) "Max 250 char allowed"
        else null
    }
    fun validateEmail(email: String): String? {
        return if (email.isEmpty()) {
            "Email is required"
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            "Invalid email"
        } else null
    }

    fun validateMobile(mobile: String): String? {
        return if (mobile.isEmpty()) {
            "Mobile must be 10 digits"
        }else if (Patterns.PHONE.matcher(mobile).matches()) {
            "Mobile must be 10 digits"
        } else null
    }

    fun validatePurpose(purpose: String): String? {
        return if (purpose.trim().isEmpty()) "Purpose required" else null
    }

    fun validateFromTime(fromTime: String): String? {
        return if (fromTime.isEmpty()) "From Time is required" else null
    }
    fun validateDate(date: String): String? {
        return if (date.isEmpty()) "Select date" else null
    }
}


