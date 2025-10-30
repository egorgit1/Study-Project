package com.example.course2.activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.course2.R
import com.example.course2.databinding.ActivityWorkerBinding

class WorkerActivity : AppCompatActivity() {

    lateinit var binding:ActivityWorkerBinding
    lateinit var shopAddress:String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWorkerBinding.inflate(layoutInflater)
        setContentView(binding.root)
        shopAddress = intent.getStringExtra(resources.getString(R.string.key_for_shop))!!
    }

    override fun onResume() {
        super.onResume()
        binding.bSellCloth.setOnClickListener {
            startActivity(Intent(this,SellClothActivity::class.java).apply {
                putExtra(resources.getString(R.string.key_for_shop), shopAddress)
            })
        }

        binding.bSellItem.setOnClickListener {
            startActivity(Intent(this,SellItemActivity::class.java).apply {
                putExtra(resources.getString(R.string.key_for_shop), shopAddress)
            })
        }
    }
}