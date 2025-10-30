package com.example.course2.activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.course2.R
import com.example.course2.adapters.ClothAdapter
import com.example.course2.adapters.ItemAdapter
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.ActivityShowClothesChangeBinding
import com.example.course2.databinding.ActivityShowItemsChangeBinding
import com.example.course2.models.Cloth
import com.example.course2.models.Item
import java.io.Serializable
import kotlin.concurrent.thread

class ShowClothesChangeActivity : AppCompatActivity() , ClothAdapter.Listener {

    lateinit var conditions: Array<String>
    lateinit var binding: ActivityShowClothesChangeBinding
    val adapter = ClothAdapter(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShowClothesChangeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        conditions = resources.getStringArray(R.array.conditions_cloth)
        val arrayAdapter = ArrayAdapter(this, R.layout.dropdown_item, conditions)
        binding.atv.setAdapter(arrayAdapter)
    }

    override fun onResume() {
        super.onResume()
        binding.rcView.adapter = adapter
        binding.rcView.layoutManager = LinearLayoutManager(this)
        val db = ShopDataBase.getDataBase(this)
        lateinit var listOfClothes: List<Cloth>
        thread {
            listOfClothes = db.getDao().getListOfClothes()
        }
        binding.bSearch.setOnClickListener{
            adapter.clear()
            if (makeSearchCorrect(binding.edSearch.text.toString()) == null)
                Toast.makeText(
                    this@ShowClothesChangeActivity,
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
        startActivity(Intent(this,ChangeItemActivity::class.java).apply{
            putExtra(resources.getString(R.string.key_for_cloth),cloth as Serializable)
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