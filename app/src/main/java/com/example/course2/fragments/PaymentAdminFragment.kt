package com.example.course2.fragments

import android.content.Intent
import android.opengl.Visibility
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.course2.activities.AddShopActivity
import com.example.course2.activities.ShowShopsActivity
import com.example.course2.activities.ShowShopsChangeActivity
import com.example.course2.adapters.PaymentAdapter
import com.example.course2.database.ShopDataBase
import com.example.course2.databinding.FragmentPaymentAdminBinding
import com.example.course2.models.Payment
import kotlin.concurrent.thread

class PaymentAdminFragment : Fragment() {

    private var _binding :FragmentPaymentAdminBinding? = null
    lateinit var list :List<Payment>
    private val binding :FragmentPaymentAdminBinding
        get() = _binding!!
    val adapter = PaymentAdapter()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentPaymentAdminBinding.inflate(inflater,container,false)
        return _binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.rcView.adapter = adapter
        binding.rcView.layoutManager = LinearLayoutManager(context)
        val db = ShopDataBase.getDataBase(requireContext())
        thread {
            list = db.getDao().getListOfPayments()
        }
        binding.button.setOnClickListener {
            binding.button.visibility = View.GONE
            adapter.addAllPayments(list)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {

        fun newInstance() = PaymentAdminFragment()
    }
}