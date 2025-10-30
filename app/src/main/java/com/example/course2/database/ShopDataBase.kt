package com.example.course2.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.course2.models.Admin
import com.example.course2.models.Cloth
import com.example.course2.models.Item
import com.example.course2.models.Payment
import com.example.course2.models.Shop
import com.example.course2.models.Worker

@Database(
    entities = [
        Worker::class,
        Admin::class,
        Item::class,
        Cloth::class,
        Shop::class,
        Payment::class
               ],
    version = 1
)
abstract class ShopDataBase:RoomDatabase() {
    abstract fun getDao(): Dao

    companion object {
        fun getDataBase(context: Context): ShopDataBase {
            return Room.databaseBuilder(
                context.applicationContext,
                ShopDataBase::class.java,
                "shop_db4"
            ).build()
        }
    }
}
