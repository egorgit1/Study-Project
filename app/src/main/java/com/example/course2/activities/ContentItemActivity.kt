package com.example.course2.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.course2.R
import com.example.course2.databinding.ActivityContentClothBinding
import com.example.course2.databinding.ActivityContentItemBinding
import com.example.course2.models.Cloth
import com.example.course2.models.Item

class ContentItemActivity : AppCompatActivity() {

    lateinit var binding: ActivityContentItemBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityContentItemBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    override fun onResume() {
        super.onResume()
        val cloth = intent.getSerializableExtra(resources.getString(R.string.key_for_item)) as Item
        binding.apply {
            imageView.setImageResource(cloth.imageId)
            var text = "Идентификатор:\n${cloth.id}"
            tvId.text =text
            text = "Название:\n${cloth.title}"
            tvTitle.text =text
            text = "Информация:\n${cloth.information}"
            tvInfo.text =text
            text = "Цена:\n${cloth.price}"
            tvPrice.text =text
            text = "Количество:\n${cloth.amount}"
            tvAmount.text =text
            text = "Находится в магазине по адресу:\n${cloth.shopAddress}"
            tvAddress.text =text
        }
    }
}