package com.example.baitapcuoiky.ui.kitchen

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.baitapcuoiky.R

class KitchenWorkFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_kitchen_work, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvOrders = view.findViewById<RecyclerView>(R.id.rvOrders)
        rvOrders.layoutManager = LinearLayoutManager(requireContext())

        val sampleOrders = listOf(
            KitchenOrder("#NM10248", "Chờ chế biến", "Hạn 11:10", "3 phần ăn • Cơm gà sả / Đậu hũ nấm", true),
            KitchenOrder("#NM10249", "Chờ chế biến", "Hạn 11:30", "2 phần ăn • Cơm gà sả / Đậu hũ nấm", false)
        )

        rvOrders.adapter = KitchenOrderAdapter(sampleOrders) {
            findNavController().navigate(R.id.kitchenOrderDetailFragment)
        }
    }
}