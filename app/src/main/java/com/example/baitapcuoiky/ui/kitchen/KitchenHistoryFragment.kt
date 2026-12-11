package com.example.baitapcuoiky.ui.kitchen

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.baitapcuoiky.R

class KitchenHistoryFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_kitchen_history, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvHistoryOrders = view.findViewById<RecyclerView>(R.id.rvHistoryOrders)
        rvHistoryOrders.layoutManager = LinearLayoutManager(requireContext())
        view.findViewById<ImageView>(R.id.ivBack)?.setOnClickListener {
            findNavController().navigate(R.id.kitchenWorkFragment)
        }
        // rvHistoryOrders.adapter = KitchenHistoryAdapter(...)
    }
}