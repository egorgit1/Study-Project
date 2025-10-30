package com.example.course2.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity("shop")
data class Shop(
    @PrimaryKey
    val shopAddress:String,
    @ColumnInfo("information")
    val shopInformation:String
):Serializable
