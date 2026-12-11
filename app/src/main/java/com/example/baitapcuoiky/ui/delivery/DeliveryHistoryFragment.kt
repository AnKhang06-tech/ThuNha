package com.example.baitapcuoiky.ui.delivery

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.baitapcuoiky.R
import com.google.android.material.bottomnavigation.BottomNavigationView

class DeliveryHistoryFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_delivery_history, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<ImageView>(R.id.ivBack).setOnClickListener {
            requireActivity().findViewById<BottomNavigationView>(R.id.deliveryBottomNav)?.selectedItemId =
                R.id.deliveryWorkFragment
        }

        val rvHistory = view.findViewById<RecyclerView>(R.id.rvDeliveryHistory)
        rvHistory.layoutManager = LinearLayoutManager(requireContext())

        val historyOrders = listOf(
            DeliveryOrder(
                "#NM10241", "Đã giao", "Trần Quốc Bảo",
                "12 Lê Duẩn, Bến Nghé, Quận 1",
                "Giao lúc 10:15", "Đã thu 145.000đ", "1,8 km • Hoàn tất"
            ),
            DeliveryOrder(
                "#NM10239", "Đã giao", "Lê Minh Anh",
                "45 Pasteur, Bến Nghé, Quận 1",
                "Giao lúc 09:40", "Đã thu 210.000đ", "2,1 km • Hoàn tất"
            )
        )

        rvHistory.adapter = DeliveryOrderAdapter(historyOrders) { }
    }
}