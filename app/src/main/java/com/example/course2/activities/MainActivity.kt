package com.example.course2.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import com.example.course2.R
import com.example.course2.databinding.ActivityMainBinding
import com.example.course2.fragments.ClothFragment
import com.example.course2.fragments.ItemFragment
import com.example.course2.fragments.PaymentAdminFragment
import com.example.course2.fragments.ShopFragment

class MainActivity : AppCompatActivity() {
    lateinit var binding:ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

    }

    override fun onResume() {
        super.onResume()
        supportFragmentManager
            .beginTransaction()
            .replace(R.id.placeHolder, ItemFragment.newInstance())
            .commit()
        binding.bnView.setOnItemSelectedListener {
            when(it.itemId){
                R.id.items -> {

                    supportFragmentManager
                        .beginTransaction()
                        .replace(R.id.placeHolder, ItemFragment.newInstance())
                        .commit()
                }
                R.id.clothes -> {

                    supportFragmentManager
                        .beginTransaction()
                        .replace(R.id.placeHolder, ClothFragment.newInstance())
                        .commit()
                }
                R.id.shop -> {

                    supportFragmentManager
                        .beginTransaction()
                        .replace(R.id.placeHolder, ShopFragment.newInstance())
                        .commit()
                }
            }
            true
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.actionbar_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when(item.itemId){
            android.R.id.home -> {

            }
            R.id.search_badge -> {
                
            }
        }
        return true
    }
}