package com.example.course2.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.course2.R
import com.example.course2.databinding.ItemModelBinding
import com.example.course2.databinding.ShopModelBinding
import com.example.course2.models.Item
import com.example.course2.models.Shop

class ShopAdapter (val listener: Listener) : RecyclerView.Adapter<ShopAdapter.ShopHolder>(){

    private val listOfShops = ArrayList<Shop>()

    class ShopHolder(view: View): RecyclerView.ViewHolder(view) {
        val binding= ShopModelBinding.bind(view)
        fun bind(shop: Shop, listener: Listener)=with(binding){
            tvAddress.text = shop.shopAddress
            itemView.setOnClickListener{
                listener.onClick(shop)
            }
        }

    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShopAdapter.ShopHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.shop_model,parent,false)
        return ShopHolder(view)
    }

    override fun getItemCount(): Int {
        return listOfShops.size
    }

    override fun onBindViewHolder(holder: ShopHolder, position: Int) {
        holder.bind(listOfShops[position], listener)
    }

    fun clear(){
        listOfShops.clear()
        notifyDataSetChanged()
    }

    fun addShop(shop:Shop){
        listOfShops.add(shop)
        notifyDataSetChanged()
    }

    fun addAllShops(list :List<Shop>){
        listOfShops.addAll(list)
        notifyDataSetChanged()
    }

    interface Listener{
        fun onClick(shop:Shop)
    }
}