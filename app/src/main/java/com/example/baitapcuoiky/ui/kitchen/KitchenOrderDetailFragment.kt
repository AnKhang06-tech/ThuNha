package com.example.baitapcuoiky.ui.kitchen

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.baitapcuoiky.R
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class KitchenOrderDetailFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_kitchen_order_detail, container, false)
    }

    private var currentStep = 0

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvOrderStatus = view.findViewById<TextView>(R.id.tvOrderStatus)
        val tvDish1Status = view.findViewById<TextView>(R.id.tvDish1Status)
        val tvDish2Status = view.findViewById<TextView>(R.id.tvDish2Status)
        val cbCheck1 = view.findViewById<CheckBox>(R.id.cbCheck1)
        val cbCheck2 = view.findViewById<CheckBox>(R.id.cbCheck2)
        val cbCheck3 = view.findViewById<CheckBox>(R.id.cbCheck3)
        val tvCompletedTime = view.findViewById<TextView>(R.id.tvCompletedTime)
        val btnAction = view.findViewById<Button>(R.id.btnAction)
        view.findViewById<ImageView>(R.id.ivBack)?.setOnClickListener {
            findNavController().navigate(R.id.kitchenWorkFragment)
        }

        btnAction.setOnClickListener {
            when (currentStep) {
                0 -> {
                    tvOrderStatus.text = "Đang chế biến"
                    tvDish1Status.text = "Đang nấu"
                    tvDish2Status.text = "Đang nấu"
                    btnAction.text = "Hoàn thành món ăn"
                    currentStep = 1
                }
                1 -> {
                    tvOrderStatus.text = "Đã hoàn tất"
                    tvDish1Status.text = "Đã đóng gói"
                    tvDish2Status.text = "Đã đóng gói"
                    cbCheck1.isChecked = true
                    cbCheck2.isChecked = true
                    cbCheck3.isChecked = true

                    val timeNow = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
                    tvCompletedTime.text = "Hoàn tất lúc $timeNow"
                    tvCompletedTime.visibility = View.VISIBLE

                    btnAction.text = "Đã bàn giao cho giao hàng"
                    currentStep = 2
                }
                2 -> {
                    findNavController().popBackStack()
                }
            }
        }
    }
}