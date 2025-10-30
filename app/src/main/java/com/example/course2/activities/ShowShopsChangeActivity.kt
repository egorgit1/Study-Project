package com.example.course2.activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.course2.R
import com.example.course2.adapters.ShopAdapter
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.ActivityShowShopsChangeBinding
import com.example.course2.models.Shop
import kotlinx.coroutines.delay
import java.io.Serializable
import java.util.Calendar
import kotlin.concurrent.thread

class ShowShopsChangeActivity : AppCompatActivity(), ShopAdapter.Listener {

    lateinit var binding: ActivityShowShopsChangeBinding
    lateinit var listOfShops: List<Shop>
    val adapter = ShopAdapter(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShowShopsChangeBinding.inflate(layoutInflater)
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
                    this@ShowShopsChangeActivity,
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
        startActivity(Intent(this,ChangeShopActivity::class.java).apply{
            putExtra(resources.getString(R.string.key_for_shop),shop as Serializable)
        })
    }

    private fun makeSearchCorrect(message: String): String? {
        val newmessage = message.trim()
        return if (newmessage.length < 2)
            null
        else
            newmessage
    }
}