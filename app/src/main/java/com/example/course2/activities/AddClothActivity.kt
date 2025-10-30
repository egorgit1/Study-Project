package com.example.course2.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Toast
import com.example.course2.R
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.ActivityAddClothBinding
import com.example.course2.databinding.ActivityAddItemBinding
import com.example.course2.models.Cloth
import com.example.course2.models.Item
import kotlin.concurrent.thread

class AddClothActivity : AppCompatActivity() {

    lateinit var binding: ActivityAddClothBinding
    lateinit var listOfClothes: List<Cloth>
    private var indexImage = 0
    private var imageId = R.drawable.cloth1
    val itemImageIdList = listOf(
        R.drawable.cloth1,
        R.drawable.cloth2,
        R.drawable.cloth3,
        R.drawable.cloth4,
        R.drawable.cloth5
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddClothBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.imageView.setImageResource(R.drawable.cloth1)
    }

    override fun onResume() {
        super.onResume()
        val db = ShopDataBase.getDataBase(this)
        thread {
            listOfClothes = db.getDao().getListOfClothes()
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
                        listOfClothes,
                        binding.edId.text.toString().toInt()
                    ) || makeIdCorrect(binding.edId.text.toString()) == null
                )
                    Toast.makeText(
                        this@AddClothActivity,
                        resources.getString(R.string.warning_for_id),
                        Toast.LENGTH_SHORT
                    ).show()
                else {
                    val cloth = Cloth(
                        binding.edId.text.toString().toInt(),
                        binding.edTitle.text.toString(),
                        binding.edDescription.text.toString(),
                        itemImageIdList[indexImage],
                        binding.edSize.text.toString().toInt(),
                        binding.edPrice.text.toString().toDouble(),
                        binding.edAmount.text.toString().toInt(),
                        binding.atv.text.toString()

                    )
                    thread {
                        db.getDao().insertCloth(cloth)
                    }
                    finish()
                }
            }
        }
    }

    private fun isIdUnique(listOfClothes: List<Cloth>, id: Int): Boolean {
        var argument = true
        listOfClothes.forEach {
            if (it.id == id)
                argument = false
        }
        return argument
    }

    private fun makeIdCorrect(message: String): String? {
        val words = message.trim().split(" ")
        val newmessage = words.joinToString(" ") { word ->
            word.replaceFirstChar { char ->
                char.uppercase()
            }.trim()
        }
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
            warning(edSize)
            return warning(edTitle)||warning(edId)||warning(edDescription)||warning(edPrice)||warning(edAmount)||warning(edSize)
        }
    }

    private fun warning(edit: EditText): Boolean {
        if (edit.text.isNullOrEmpty()) edit.error = resources.getString(R.string.warning_for_ed)
        return edit.text.isNullOrEmpty()
    }
}