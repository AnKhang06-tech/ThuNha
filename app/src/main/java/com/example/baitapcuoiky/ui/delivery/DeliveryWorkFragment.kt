package com.example.baitapcuoiky.ui.delivery

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.baitapcuoiky.R

class DeliveryWorkFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_delivery_work, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvOrders = view.findViewById<RecyclerView>(R.id.rvDeliveryOrders)
        rvOrders.layoutManager = LinearLayoutManager(requireContext())

        val sampleOrders = listOf(
            DeliveryOrder(
                "#NM10248", "Chờ nhận", "Nguyễn Minh Nhật",
                "28 Nguyễn Thị Minh Khai, Đa Kao, Quận 1",
                "Nhận 11:30–11:45", "Thu hộ 192.000đ", "2,4 km • Khoảng 12 phút"
            ),
            DeliveryOrder(
                "#NM10250", "Chờ nhận", "Nguyễn Minh Nhật",
                "28 Nguyễn Thị Minh Khai, Đa Kao, Quận 1",
                "Nhận 12:00–12:15", "Thu hộ 158.000đ", "2,4 km • Khoảng 12 phút"
            )
        )

        rvOrders.adapter = DeliveryOrderAdapter(sampleOrders) {
            findNavController().navigate(R.id.action_work_to_detail)
        }
    }
}