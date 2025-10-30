package com.example.course2.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Toast
import com.example.course2.R
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.ActivityAddWorkerBinding
import com.example.course2.models.Admin
import com.example.course2.models.Worker
import kotlin.concurrent.thread

class AddWorkerActivity : AppCompatActivity(){
    lateinit var binding: ActivityAddWorkerBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddWorkerBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    override fun onResume() {
        super.onResume()
        val listOfAddresses = resources.getStringArray(R.array.shops)
        val arrayAdapter = ArrayAdapter(this,R.layout.dropdown_item,listOfAddresses)
        binding.atv.setAdapter(arrayAdapter)
        val db = ShopDataBase.getDataBase(this)
        lateinit var admin: Admin
        lateinit var listOfWorkers : List<Worker>
        thread {
            listOfWorkers = db.getDao().getListOfWorkers()
            admin = db.getDao().getAdmin()
        }


        binding.bAddWorker.setOnClickListener {
            if (!isPassportUnique(listOfWorkers,admin, binding.edPassport.text.toString())
                ||makePassportIdCorrect(binding.edPassport.text.toString())==null)
                Toast.makeText(
                    this@AddWorkerActivity,
                    resources.getString(R.string.warning_for_passport),
                    Toast.LENGTH_SHORT
                ).show()
            else if (!isFieldEmpty()) {
                val passportId = makePassportIdCorrect(binding.edPassport.text.toString())!!
                val worker = Worker(
                    passportId,
                    binding.edPassword.text.toString(),
                    binding.edSurname.text.toString(),
                    binding.edName.text.toString(),
                    binding.edPatronymic.text.toString(),
                    binding.atv.text.toString()
                )
                thread {
                    db.getDao().insertWorker(worker)
                }
                finish()
            }
        }

    }

    private fun isPassportUnique(listWorkers: List<Worker>, admin: Admin, passportId:String):Boolean{
        var argument = true
        listWorkers.forEach{
            if(it.passportId.lowercase() == passportId.lowercase())
                argument = false
        }
        if(admin.passportId.lowercase()==passportId.lowercase())
            argument = false
        return argument
    }

    private fun makePassportIdCorrect(message:String):String?{
        val newmessage = message.trim().replace(" ", "").uppercase()
        return if (newmessage.length != 4)
            null
        else
            newmessage.uppercase()
    }

    private fun isFieldEmpty(): Boolean{
        binding.apply {
            warning(edPassport)
            warning(edSurname)
            warning(edName)
            warning(edPatronymic)
            warning(edPassword)
            return warning(edSurname)||warning(edName)||warning(edPatronymic)||warning(edPassport)||warning(edPassword)
        }
    }
    private fun warning(edit: EditText):Boolean{
        if(edit.text.isNullOrEmpty()) edit.error = resources.getString(R.string.warning_for_ed)
        return edit.text.isNullOrEmpty()
    }
}