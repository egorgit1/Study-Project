package com.example.course2.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity("worker")
data class Worker(
    @PrimaryKey
    val passportId:String,
    @ColumnInfo("password")
    val password:String,
    @ColumnInfo("surname")
    val surname:String,
    @ColumnInfo("name")
    val name:String,
    @ColumnInfo("patronymic")
    val patronymic:String,
    @ColumnInfo("shop_address")
    val shopAddress:String
):Serializable
