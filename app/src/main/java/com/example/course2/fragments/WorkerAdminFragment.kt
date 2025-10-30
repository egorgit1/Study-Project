package com.example.course2.fragments

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.course2.R
import com.example.course2.activities.AddWorkerActivity
import com.example.course2.activities.ShowWorkersActivity
import com.example.course2.activities.ShowWorkersChangeActivity
import com.example.course2.databinding.FragmentWorkerAdminBinding

class WorkerAdminFragment : Fragment() {

    private var _binding : FragmentWorkerAdminBinding? = null
    private val binding : FragmentWorkerAdminBinding
        get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentWorkerAdminBinding.inflate(inflater, container, false)
        return _binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.bAddWorker.setOnClickListener {
            startActivity(Intent(context,AddWorkerActivity::class.java))
        }

        binding.bWatchDbWorkers.setOnClickListener {
            startActivity(Intent(context, ShowWorkersActivity::class.java))
        }

        binding.bDeleteWorker.setOnClickListener {
            startActivity(Intent(context,ShowWorkersChangeActivity::class.java))
        }
    }

    companion object {

        fun newInstance() = WorkerAdminFragment()
    }
}
