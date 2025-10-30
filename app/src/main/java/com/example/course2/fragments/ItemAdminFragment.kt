package com.example.course2.fragments

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.course2.R
import com.example.course2.activities.AddClothActivity
import com.example.course2.activities.AddItemActivity
import com.example.course2.activities.ChangeItemActivity
import com.example.course2.activities.ShowClothesActivity
import com.example.course2.activities.ShowClothesChangeActivity
import com.example.course2.activities.ShowItemsActivity
import com.example.course2.activities.ShowItemsChangeActivity
import com.example.course2.databinding.FragmentItemAdminBinding

class ItemAdminFragment : Fragment() {
    private var _binding : FragmentItemAdminBinding? = null
    private val binding : FragmentItemAdminBinding
        get()= _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentItemAdminBinding.inflate(inflater, container,false)
        return _binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.bAddItem.setOnClickListener {

            startActivity(Intent(context,AddItemActivity::class.java))
        }

        binding.bDeleteItem.setOnClickListener {

            startActivity(Intent(context,ShowItemsChangeActivity::class.java))
        }

        binding.bWatchDbItems.setOnClickListener {

            startActivity(Intent(context,ShowItemsActivity::class.java))
        }

        binding.bAddCloth.setOnClickListener {

            startActivity(Intent(context,AddClothActivity::class.java))
        }

        binding.bWatchDbClothes.setOnClickListener {

            startActivity(Intent(context,ShowClothesActivity::class.java))
        }

        binding.bDeleteCloth.setOnClickListener {

            startActivity(Intent(context, ShowClothesChangeActivity::class.java))
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {

        fun newInstance() = ItemAdminFragment()
    }
}
