package com.aline.memorylane

import androidx.compose.runtime.mutableStateListOf
import android.content.Context
import com.aline.memorylane.data.MemoryDatabase

object SampleMemories {
    // Observable list used by Compose, initially containing sample memories
    // Saved memories are loaded from the Room database when the app starts
    val memories = mutableStateListOf(
        Memory(
            id = 1,
            title = "First Coffee Together",
            description = "Our first coffee together after a long walk around the city.",
            date = "January 2025",
            category = "Together",
            latitude = 51.8985,
            longitude = -8.4756
        ),

        Memory(
            id = 2,
            title = "Malta",
            description = "A special trip and one of our favourite adventures.",
            date = "September 2026",
            category = "Adventure"
        ),

        Memory(
            id = 3,
            title = "Mobile Development Project",
            description = "Started developing the Memory Lane Android application.",
            date = "November 2026",
            category = "Milestone"
        )
    )
    // Load memories from the Room database
    suspend fun loadFromDatabase(context: Context) {
        val dao = MemoryDatabase.getInstance(context).memoryDao()

        // Add sample memories only on the first launch
        val preferences = context.getSharedPreferences(
            "memory_lane",
            Context.MODE_PRIVATE
        )

        if (!preferences.getBoolean("samples_added", false)) {
            if (dao.getAllMemories().isEmpty()) {
                memories.forEach { memory ->
                    dao.insertMemory(memory)
                }
            }

            preferences.edit()
                .putBoolean("samples_added", true)
                .apply()
        }

        // Replace the temporary list with the saved data
        val savedMemories = dao.getAllMemories()

        memories.clear()
        memories.addAll(savedMemories)
    }
}