package com.example.course2.adapters

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.course2.R
import com.example.course2.databinding.ItemModelBinding
import com.example.course2.models.Item

class ItemAdapter (val listener: Listener) : RecyclerView.Adapter<ItemAdapter.ItemHolder>(){

    private val listOfItems = ArrayList<Item>()

    class ItemHolder(view: View): RecyclerView.ViewHolder(view) {
        val binding= ItemModelBinding.bind(view)
        fun bind(item: Item, listener: Listener)=with(binding){
            imItem.setImageResource(item.imageId)
            tvItemTitle.text = item.title
            var text = item.price.toString()
            tvItemPrice.text = text
            itemView.setOnClickListener{
                listener.onClick(item)
            }
        }

    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_model,parent,false)
        return ItemHolder(view)
    }

    override fun getItemCount(): Int {
        return listOfItems.size
    }

    override fun onBindViewHolder(holder: ItemHolder, position: Int) {
        holder.bind(listOfItems[position], listener)
    }

    fun clear(){
        listOfItems.clear()
        notifyDataSetChanged()
    }

    fun addItem(item:Item){
        listOfItems.add(item)
        notifyDataSetChanged()
    }

    fun addAllItems(list :List<Item>){
        listOfItems.addAll(list)
        Log.d("mLog", "added")
        notifyDataSetChanged()
    }

    interface Listener{
        fun onClick(item:Item)
    }
}

