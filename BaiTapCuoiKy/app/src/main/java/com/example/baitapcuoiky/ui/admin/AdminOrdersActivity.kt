package com.example.baitapcuoiky.ui.admin

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.baitapcuoiky.databinding.ActivityAdminOrdersBinding

class AdminOrdersActivity : AppCompatActivity() {

    private var _binding: ActivityAdminOrdersBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityAdminOrdersBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarOrders)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarOrders.setNavigationOnClickListener { finish() }

        val orders = listOf(
            OrderModel("#ORD-9821", "Nguyễn Văn An", "Suất ăn Eat Clean (Trưa)", "85.000 đ", "Đang giao"),
            OrderModel("#ORD-9820", "Trần Thị Mai", "Healthy Giảm Cân (Cả ngày)", "220.000 đ", "Đang chuẩn bị"),
            OrderModel("#ORD-9819", "Lê Hoàng Long", "Keto Diet (Tối)", "95.000 đ", "Hoàn thành"),
            OrderModel("#ORD-9818", "Phạm Thị Hương", "Eat Clean (Trưa)", "85.000 đ", "Hoàn thành"),
            OrderModel("#ORD-9817", "Hoàng Văn Nam", "Healthy Giảm Cân", "110.000 đ", "Chờ xử lý"),
            OrderModel("#ORD-9816", "Vũ Thị Hoa", "Keto Diet", "95.000 đ", "Chờ xử lý")
        )

        binding.recyclerViewAllOrders.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewAllOrders.adapter = RecentOrderAdapter(orders) { order ->
            val intent = Intent(this, AdminOrderDetailActivity::class.java).apply {
                putExtra("ORDER_ID", order.id)
                putExtra("CUSTOMER", order.customerName)
                putExtra("PACKAGE", order.mealPackage)
                putExtra("PRICE", order.price)
            }
            startActivity(intent)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}


