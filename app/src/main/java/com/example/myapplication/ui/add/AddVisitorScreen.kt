package com.example.myapplication.ui.add

import androidx.compose.foundation.layout.*

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.local.entity.VisitorEntity
import com.example.myapplication.domain.model.MainViewModel
import com.example.myapplication.ui.components.DatePickerField
import com.example.myapplication.ui.components.Dropdown
import com.example.myapplication.ui.components.GenderSelection
import com.example.myapplication.ui.components.TimePickerField

@Composable
fun AddVisitorScreen(vm: MainViewModel,visitorEntity: VisitorEntity?, onSave: () -> Unit) {
    val isEnabled = vm.currentRole == "ADMIN"
    val users = vm.users.collectAsState().value
    val category = vm.category.collectAsState().value
    var name by remember { mutableStateOf(visitorEntity?.name?:"") }
    var email by remember { mutableStateOf(visitorEntity?.email?:"") }
        var purposeOfVisit by remember { mutableStateOf(visitorEntity?.purpose?:"") }
    var instructions by remember { mutableStateOf(visitorEntity?.instructions?:"") }
    var mobileNo by remember { mutableStateOf(visitorEntity?.mobile?:"") }
    var selectedUser by remember { mutableStateOf(visitorEntity?.approverId?:"Select User") }
    var selectedCategory by remember { mutableStateOf(visitorEntity?.categoryId?:"Select Category") }
    var appointmentDate by remember { mutableStateOf(visitorEntity?.appointmentDate?:"") }
    var fromTime by remember { mutableStateOf(visitorEntity?.fromTime?:"") }
    var toTime by remember { mutableStateOf(visitorEntity?.toTime?:"") }
    var gender by remember { mutableIntStateOf(0) }
    var nameError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var mobileNoError by remember { mutableStateOf<String?>(null) }
    var selectedUserError by remember { mutableStateOf<String?>("Select User") }
    var selectedCategoryError by remember { mutableStateOf<String?>("Select Category") }
    var appointmentDateError by remember { mutableStateOf<String?>(null) }
    var fromTimeError by remember { mutableStateOf<String?>(null) }
    var toTimeError by remember { mutableStateOf<String?>(null) }
    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            Spacer(modifier = Modifier.height(24.dp))

            print("Size ${users.size}")
            OutlinedTextField(
                value = name,
                onValueChange = {
                    name = it
                    nameError = if (it.trim().isEmpty()) "Name required" else null
                },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth(),
                isError = nameError != null
            )
            if (nameError != null) {
                Text(
                    text = nameError!!,
                    color = Color.Red,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it
                                emailError=if(it.trim().isEmpty()) "Email required" else null},
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )
            if (emailError != null) {
                Text(
                    text = emailError!!,
                    color = Color.Red,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = mobileNo,
                onValueChange = { mobileNo = it
                    mobileNoError= if(it.trim().isEmpty()) "Mobile No required" else null
                },
                label = { Text("Mobile No") },
                textStyle = TextStyle(color = Color.Black),
                isError = mobileNoError!=null,
                modifier = Modifier.fillMaxWidth()
            )
            if (mobileNoError != null) {
                Text(
                    text = mobileNoError!!,
                    color = Color.Red,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = purposeOfVisit,
                onValueChange = { purposeOfVisit = it
                                },
                label = { Text("Purpose of Visit") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                enabled = isEnabled,
                value = instructions,
                onValueChange = { instructions = it },
                label = { Text("Instruction") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            Dropdown(
                list = users,
                selectedText = selectedUser,
                label = { it.userId
                }
            ) {
                selectedUser = it.userId
            }
            Dropdown(
                list = category,
                selectedText = selectedCategory,
                label = { it.name }
            ) {
                selectedCategory = it.name
            }


            DatePickerField(
                selectedDate = appointmentDate,
                onDateSelected = {
                    appointmentDate = it
                }
            )
            TimePickerField(
                selectedTime = fromTime,
                label = "From Time",
                onTimeSelected = { fromTime = it }
            )
            Spacer(modifier = Modifier.height(8.dp))
            TimePickerField(
                selectedTime = toTime,
                label = "To Time",
                onTimeSelected = { toTime = it }
            )

            GenderSelection(
                gender = gender,
                onGenderChange = { gender = it }
            )
            Button(
                onClick = {
                    val data = VisitorEntity(
                        id = visitorEntity?.id ?: 0,
                        appointmentId = visitorEntity?.appointmentId ?: "",
                        name = name,
                        email = email,
                        mobile = mobileNo,
                        purpose = purposeOfVisit,
                        categoryId = selectedCategory,
                        approverId = selectedUser,
                        fromTime = fromTime,
                        toTime =toTime,
                        appointmentDate = appointmentDate
                    )
                    val result = vm.validateAndSave(data)
                    nameError = result.usernameError
                    emailError = result.emailError
                    mobileNoError = result.mobileNoError

                 /*   selectedUserError = result.approverError
                    selectedCategoryError = result.categoryError
                    appointmentDateError = result.dateError
                    fromTimeError = result.fromTimeError
                    toTimeError = result.toTimeError*/
                    if (result.isValid()) {
                        if (visitorEntity == null) {
                            vm.add(data) { onSave() } // ADD
                        } else {
                            vm.update(data) { onSave() } // 🔥 UPDATE
                        }
                    }

                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save")
            }
        }
    }
}