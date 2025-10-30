package com.example.course2.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity("item")
data class Item(
    @PrimaryKey
    val id:Int,
    @ColumnInfo("title")
    val title:String,
    @ColumnInfo("image_id")
    val imageId:Int,
    @ColumnInfo("information")
    val information:String,
    @ColumnInfo("price")
    val price:Double,
    @ColumnInfo("amount")
    val amount:Int,
    @ColumnInfo("shop_address")
    val shopAddress:String
):Serializable
