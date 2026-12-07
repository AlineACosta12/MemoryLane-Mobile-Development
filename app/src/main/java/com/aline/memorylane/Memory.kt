package com.aline.memorylane

import androidx.room.Entity
import androidx.room.PrimaryKey

// Data class that holds all the information about one memory
@Entity(tableName = "memories")
data class Memory(

    // Unique number for each memory (0 by default)
    @PrimaryKey
    val id: Int = 0,

    // Title of the memory
    val title: String,

    // Short text describing the memory
    val description: String,

    // Date when the memory happened
    val date: String,

    // Category chosen by the user
    val category: String,

    // Saved GPS coordinates (nullable in the model, but required by the Add Memory form)
    val latitude: Double? = null,
    val longitude: Double? = null,

    // Stored rediscovery radius; You're Back Here currently uses a fixed 150 m threshold
    val rediscoveryRadius: Int = 500,

    // True if the user marked this memory as a favourite
    val isFavourite: Boolean = false,
    val photoUri: String? = null
)