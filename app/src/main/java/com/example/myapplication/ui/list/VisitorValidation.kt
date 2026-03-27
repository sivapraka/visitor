package com.example.myapplication.ui.list

data class VisitorValidation(
    val usernameError: String? = null,
    val emailError: String? = null,
    val mobileNoError: String? = null,
    val purposeError: String? = null,
    val dateError: String? = null,
    val fromTimeError: String? = null,
    val toTimeError: String? = null,
    val categoryError: String? = null,
    val genderError: String? = null,
    val approverError: String? = null,
) {

    fun isValid() =
        usernameError == null && emailError == null && mobileNoError == null && purposeError == null && dateError == null && fromTimeError == null && toTimeError == null && categoryError == null && genderError == null && approverError == null

}
