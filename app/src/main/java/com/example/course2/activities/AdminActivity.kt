package com.example.course2.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.course2.R
import com.example.course2.databinding.ActivityAdminBinding
import com.example.course2.fragments.ItemAdminFragment
import com.example.course2.fragments.PaymentAdminFragment
import com.example.course2.fragments.WorkerAdminFragment

class AdminActivity : AppCompatActivity() {

    lateinit var binding :ActivityAdminBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    override fun onResume() {
        super.onResume()
        supportFragmentManager
            .beginTransaction()
            .replace(R.id.placeHolder, ItemAdminFragment.newInstance())
            .commit()
        val list = listOf(1,2)
        applicationContext.deleteDatabase("shop_db")
        list.forEach {
            applicationContext.deleteDatabase("shop_db${it}")
        }


        binding.bnView.setOnItemSelectedListener {
            when(it.itemId){
                R.id.items -> {

                    supportFragmentManager
                        .beginTransaction()
                        .replace(R.id.placeHolder, ItemAdminFragment.newInstance())
                        .commit()
                }
                R.id.workers -> {

                    supportFragmentManager
                        .beginTransaction()
                        .replace(R.id.placeHolder, WorkerAdminFragment.newInstance())
                        .commit()
                }
                R.id.shops -> {

                    supportFragmentManager
                        .beginTransaction()
                        .replace(R.id.placeHolder, PaymentAdminFragment.newInstance())
                        .commit()
                }
            }
            true
        }
    }
}