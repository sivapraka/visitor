package com.example.myapplication.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myapplication.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

    @Query("SELECT * FROM users WHERE userId = :userId AND password = :password")
    fun login(userId: String, password: String): UserEntity?

    @Query("SELECT * FROM users WHERE role = 'APPROVER'")
    fun getApprovers(): Flow<List<UserEntity>>

    @Query("SELECT * FROM users WHERE role = 'APPROVER' and userId=:id")
    fun getApproversList(id:Int): Flow<List<UserEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertAll(users: List<UserEntity>)
}