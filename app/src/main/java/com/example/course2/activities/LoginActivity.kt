package com.example.course2.activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.EditText
import android.widget.Toast
import com.example.course2.R
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.ActivityLoginBinding
import com.example.course2.models.Admin
import com.example.course2.models.Worker
import kotlinx.coroutines.runBlocking
import kotlin.concurrent.thread

class LoginActivity : AppCompatActivity() {

    lateinit var binding :ActivityLoginBinding
    lateinit var admin:Admin
    lateinit var list: List<Worker>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    override fun onResume() {
        super.onResume()
        val db = ShopDataBase.getDataBase(this)
        //admin = Admin("КК11", "gosha", "Ермаков", "Егор", "Михайлович")
        thread {
            //db.getDao().insertAdmin(admin)
            admin = db.getDao().getAdmin()
            list = db.getDao().getListOfWorkers()
        }
        binding.bUser.setOnClickListener {
            startActivity(Intent(this,MainActivity::class.java))
        }
        binding.bLogin.setOnClickListener {
            if (!isFieldEmpty()) {
                if (isDataMatchedAdmin(
                        admin,
                        binding.edPassport.text.toString().trim(),
                        binding.edPassword.text.toString().trim()
                    )
                )
                    startActivity(Intent(this@LoginActivity, AdminActivity::class.java))
                else if (isDataMatchedWorker(
                        list,
                        binding.edPassport.text.toString(),
                        binding.edPassword.text.toString()
                    )
                )
                    list.forEach{
                        if(it.passportId == binding.edPassport.text.toString() && it.password == binding.edPassword.text.toString())
                            startActivity(Intent(this,WorkerActivity::class.java).apply {
                                putExtra(resources.getString(R.string.key_for_shop), it.shopAddress)
                            })
                    }
                else
                    Toast.makeText(this, R.string.warning_for_login, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun isDataMatchedAdmin(admin: Admin, login:String, password:String): Boolean {
        return admin.passportId == login && admin.password == password
    }

    private fun isDataMatchedWorker(list: List<Worker>, login:String, password:String): Boolean {
        var isMatched = false
        list.forEach(){
            if(it.passportId == login.trim() && it.password == password.trim())
                isMatched = true
        }
        return isMatched
    }

    private fun isFieldEmpty(): Boolean{
        binding.apply {
            warning(edPassport)
            warning(edPassword)
            return warning(edPassport)||warning(edPassword)
        }
    }
    private fun warning(edit: EditText):Boolean{
        if(edit.text.isNullOrEmpty()) edit.error = resources.getString(R.string.warning_for_ed)
        return edit.text.isNullOrEmpty()
    }
}