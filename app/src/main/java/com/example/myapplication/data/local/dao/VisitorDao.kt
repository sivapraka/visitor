package com.example.myapplication.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.myapplication.data.local.entity.VisitorEntity

@Dao
interface VisitorDao {

    @Insert
    fun insert(visitor: VisitorEntity)

    @Update
    fun update(visitor: VisitorEntity)

    @Query("SELECT MAX(id) FROM visitors")
    suspend fun getLastVisitorId(): Int?
    @Query("SELECT * FROM visitors")
    fun getAll(): List<VisitorEntity>

    @Query("SELECT * FROM visitors where approverId=:id ")
    fun approverDetails(id: String): List<VisitorEntity>

    @Query("UPDATE visitors SET status = :status , remarks=:remarks WHERE appointmentId = :id")
    fun updateStatus(id: String, status: String, remarks: String)
}