package com.example.course2.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity("cloth")
data class Cloth(
    @PrimaryKey
    val id:Int,
    @ColumnInfo("title")
    val title:String,
    @ColumnInfo("information")
    val information:String,
    @ColumnInfo("image_id")
    val imageId:Int,
    @ColumnInfo("size")
    val size:Int,
    @ColumnInfo("price")
    val price:Double,
    @ColumnInfo("amount")
    val amount:Int,
    @ColumnInfo("shop_address")
    val shopAddress:String
):Serializable
