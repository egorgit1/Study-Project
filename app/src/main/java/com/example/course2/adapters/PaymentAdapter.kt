package com.example.course2.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.course2.R
import com.example.course2.databinding.PaymentModelBinding
import com.example.course2.databinding.WorkerModelBinding
import com.example.course2.models.Payment
import com.example.course2.models.Worker

class PaymentAdapter : RecyclerView.Adapter<PaymentAdapter.PaymentHolder>(){

    private val listOfPayments = ArrayList<Payment>()

    class PaymentHolder(view: View): RecyclerView.ViewHolder(view) {
        val binding= PaymentModelBinding.bind(view)
        fun bind(payment: Payment)=with(binding){
            val text =payment.productId.toString() + ", " + payment.time.toString()
            tvTimeAndPrice.text = text
            tvShop.text = payment.shopAddress
        }

    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PaymentAdapter.PaymentHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.payment_model,parent,false)
        return PaymentHolder(view)
    }

    override fun getItemCount(): Int {
        return listOfPayments.size
    }

    override fun onBindViewHolder(holder: PaymentHolder, position: Int) {
        holder.bind(listOfPayments[position])
    }

    fun clear(){
        listOfPayments.clear()
        notifyDataSetChanged()
    }

    fun addAllPayments(list :List<Payment>){
        listOfPayments.addAll(list)
        notifyDataSetChanged()
    }
}