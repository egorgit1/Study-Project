package com.example.course2.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import com.example.course2.R
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.ActivityAddShopBinding
import com.example.course2.models.Shop
import kotlin.concurrent.thread

class AddShopActivity : AppCompatActivity() {

    lateinit var binding: ActivityAddShopBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddShopBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    override fun onResume() {
        super.onResume()
        val db = ShopDataBase.getDataBase(this)
        lateinit var listOfShops: List<Shop>
        thread {
            listOfShops = db.getDao().getListOfShops()
        }

        binding.bAddUser.setOnClickListener {

            if (!isFieldEmpty()) {
                val address = binding.edStreet.text.toString().trim() + ", " + binding.edStreetNumber.text.toString().trim()
                if (!isAddressUnique(listOfShops, address) || makeAddressCorrect(address) == null)
                    Toast.makeText(
                        this@AddShopActivity,
                        resources.getString(R.string.warning_for_address),
                        Toast.LENGTH_SHORT
                    ).show()
                else {
                    val shop = Shop(
                        makeAddressCorrect(address.trim())!!,
                        getString(R.string.shop_information)
                    )
                    thread {
                        db.getDao().insertShop(shop)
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
