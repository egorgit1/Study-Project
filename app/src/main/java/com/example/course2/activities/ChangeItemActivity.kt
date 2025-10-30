package com.example.course2.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Toast
import com.example.course2.R
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.ActivityAddItemBinding
import com.example.course2.databinding.ActivityChangeItemBinding
import com.example.course2.models.Item
import com.example.course2.models.Shop
import kotlin.concurrent.thread

class ChangeItemActivity : AppCompatActivity() {

    lateinit var binding: ActivityChangeItemBinding
    lateinit var listOfItems: List<Item>
    lateinit var item:Item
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
        binding = ActivityChangeItemBinding.inflate(layoutInflater)
        setContentView(binding.root)
        item = intent.getSerializableExtra(resources.getString(R.string.key_for_item)) as Item
        binding.apply {
            edAmount.hint = item.amount.toString()
            edDescription.hint = item.information
            edTitle.hint = item.title
            edPrice.hint = item.price.toString()
            imageView.setImageResource(item.imageId)
        }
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

        binding.bDeleteItem.setOnClickListener {
            thread {
                db.getDao().deleteItemById(item.id)
                finish()
            }
        }

        binding.bAddItem.setOnClickListener {

            if (!isFieldEmpty()) {
                    val newitem = Item(
                        item.id,
                        binding.edTitle.text.toString(),
                        itemImageIdList[indexImage],
                        binding.edDescription.text.toString(),
                        binding.edPrice.text.toString().toDouble(),
                        binding.edAmount.text.toString().toInt(),
                        binding.atv.text.toString()

                    )
                    thread {
                        db.getDao().deleteItemById(item.id)
                        db.getDao().insertItem(newitem)
                    }
                    finish()
                }
            }
        }

    private fun isFieldEmpty(): Boolean {
        binding.apply {
            warning(edTitle)
            warning(edDescription)
            warning(edPrice)
            warning(edAmount)
            return warning(edTitle)||warning(edDescription)||warning(edPrice)||warning(edAmount)
        }
    }

    private fun warning(edit: EditText): Boolean {
        if (edit.text.isNullOrEmpty()) edit.error = resources.getString(R.string.warning_for_ed)
        return edit.text.isNullOrEmpty()
    }
}