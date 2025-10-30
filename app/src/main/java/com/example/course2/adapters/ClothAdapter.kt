package com.example.course2.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.course2.R
import com.example.course2.databinding.ClothModelBinding
import com.example.course2.databinding.ItemModelBinding
import com.example.course2.models.Cloth
import com.example.course2.models.Item

class ClothAdapter (val listener: Listener) : RecyclerView.Adapter<ClothAdapter.ClothHolder>(){

    private val listOfClothes = ArrayList<Cloth>()

    class ClothHolder(view: View): RecyclerView.ViewHolder(view) {
        val binding= ClothModelBinding.bind(view)
        fun bind(cloth: Cloth, listener: Listener)=with(binding){
            imItem.setImageResource(cloth.imageId)
            tvItemTitle.text = cloth.title
            tvItemPrice.text = cloth.price.toString()
            tvItemSize.text = cloth.size.toString()
            itemView.setOnClickListener{
                listener.onClick(cloth)
            }
        }

    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClothAdapter.ClothHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.cloth_model,parent,false)
        return ClothHolder(view)
    }

    override fun getItemCount(): Int {
        return listOfClothes.size
    }

    override fun onBindViewHolder(holder: ClothHolder, position: Int) {
        holder.bind(listOfClothes[position], listener)
    }

    fun clear(){
        listOfClothes.clear()
        notifyDataSetChanged()
    }

    fun addCloth(cloth: Cloth){
        listOfClothes.add(cloth)
        notifyDataSetChanged()
    }

    fun addAllClothes(list :List<Cloth>){
        listOfClothes.addAll(list)
        notifyDataSetChanged()
    }

    interface Listener{
        fun onClick(cloth: Cloth)
    }
}