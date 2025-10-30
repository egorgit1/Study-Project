package com.example.course2.activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.course2.R
import com.example.course2.adapters.ShopAdapter
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.ActivityShowShopsBinding
import com.example.course2.databinding.ActivityShowShopsChangeBinding
import com.example.course2.models.Shop
import java.io.Serializable
import kotlin.concurrent.thread

class ShowShopsActivity : AppCompatActivity(), ShopAdapter.Listener {

    lateinit var binding: ActivityShowShopsBinding
    lateinit var listOfShops: List<Shop>
    val adapter = ShopAdapter(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShowShopsBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    override fun onResume() {
        super.onResume()
        binding.rcView.adapter = adapter
        binding.rcView.layoutManager = LinearLayoutManager(this)
        val db = ShopDataBase.getDataBase(this)
        thread {
            listOfShops = db.getDao().getListOfShops()
        }
        binding.bSearch.setOnClickListener {
            adapter.clear()
            if (binding.edSearch.text.toString().lowercase() == "все")
                adapter.addAllShops(listOfShops)
            else if (makeSearchCorrect(binding.edSearch.text.toString()) == null)
                Toast.makeText(
                    this@ShowShopsActivity,
                    resources.getString(R.string.warning_for_search),
                    Toast.LENGTH_SHORT
                ).show()
            else listOfShops.forEach {
                if (binding.edSearch.text.toString().lowercase() in it.shopAddress.lowercase())
                    adapter.addShop(it)
            }
        }
    }

    override fun onClick(shop: Shop) {
        Toast.makeText(
            this,
            shop.shopAddress,
            Toast.LENGTH_SHORT)
            .show()
    }

    private fun makeSearchCorrect(message: String): String? {
        val newmessage = message.trim()
        return if (newmessage.length < 2)
            null
        else
            newmessage
    }
}