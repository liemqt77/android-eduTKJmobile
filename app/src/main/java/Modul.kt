package com.example.edutkjmobile

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "modul")
data class Modul(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val kelas: String,
    val judul: String,
    val isi: String
)