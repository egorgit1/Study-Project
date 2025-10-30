package com.example.course2.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.course2.models.Admin
import com.example.course2.models.Cloth
import com.example.course2.models.Item
import com.example.course2.models.Payment
import com.example.course2.models.Shop
import com.example.course2.models.Worker

@Dao
interface Dao {
    @Insert
    fun insertWorker(worker: Worker)
    @Insert
    fun insertShop(shop: Shop)
    @Insert
    fun insertItem(item: Item)
    @Insert
    fun insertCloth(cloth: Cloth)
    @Insert
    fun insertAdmin(admin: Admin)
    @Insert
    fun insertPayment(payment: Payment)
    @Query("SELECT * FROM admin")
    fun getAdmin():Admin
    @Query("SELECT * FROM worker")
    fun getListOfWorkers(): List<Worker>
    @Query("SELECT * FROM worker WHERE shop_address = :shopAddress")
    fun getListOfWorkersFromShop(shopAddress: String): List<Worker>
    @Query("SELECT * FROM item")
    fun getListOfItems(): List<Item>
    @Query("SELECT * FROM item WHERE shop_address = :shopAddress")
    fun getListOfItemsFromShop(shopAddress: String): List<Item>
    @Query("SELECT * FROM cloth")
    fun getListOfClothes(): List<Cloth>
    @Query("SELECT * FROM payment")
    fun getListOfPayments(): List<Payment>
    @Query("SELECT * FROM cloth WHERE shop_address = :shopAddress")
    fun getListOfClothesFromShop(shopAddress: String): List<Cloth>
    @Query("SELECT * FROM shop")
    fun getListOfShops(): List<Shop>
    @Query("DELETE FROM worker WHERE passportId = :passportId")
    fun deleteWorkerByPassportId(passportId: String)
    @Query("DELETE FROM item WHERE id = :id")
    fun deleteItemById(id: Int)
    @Query("DELETE FROM cloth WHERE id = :id")
    fun deleteClothById(id: Int)
    @Query("DELETE FROM shop WHERE shopAddress = :shopAddress")
    fun deleteShopByAddress(shopAddress: String)
}
