package com.example.course2.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("payment")
data class Payment(
    @PrimaryKey(autoGenerate = true)
    val id:Int,
    @ColumnInfo("product_id")
    val productId:Int,
    @ColumnInfo("time")
    val time:String,
    @ColumnInfo("shop_address")
    val shopAddress:String
)
