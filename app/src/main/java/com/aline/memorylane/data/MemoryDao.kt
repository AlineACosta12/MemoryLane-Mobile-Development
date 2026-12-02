package com.aline.memorylane.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import com.aline.memorylane.Memory

// Operations used to access the memories database
@Dao
interface MemoryDao {

    // Get all saved memories
    @Query("SELECT * FROM memories ORDER BY id ASC")
    suspend fun getAllMemories(): List<Memory>

    // Add a new memory
    @Insert
    suspend fun insertMemory(memory: Memory)

    // Update an existing memory
    @Update
    suspend fun updateMemory(memory: Memory)

    // Delete a memory
    @Delete
    suspend fun deleteMemory(memory: Memory)
}
