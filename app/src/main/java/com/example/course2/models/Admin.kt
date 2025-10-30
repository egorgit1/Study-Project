package com.example.course2.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("admin")
data class Admin(
    @PrimaryKey
    val passportId:String,
    @ColumnInfo("password")
    val password: String,
    @ColumnInfo("surname")
    val surname:String,
    @ColumnInfo("name")
    val name:String,
    @ColumnInfo("patronymic")
    val patronymic:String
)
