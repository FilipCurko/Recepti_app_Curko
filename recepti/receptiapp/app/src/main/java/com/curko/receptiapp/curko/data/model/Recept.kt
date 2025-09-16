package com.curko.receptiapp.curko.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "recepti")
data class Recept(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val naziv: String,
    val autor: String,
    val kuhinja: Kuhinja,
    val datumKreiranja: Date,
    val slikaUri: String? // Nullable if image is optional
)