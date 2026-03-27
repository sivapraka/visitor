package com.example.myapplication.domain.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.common.Validation
import com.example.myapplication.data.local.AppDatabase
import com.example.myapplication.data.local.entity.VisitorEntity
import com.example.myapplication.ui.list.VisitorValidation
import com.example.myapplication.ui.login.LoginValidation
import com.example.myapplication.ui.login.UiState
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class MainViewModel(private val database: AppDatabase) : ViewModel() {

    var uiState by mutableStateOf<UiState<List<VisitorEntity>>>(UiState.Loading)
        private set

    val users = database.userDao().getApprovers()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val category = database.categoryDao().getAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())


    var currentRole: String = "ADMIN"
    var currentUserId: String = "Admin"

    fun loginValidation(userid: String, pass: String): LoginValidation {

        return LoginValidation(
            usernameError = Validation.validateName(userid),
            passwordError = Validation.validatePassword(pass)
        )
    }

    fun login(userid: String, pass: String,onSuccess: () -> Unit) {
        viewModelScope.launch {
            val user = database.userDao().login(userid, pass)
            if (user != null) {
                currentUserId = user.userId
                currentRole = user.role
                onSuccess()
            }
        }
    }


    fun validateAndSave(visitor: VisitorEntity): VisitorValidation {
        return VisitorValidation(
            usernameError = Validation.validateName(visitor.name),
            mobileNoError = Validation.validateMobile(visitor.mobile),
            emailError = Validation.validateEmail(visitor.email),
            approverError = if (visitor.approverId.trim().isEmpty()) "User is required" else null,
            categoryError = if (visitor.categoryId.trim().isEmpty()) "Category required" else null,
            dateError = Validation.validateDate(visitor.appointmentDate),
            fromTimeError = Validation.validateFromTime(visitor.fromTime),
            toTimeError = Validation.validateFromTime(visitor.toTime),
        )

    }

    suspend fun generateAppointmentId(): String {
        val lastId = database.visitorDao().getLastVisitorId() ?: 0
        val nextId = lastId + 1
        return "VS" + nextId.toString().padStart(2, '0')
    }

    fun loadVisitors() {
        viewModelScope.launch {
            uiState = UiState.Loading
            try {
                var data: MutableList<VisitorEntity>
                if (currentRole == "ADMIN")
                    data = database.visitorDao().getAll() as MutableList<VisitorEntity>
                else
                    data = database.visitorDao()
                        .approverDetails(currentUserId) as MutableList<VisitorEntity>

                uiState = UiState.Success(data)

            } catch (e: Exception) {
                uiState = UiState.Error(e.message ?: "Error")
            }
        }
    }


    fun add(visitor: VisitorEntity, onSuccess: () -> Unit) {
        viewModelScope.launch {
            val id = generateAppointmentId()
            database.visitorDao().insert(
                visitor.copy(
                    appointmentId = id
                )
            )
            loadVisitors()
            onSuccess()
        }
    }

    fun update(visitor: VisitorEntity, onSuccess: () -> Unit) {
        viewModelScope.launch {
            val id = generateAppointmentId()
            database.visitorDao().update(
                visitor.copy(
                    appointmentId = id
                )
            )
            loadVisitors()
            onSuccess()
        }
    }

    fun update(id: String, status: String, remarks: String) {
        viewModelScope.launch {
            database.visitorDao().updateStatus(id, status, remarks)
            loadVisitors()
        }
    }
}