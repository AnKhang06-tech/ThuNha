package com.example.baitapcuoiky.ui.admin

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.baitapcuoiky.databinding.ActivityAdminDashboardBinding

class AdminDashboardActivity : AppCompatActivity() {

    private var _binding: ActivityAdminDashboardBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityAdminDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupClickListeners()
    }

    private fun setupRecyclerView() {
        val sampleOrders = listOf(
            OrderModel("#ORD-9821", "Nguyễn Văn An", "Suất ăn Eat Clean (Trưa)", "85.000 đ", "Đang giao"),
            OrderModel("#ORD-9820", "Trần Thị Mai", "Healthy Giảm Cân (Cả ngày)", "220.000 đ", "Đang chuẩn bị"),
            OrderModel("#ORD-9819", "Lê Hoàng Long", "Keto Diet (Tối)", "95.000 đ", "Hoàn thành"),
            OrderModel("#ORD-9818", "Phạm Thị Hương", "Eat Clean (Trưa)", "85.000 đ", "Hoàn thành"),
        )

        binding.recyclerViewOrders.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewOrders.adapter = RecentOrderAdapter(sampleOrders) { order ->
            val intent = Intent(this, AdminOrderDetailActivity::class.java).apply {
                putExtra("ORDER_ID", order.id)
                putExtra("CUSTOMER", order.customerName)
                putExtra("PACKAGE", order.mealPackage)
                putExtra("PRICE", order.price)
            }
            startActivity(intent)
        }
    }

    private fun setupClickListeners() {
        binding.cardOrders.setOnClickListener {
            startActivity(Intent(this, AdminOrdersActivity::class.java))
        }
        binding.btnViewAll.setOnClickListener {
            startActivity(Intent(this, AdminOrdersActivity::class.java))
        }
        binding.cardCustomers.setOnClickListener {
            startActivity(Intent(this, AdminCustomersActivity::class.java))
        }
        binding.cardDishes.setOnClickListener {
            startActivity(Intent(this, AdminDishesActivity::class.java))
        }
        binding.cardPromotions.setOnClickListener {
            startActivity(Intent(this, AdminPromotionsActivity::class.java))
        }
        binding.cardReports.setOnClickListener {
            startActivity(Intent(this, AdminReportsActivity::class.java))
        }
        binding.btnNotification.setOnClickListener {
            startActivity(Intent(this, AdminPromotionsActivity::class.java))
        }
        binding.btnProfile.setOnClickListener {
            startActivity(Intent(this, AdminProfileActivity::class.java))
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}
