package com.example.myapplication.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.myapplication.data.local.dao.CategoryDao
import com.example.myapplication.data.local.dao.UserDao
import com.example.myapplication.data.local.dao.VisitorDao
import com.example.myapplication.data.local.entity.CategoryEntity
import com.example.myapplication.data.local.entity.UserEntity
import com.example.myapplication.data.local.entity.VisitorEntity
import java.util.concurrent.Executors

@Database(version = 1, exportSchema = false,
    entities = [UserEntity::class, VisitorEntity::class, CategoryEntity::class])
abstract class AppDatabase: RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun categoryDao(): CategoryDao
    abstract  fun visitorDao(): VisitorDao

    companion object{
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {

            return INSTANCE ?: synchronized(this) {

                val db = Room.databaseBuilder(
                    context,
                    AppDatabase::class.java,
                    "vmms_db"
                )
                    .addCallback(object : Callback() {

                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)

                            Executors.newSingleThreadExecutor().execute {
                                INSTANCE?.let {
                                    preloadData(it)
                                }
                            }
                        }
                    })
                    .allowMainThreadQueries()
                    .build()

                INSTANCE = db
                db
            }


        }

        fun preloadData(db: AppDatabase)
        {
            // 👤 Users
            db.userDao().insertAll(
                listOf(
                    UserEntity("Admin", "ADMIN", "ADMIN"),
                    UserEntity("VMMSADMIN", "SA", "APPROVER"),
                    UserEntity("APPROVER1", "SA", "APPROVER"),
                    UserEntity("APPROVER2", "SA", "APPROVER"),
                    UserEntity("APPROVER3", "SA", "APPROVER")
                )
            )
            // 📂 Categories
            db.categoryDao().insertAll(
                listOf(
                    CategoryEntity(name = "Client"),
                    CategoryEntity(name = "Student"),
                    CategoryEntity(name = "Vendor"),
                    CategoryEntity(name = "Guest")
                )
            )
        }
    }
}