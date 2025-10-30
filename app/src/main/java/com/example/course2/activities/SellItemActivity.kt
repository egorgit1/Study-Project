package com.example.course2.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.course2.R
import com.example.course2.adapters.ItemAdapter
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.ActivitySellItemBinding
import com.example.course2.databinding.ActivityShowItemsBinding
import com.example.course2.models.Cloth
import com.example.course2.models.Item
import com.example.course2.models.Payment
import java.util.Calendar
import kotlin.concurrent.thread

class SellItemActivity : AppCompatActivity(), ItemAdapter.Listener {

    lateinit var conditions: Array<String>
    lateinit var binding: ActivitySellItemBinding
    lateinit var db:ShopDataBase
    val adapter = ItemAdapter(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySellItemBinding.inflate(layoutInflater)
        setContentView(binding.root)
        conditions = resources.getStringArray(R.array.conditions_product)
        val arrayAdapter = ArrayAdapter(this, R.layout.dropdown_item, conditions)
        binding.atv.setAdapter(arrayAdapter)
    }

    override fun onResume() {
        super.onResume()
        binding.rcView.adapter = adapter
        binding.rcView.layoutManager = LinearLayoutManager(this)
        val shopAddress = intent.getStringExtra(resources.getString(R.string.key_for_shop))
        db = ShopDataBase.getDataBase(this)
        lateinit var listOfItems: List<Item>
        thread {
            listOfItems = db.getDao().getListOfItemsFromShop(shopAddress!!)
        }
        binding.bSearch.setOnClickListener{
            adapter.clear()
            if (makeSearchCorrect(binding.edSearch.text.toString()) == null)
                Toast.makeText(
                    this@SellItemActivity,
                    resources.getString(R.string.warning_for_search),
                    Toast.LENGTH_SHORT
                ).show()
            else {
                when(binding.atv.text.toString()){
                    conditions[0] ->{
                        listOfItems.forEach {
                            if(binding.edSearch.text.toString().lowercase() in it.title.lowercase())
                                adapter.addItem(it)
                        }
                    }

                    conditions[1] ->{
                        listOfItems.forEach {
                            if(binding.edSearch.text.toString().lowercase() in it.id.toString().lowercase())
                                adapter.addItem(it)
                        }
                    }

                    conditions[2] ->{
                        listOfItems.forEach {
                            if(binding.edSearch.text.toString().toDouble() > it.price)
                                adapter.addItem(it)
                        }
                    }
                }
            }
        }

    }

    override fun onClick(item: Item) {
        if(item.amount == 1)
            thread {
                db.getDao().insertPayment(Payment(0,item.id, Calendar.getInstance().getTime().toString(),item.shopAddress))
                db.getDao().deleteItemById(item.id)
            }
        else
            thread {
                db.getDao().insertPayment(Payment(0,item.id, Calendar.getInstance().getTime().toString(),item.shopAddress))
                db.getDao().deleteItemById(item.id)
                db.getDao().insertItem(Item(item.id,item.title,item.imageId,item.information,item.price, item.amount - 1, item.shopAddress))
            }
        finish()
    }

    private fun makeSearchCorrect(message: String): String? {
        val newmessage = message.trim().replace(" ", "")
        return if (newmessage.length < 2)
            null
        else
            newmessage
    }
}