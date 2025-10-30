package com.example.course2.activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.course2.R
import com.example.course2.adapters.ItemAdapter
import com.example.course2.adapters.WorkerAdapter
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.ActivityShowItemsChangeBinding
import com.example.course2.databinding.ActivityShowWorkersChangeBinding
import com.example.course2.models.Item
import com.example.course2.models.Worker
import java.io.Serializable
import kotlin.concurrent.thread

class ShowWorkersChangeActivity : AppCompatActivity() , WorkerAdapter.Listener {

    lateinit var conditions: Array<String>
    lateinit var binding: ActivityShowWorkersChangeBinding
    val adapter = WorkerAdapter(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShowWorkersChangeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        conditions = resources.getStringArray(R.array.conditions)
        val arrayAdapter = ArrayAdapter(this, R.layout.dropdown_item, conditions)
        binding.atv.setAdapter(arrayAdapter)
    }

    override fun onResume() {
        super.onResume()
        binding.rcView.adapter = adapter
        binding.rcView.layoutManager = LinearLayoutManager(this)
        val db = ShopDataBase.getDataBase(this)
        lateinit var listOfWorkers: List<Worker>
        thread {
            listOfWorkers = db.getDao().getListOfWorkers()
        }
        binding.bSearch.setOnClickListener{
            adapter.clear()
            if (makeSearchCorrect(binding.edSearch.text.toString()) == null)
                Toast.makeText(
                    this@ShowWorkersChangeActivity,
                    resources.getString(R.string.warning_for_search),
                    Toast.LENGTH_SHORT
                ).show()
            else {
                when(binding.atv.text.toString()){
                    conditions[0] ->{
                        listOfWorkers.forEach {
                            if(binding.edSearch.text.toString().lowercase() in it.surname.lowercase())
                                adapter.addWorker(it)
                        }
                    }

                    conditions[1] ->{
                        listOfWorkers.forEach {
                            if(binding.edSearch.text.toString().lowercase() in it.name.lowercase())
                                adapter.addWorker(it)
                        }
                    }

                    conditions[2] ->{
                        listOfWorkers.forEach {
                            if(binding.edSearch.text.toString().lowercase() in it.patronymic.lowercase())
                                adapter.addWorker(it)
                        }
                    }

                    conditions[3] ->{
                        listOfWorkers.forEach {
                            if(binding.edSearch.text.toString().lowercase() in it.passportId.lowercase())
                                adapter.addWorker(it)
                        }
                    }
                }
            }
        }

    }

    override fun onClick(worker: Worker) {
        startActivity(Intent(this,ChangeWorkerActivity::class.java).apply{
            putExtra(resources.getString(R.string.key_for_worker),worker as Serializable)
        })
    }

    private fun makeSearchCorrect(message: String): String? {
        val newmessage = message.trim().replace(" ", "")
        return if (newmessage.length < 2)
            null
        else
            newmessage
    }
}