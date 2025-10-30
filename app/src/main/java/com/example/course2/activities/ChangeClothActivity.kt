package com.example.course2.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Toast
import com.example.course2.R
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.ActivityAddClothBinding
import com.example.course2.databinding.ActivityChangeClothBinding
import com.example.course2.models.Cloth
import com.example.course2.models.Item
import kotlin.concurrent.thread

class ChangeClothActivity : AppCompatActivity() {

    lateinit var binding: ActivityChangeClothBinding
    lateinit var listOfClothes: List<Cloth>
    private var indexImage = 0
    lateinit var cloth:Cloth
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
        binding = ActivityChangeClothBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.imageView.setImageResource(R.drawable.cloth1)
        cloth = intent.getSerializableExtra(resources.getString(R.string.key_for_cloth)) as Cloth
        binding.apply {
            edAmount.hint = cloth.amount.toString()
            edDescription.hint = cloth.information
            edTitle.hint = cloth.title
            edPrice.hint = cloth.price.toString()
            edSize.hint = cloth.size.toString()
            imageView.setImageResource(cloth.imageId)
        }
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

        binding.bDeleteItem.setOnClickListener {
            thread {
                db.getDao().deleteClothById(cloth.id)
                finish()
            }
        }

        binding.bAddItem.setOnClickListener {

            if (!isFieldEmpty()) {

                    val newcloth = Cloth(
                        cloth.id,
                        binding.edTitle.text.toString(),
                        binding.edDescription.text.toString(),
                        itemImageIdList[indexImage],
                        binding.edSize.text.toString().toInt(),
                        binding.edPrice.text.toString().toDouble(),
                        binding.edAmount.text.toString().toInt(),
                        binding.atv.text.toString()

                    )
                    thread {
                        db.getDao().deleteClothById(cloth.id)
                        db.getDao().insertCloth(newcloth)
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
            warning(edSize)
            return warning(edTitle)||warning(edDescription)||warning(edPrice)||warning(edAmount)||warning(edSize)
        }
    }

    private fun warning(edit: EditText): Boolean {
        if (edit.text.isNullOrEmpty()) edit.error = resources.getString(R.string.warning_for_ed)
        return edit.text.isNullOrEmpty()
    }
}