package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "visitors")
data class VisitorEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val appointmentId: String="",
    val name: String,
    val email: String,
    val mobile: String,
    val categoryId: String,
    val approverId: String,
    val fromTime: String,
    val toTime: String,
    val purpose: String="",
    val instructions: String="",
    val status: String="PENDING",
    val remarks: String="",
    val appointmentDate: String,
    val createdAt: Long = System.currentTimeMillis(),
    val modifiedAt: Long = System.currentTimeMillis(),
    val createdBy: String = "ADMIN",
    val modifiedBy: String = "",
    val gender:Int=0
)