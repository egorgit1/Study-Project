package com.example.course2.activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Toast
import com.example.course2.R
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.ActivityAddWorkerBinding
import com.example.course2.databinding.ActivityChangeWorkerBinding
import com.example.course2.models.Admin
import com.example.course2.models.Item
import com.example.course2.models.Worker
import kotlin.concurrent.thread

class ChangeWorkerActivity : AppCompatActivity(){
    lateinit var binding: ActivityChangeWorkerBinding
    lateinit var worker:Worker

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChangeWorkerBinding.inflate(layoutInflater)
        setContentView(binding.root)
        worker = intent.getSerializableExtra(resources.getString(R.string.key_for_worker)) as Worker
        binding.apply {
            edPassword.hint = worker.password
            edSurname.hint = worker.surname
            edName.hint = worker.name
            edPatronymic.hint = worker.patronymic
            atv.setText(worker.shopAddress)
        }
    }

    override fun onResume() {
        super.onResume()
        val listOfAddresses = resources.getStringArray(R.array.shops)
        val arrayAdapter = ArrayAdapter(this,R.layout.dropdown_item,listOfAddresses)
        binding.atv.setAdapter(arrayAdapter)
        val db = ShopDataBase.getDataBase(this)

        binding.bDeleteWorker.setOnClickListener {
            thread {
                db.getDao().deleteWorkerByPassportId(worker.passportId)
                finish()
            }
        }

        binding.bChangeWorker.setOnClickListener {
            if (!isFieldEmpty()) {
                val newworker = Worker(
                    worker.passportId,
                    binding.edPassword.text.toString(),
                    binding.edSurname.text.toString(),
                    binding.edName.text.toString(),
                    binding.edPatronymic.text.toString(),
                    binding.atv.text.toString()
                )
                thread {
                    db.getDao().deleteWorkerByPassportId(worker.passportId)
                    db.getDao().insertWorker(newworker)
                }
                finish()
            }
        }

    }

    private fun isFieldEmpty(): Boolean{
        binding.apply {
            warning(edSurname)
            warning(edName)
            warning(edPatronymic)
            warning(edPassword)
            return warning(edSurname)||warning(edName)||warning(edPatronymic)||warning(edPassword)
        }
    }
    private fun warning(edit: EditText):Boolean{
        if(edit.text.isNullOrEmpty()) edit.error = resources.getString(R.string.warning_for_ed)
        return edit.text.isNullOrEmpty()
    }
}