package com.example.course2.fragments

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.course2.R
import com.example.course2.activities.ContentClothActivity
import com.example.course2.adapters.ClothAdapter
import com.example.course2.adapters.ItemAdapter
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.FragmentClothBinding
import com.example.course2.databinding.FragmentItemBinding
import com.example.course2.models.Cloth
import java.io.Serializable
import kotlin.concurrent.thread


class ClothFragment : Fragment(), ClothAdapter.Listener {

    lateinit var conditions: Array<String>
    private var _binding : FragmentClothBinding? = null
    private val binding : FragmentClothBinding
        get()= _binding!!
    val adapter = ClothAdapter(this)

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentClothBinding.inflate(inflater)
        return _binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        conditions = resources.getStringArray(R.array.conditions_cloth)
        val arrayAdapter = ArrayAdapter(requireContext(), R.layout.dropdown_item, conditions)
        binding.atv.setAdapter(arrayAdapter)
        binding.rcView.adapter = adapter
        binding.rcView.layoutManager = GridLayoutManager(requireContext(),3)
        val db = ShopDataBase.getDataBase(requireContext())
        lateinit var listOfClothes: List<Cloth>
        thread {
            listOfClothes = db.getDao().getListOfClothes()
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
                        listOfClothes.forEach {
                            if(binding.edSearch.text.toString().lowercase() in it.title.lowercase())
                                adapter.addCloth(it)
                        }
                    }

                    conditions[1] ->{
                        listOfClothes.forEach {
                            if(binding.edSearch.text.toString().lowercase() in it.id.toString().lowercase())
                                adapter.addCloth(it)
                        }
                    }

                    conditions[2] ->{
                        listOfClothes.forEach {
                            if(binding.edSearch.text.toString().toDouble() > it.price)
                                adapter.addCloth(it)
                        }
                    }

                    conditions[3] ->{
                        listOfClothes.forEach {
                            if(binding.edSearch.text.toString().toInt() == it.size)
                                adapter.addCloth(it)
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

    private fun makeSearchCorrect(message: String): String? {
        val newmessage = message.trim().replace(" ", "")
        return if (newmessage.length < 2)
            null
        else
            newmessage
    }

    companion object {

        fun newInstance() = ClothFragment()
    }

    override fun onClick(cloth: Cloth) {
        startActivity(Intent(context,ContentClothActivity::class.java).apply {
            putExtra(resources.getString(R.string.key_for_cloth), cloth as Serializable)
        })
    }
}