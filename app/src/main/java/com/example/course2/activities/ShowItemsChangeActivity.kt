package com.example.course2.activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.course2.R
import com.example.course2.adapters.ItemAdapter
import com.example.course2.adapters.ShopAdapter
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.ActivityShowItemsChangeBinding
import com.example.course2.databinding.ActivityShowShopsChangeBinding
import com.example.course2.models.Item
import com.example.course2.models.Shop
import java.io.Serializable
import kotlin.concurrent.thread

class ShowItemsChangeActivity : AppCompatActivity() , ItemAdapter.Listener {

    lateinit var conditions: Array<String>
    lateinit var binding: ActivityShowItemsChangeBinding
    val adapter = ItemAdapter(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShowItemsChangeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        conditions = resources.getStringArray(R.array.conditions_product)
        val arrayAdapter = ArrayAdapter(this, R.layout.dropdown_item, conditions)
        binding.atv.setAdapter(arrayAdapter)
    }

    override fun onResume() {
        super.onResume()
        binding.rcView.adapter = adapter
        binding.rcView.layoutManager = LinearLayoutManager(this)
        val db = ShopDataBase.getDataBase(this)
        lateinit var listOfItems: List<Item>
        thread {
            listOfItems = db.getDao().getListOfItems()
        }
        binding.bSearch.setOnClickListener{
            adapter.clear()
            if (makeSearchCorrect(binding.edSearch.text.toString()) == null)
                Toast.makeText(
                    this@ShowItemsChangeActivity,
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
        startActivity(Intent(this,ChangeItemActivity::class.java).apply{
            putExtra(resources.getString(R.string.key_for_item),item as Serializable)
        })
    }

    private fun makeSearchCorrect(message: String): String? {
        val newmessage = message.trim().replace(" ", "")
        return if (newmessage.length < 2)
            null
        else
            newmessage
    }
}