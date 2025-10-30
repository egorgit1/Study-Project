package com.example.course2.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Toast
import com.example.course2.R
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.ActivityAddItemBinding
import com.example.course2.databinding.ActivityAddShopBinding
import com.example.course2.models.Item
import com.example.course2.models.Shop
import kotlin.concurrent.thread

class AddItemActivity : AppCompatActivity() {

    lateinit var binding: ActivityAddItemBinding
    lateinit var listOfItems: List<Item>
    private var indexImage = 0
    private var imageId = R.drawable.rod1
    val itemImageIdList = listOf(
        R.drawable.rod1,
        R.drawable.rod2,
        R.drawable.rod3,
        R.drawable.rod4,
        R.drawable.rod5,
        R.drawable.knife1,
        R.drawable.knife2,
        R.drawable.knife3,
        R.drawable.knife4,
        R.drawable.knife5
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddItemBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.imageView.setImageResource(R.drawable.rod1)
    }

    override fun onResume() {
        super.onResume()
        val db = ShopDataBase.getDataBase(this)
        thread {
            listOfItems = db.getDao().getListOfItems()
        }
        val listOfAddresses = resources.getStringArray(R.array.shops)
        val arrayAdapter = ArrayAdapter(this,R.layout.dropdown_item,listOfAddresses)
        binding.atv.setAdapter(arrayAdapter)
        binding.bNextImage.setOnClickListener {
            indexImage++
            if(indexImage > itemImageIdList.size - 1) indexImage = 0
            imageId = itemImageIdList[indexImage]
            binding.imageView.setImageResource(imageId)
        }
        binding.bAddItem.setOnClickListener {

            if (!isFieldEmpty()) {
                if (!isIdUnique(
                        listOfItems,
                        binding.edId.text.toString().toInt()
                    ) || makeIdCorrect(binding.edId.text.toString()) == null
                )
                    Toast.makeText(
                        this@AddItemActivity,
                        resources.getString(R.string.warning_for_id),
                        Toast.LENGTH_SHORT
                    ).show()
                else {
                    val item = Item(
                        binding.edId.text.toString().toInt(),
                        binding.edTitle.text.toString(),
                        itemImageIdList[indexImage],
                        binding.edDescription.text.toString(),
                        binding.edPrice.text.toString().toDouble(),
                        binding.edAmount.text.toString().toInt(),
                        binding.atv.text.toString()

                    )


                    thread {
                        db.getDao().insertItem(item)
                    }


                    finish()
                }
            }
        }
    }

    private fun isIdUnique(listOfItems: List<Item>, id: Int): Boolean {
        var argument = true
        listOfItems.forEach {
            if (it.id == id)
                argument = false
        }
        return argument
    }

    private fun makeIdCorrect(message: String): String? {
        val newmessage = message.trim()
        return if (newmessage.length != 3)
            null
        else
            newmessage
    }

    private fun isFieldEmpty(): Boolean {
        binding.apply {
            warning(edTitle)
            warning(edId)
            warning(edDescription)
            warning(edPrice)
            warning(edAmount)
            return warning(edTitle)||warning(edId)||warning(edDescription)||warning(edPrice)||warning(edAmount)
        }
    }

    private fun warning(edit: EditText): Boolean {
        if (edit.text.isNullOrEmpty()) edit.error = resources.getString(R.string.warning_for_ed)
        return edit.text.isNullOrEmpty()
    }
}
