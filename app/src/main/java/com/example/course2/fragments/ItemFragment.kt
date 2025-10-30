package com.example.course2.fragments

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.course2.R
import com.example.course2.activities.ContentItemActivity
import com.example.course2.adapters.ItemAdapter
import com.example.course2.adapters.ItemAdapter.Listener
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.FragmentItemAdminBinding
import com.example.course2.databinding.FragmentItemBinding
import com.example.course2.models.Item
import java.io.Serializable
import kotlin.concurrent.thread

class ItemFragment : Fragment(), ItemAdapter.Listener{

    lateinit var conditions: Array<String>
    private var _binding : FragmentItemBinding? = null
    private val binding : FragmentItemBinding
        get()= _binding!!
    lateinit var adapter :ItemAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentItemBinding.inflate(inflater)
        adapter = ItemAdapter(this)
        binding.rcView.adapter =adapter
        binding.rcView.layoutManager = GridLayoutManager(requireContext(),3)
        conditions = resources.getStringArray(R.array.conditions_product)
        val arrayAdapter = ArrayAdapter(requireContext(), R.layout.dropdown_item, conditions)
        binding.atv.setAdapter(arrayAdapter)
        return _binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val db = ShopDataBase.getDataBase(requireContext())
        lateinit var listOfItems: List<Item>
        thread {
            listOfItems = db.getDao().getListOfItems()
        }
        binding.bSearch.setOnClickListener{
            adapter.clear()
            if (makeSearchCorrect(binding.edSearch.text.toString()) == null)
                Toast.makeText(
                    context,
                    resources.getString(R.string.warning_for_search),
                    Toast.LENGTH_SHORT
                ).show()
            else {
                when(binding.atv.text.toString()){
                    conditions[0] ->{
                        listOfItems.forEach {
                            if(binding.edSearch.text.toString().lowercase() in it.title.lowercase())
                                //Toast.makeText(context, "It's me: ${it.title}", Toast.LENGTH_SHORT).show()
                                adapter.addItem(it)
                        }
                    }

                    conditions[1] ->{
                        listOfItems.forEach {
                            if(binding.edSearch.text.toString().lowercase() in it.id.toString().lowercase())
                                adapter.addItem(it)
                        }
                    }

                    conditions[2] ->{
                        listOfItems.forEach {
                            if(binding.edSearch.text.toString().toDouble() > it.price)
                                adapter.addItem(it)
                        }
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {

        fun newInstance() = ItemFragment()
    }

    private fun makeSearchCorrect(message: String): String? {
        val newmessage = message.trim().replace(" ", "")
        return if (newmessage.length < 2)
            null
        else
            newmessage
    }

    override fun onClick(item: Item) {
        startActivity(Intent(context,ContentItemActivity::class.java).apply {
            putExtra(resources.getString(R.string.key_for_item), item as Serializable)
        })
    }

}