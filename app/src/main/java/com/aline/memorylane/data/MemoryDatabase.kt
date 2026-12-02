package com.aline.memorylane.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.aline.memorylane.Memory

// Room database for storing memories
@Database(
    entities = [Memory::class],
    version = 1,
    exportSchema = false
)
abstract class MemoryDatabase : RoomDatabase() {

    // Access to memory database operations
    abstract fun memoryDao(): MemoryDao

    companion object {

        @Volatile
        private var INSTANCE: MemoryDatabase? = null

        // Create the database once and reuse it
        fun getInstance(context: Context): MemoryDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MemoryDatabase::class.java,
                    "memory_lane_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}
