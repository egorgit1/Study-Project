package com.example.course2.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.course2.R
import com.example.course2.databinding.ClothModelBinding
import com.example.course2.databinding.WorkerModelBinding
import com.example.course2.models.Cloth
import com.example.course2.models.Worker

class WorkerAdapter(val listener: Listener) : RecyclerView.Adapter<WorkerAdapter.WorkerHolder>(){

    private val listOfWorkers = ArrayList<Worker>()

    class WorkerHolder(view: View): RecyclerView.ViewHolder(view) {
        val binding= WorkerModelBinding.bind(view)
        fun bind(worker: Worker, listener: Listener)=with(binding){
            val text =worker.surname+ " " + worker.name + " " + worker.patronymic
            tvInitials.text = text
            tvShop.text = worker.shopAddress
            itemView.setOnClickListener{
                listener.onClick(worker)
            }
        }

    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkerAdapter.WorkerHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.worker_model,parent,false)
        return WorkerHolder(view)
    }

    override fun getItemCount(): Int {
        return listOfWorkers.size
    }

    override fun onBindViewHolder(holder: WorkerHolder, position: Int) {
        holder.bind(listOfWorkers[position], listener)
    }

    fun clear(){
        listOfWorkers.clear()
        notifyDataSetChanged()
    }

    fun addWorker(worker: Worker){
        listOfWorkers.add(worker)
        notifyDataSetChanged()
    }

    fun addAllWorkers(list :List<Worker>){
        listOfWorkers.addAll(list)
        notifyDataSetChanged()
    }

    interface Listener{
        fun onClick(worker: Worker)
    }
}