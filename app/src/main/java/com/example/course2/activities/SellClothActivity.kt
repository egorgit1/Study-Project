package com.example.course2.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.course2.R
import com.example.course2.adapters.ClothAdapter
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.ActivitySellClothBinding
import com.example.course2.databinding.ActivityShowClothesBinding
import com.example.course2.models.Cloth
import com.example.course2.models.Payment
import java.util.Calendar
import kotlin.concurrent.thread

class SellClothActivity : AppCompatActivity()  , ClothAdapter.Listener {

    lateinit var conditions: Array<String>
    lateinit var binding: ActivitySellClothBinding
    lateinit var db :ShopDataBase
    val adapter = ClothAdapter(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySellClothBinding.inflate(layoutInflater)
        setContentView(binding.root)
        conditions = resources.getStringArray(R.array.conditions_product)
        conditions.plus(resources.getString(R.string.size))
        val arrayAdapter = ArrayAdapter(this, R.layout.dropdown_item, conditions)
        binding.atv.setAdapter(arrayAdapter)
    }

    override fun onResume() {
        super.onResume()
        val shopAddress = intent.getStringExtra(resources.getString(R.string.key_for_shop))
        binding.rcView.adapter = adapter
        binding.rcView.layoutManager = LinearLayoutManager(this)
        db = ShopDataBase.getDataBase(this)
        lateinit var listOfClothes: List<Cloth>
        thread {
            listOfClothes = db.getDao().getListOfClothesFromShop(shopAddress!!)
        }
        binding.bSearch.setOnClickListener{
            adapter.clear()
            if (makeSearchCorrect(binding.edSearch.text.toString()) == null)
                Toast.makeText(
                    this@SellClothActivity,
                    resources.getString(R.string.warning_for_search),
                    Toast.LENGTH_SHORT
                ).show()
            else {
                when(binding.atv.text.toString()){
                    conditions[0] ->{
                        listOfClothes.forEach {
                            if(binding.edSearch.text.toString().lowercase() in it.title.lowercase())
                                adapter.addCloth(it)
                        }
                    }

                    conditions[1] ->{
                        listOfClothes.forEach {
                            if(binding.edSearch.text.toString().lowercase() in it.id.toString().lowercase())
                                adapter.addCloth(it)
                        }
                    }

                    conditions[2] ->{
                        listOfClothes.forEach {
                            if(binding.edSearch.text.toString().toDouble() > it.price)
                                adapter.addCloth(it)
                        }
                    }

                    conditions[3] ->{
                        listOfClothes.forEach {
                            if(binding.edSearch.text.toString().toInt() == it.size)
                                adapter.addCloth(it)
                        }
                    }
                }
            }
        }

    }

    override fun onClick(cloth: Cloth) {
        if(cloth.amount == 1)
            thread {
                db.getDao().insertPayment(Payment(0,cloth.id, Calendar.getInstance().getTime().toString(),cloth.shopAddress))
                db.getDao().deleteClothById(cloth.id)
            }
        else
            thread {
                db.getDao().insertPayment(Payment(0,cloth.id, Calendar.getInstance().getTime().toString(),cloth.shopAddress))
                db.getDao().deleteClothById(cloth.id)
                db.getDao().insertCloth(Cloth(cloth.id,cloth.title,cloth.information,cloth.imageId,cloth.size,cloth.price, cloth.amount - 1, cloth.shopAddress))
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