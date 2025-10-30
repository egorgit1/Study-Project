package com.example.course2.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.EditText
import android.widget.Toast
import com.example.course2.R
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.ActivityChangeShopBinding
import com.example.course2.models.Shop
import kotlin.concurrent.thread

class ChangeShopActivity : AppCompatActivity() {

    lateinit var binding : ActivityChangeShopBinding
    lateinit var listOfShops: List<Shop>
    lateinit var shop: Shop

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChangeShopBinding.inflate(layoutInflater)
        setContentView(binding.root)
        shop = intent.getSerializableExtra(resources.getString(R.string.key_for_shop)) as Shop
        binding.apply {
            val words = shop.shopAddress.split(",")
            val street = words[0]
            val streetNumber = words[1].trim()
            edStreet.hint = street
            edStreetNumber.hint = streetNumber
        }
    }

    override fun onResume() {
        super.onResume()
        val db = ShopDataBase.getDataBase(this)
        thread{
            listOfShops = db.getDao().getListOfShops()
        }
        binding.bDelete.setOnClickListener {
            thread {
                db.getDao().deleteShopByAddress(shop.shopAddress)
                finish()
            }
        }
        
        binding.bChangeShop.setOnClickListener {
            if (!isFieldEmpty()) {
                val address = binding.edStreet.text.toString().trim() + ", " + binding.edStreetNumber.text.toString().trim()
                if (!isAddressUnique(listOfShops, address) || makeAddressCorrect(address) == null)
                    Toast.makeText(
                        this@ChangeShopActivity,
                        resources.getString(R.string.warning_for_address),
                        Toast.LENGTH_SHORT
                    ).show()
                else {
                    val newshop = Shop(
                        makeAddressCorrect(address)!!.trim(),
                        getString(R.string.shop_information)
                    )
                    thread {
                        db.getDao().deleteShopByAddress(shop.shopAddress)
                        db.getDao().insertShop(newshop)
                    }
                    finish()
                }
            }
        }
    }

    private fun isAddressUnique(listOfShops: List<Shop>, shopAddress:String):Boolean{
        var argument = true
        listOfShops.forEach{
            if(it.shopAddress.lowercase() == shopAddress.lowercase())
                argument = false
        }
        return argument
    }

    private fun makeAddressCorrect(message:String):String?{
        val words = message.trim().split(" ")
        val newmessage = words.joinToString(" "){ word->
            word.replaceFirstChar { char->
                char.uppercase()
            }.trim()
        }
        return if (newmessage.length < 5)
            null
        else
            newmessage
    }

    private fun isFieldEmpty(): Boolean{
        binding.apply {
            warning(edStreet)
            warning(edStreetNumber)
            return warning(edStreet)||warning(edStreetNumber)
        }
    }
    private fun warning(edit: EditText):Boolean{
        if(edit.text.isNullOrEmpty()) edit.error = resources.getString(R.string.warning_for_ed)
        return edit.text.isNullOrEmpty()
    }
}