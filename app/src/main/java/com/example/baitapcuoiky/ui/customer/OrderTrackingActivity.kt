package com.example.baitapcuoiky.ui.customer

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.baitapcuoiky.R
import com.google.android.material.button.MaterialButton

class OrderTrackingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_tracking)

        val orderCode = intent.getStringExtra("ORDER_CODE") ?: "#NM10248"
        val order = CustomerStore.orders.find { it.orderCode == orderCode } ?: CustomerStore.orders.firstOrNull()

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }

        if (order != null) {
            findViewById<TextView>(R.id.tvTrackOrderSub).text = "${order.orderCode} • ${order.dateTime}"
            findViewById<TextView>(R.id.tvEstimatedSlot).text = "Dự kiến ${order.deliverySlot}"
            findViewById<TextView>(R.id.tvStatusSub).text = "${order.status} • Tổng ${CustomerStore.formatMoney(order.totalAmount)}"
            findViewById<TextView>(R.id.tvTrackItems).text = order.itemsSummary.replace("\n", " • ")
            findViewById<TextView>(R.id.tvTrackAddress).text = order.address

            if (order.status == "Đã giao thành công") {
                findViewById<TextView>(R.id.tvTrackHeading).text = "Đơn hàng đã giao thành công"
                findViewById<ImageView>(R.id.icStep4).setImageResource(R.drawable.ic_circle_check)
                findViewById<ImageView>(R.id.icStep5).setImageResource(R.drawable.ic_circle_check)
            }
        }

        findViewById<MaterialButton>(R.id.btnSupportOrder).setOnClickListener {
            Toast.makeText(this, "Tổng đài hỗ trợ NutriMeal: 1900 1234", Toast.LENGTH_SHORT).show()
        }

        findViewById<MaterialButton>(R.id.btnConfirmReceived).setOnClickListener {
            if (order != null) {
                val idx = CustomerStore.orders.indexOfFirst { it.orderCode == order.orderCode }
                if (idx >= 0) {
                    CustomerStore.orders[idx] = order.copy(status = "Đã giao thành công")
                }
            }
            Toast.makeText(this, "Cảm ơn bạn đã xác nhận nhận món!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}