package com.example.baitapcuoiky.ui.admin

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.baitapcuoiky.databinding.ActivityAdminOrderDetailBinding

class AdminOrderDetailActivity : AppCompatActivity() {

    private var _binding: ActivityAdminOrderDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityAdminOrderDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarOrderDetail)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarOrderDetail.setNavigationOnClickListener { finish() }

        val orderId = intent.getStringExtra("ORDER_ID") ?: "#ORD-9821"
        val customer = intent.getStringExtra("CUSTOMER") ?: "Nguyễn Văn An"
        val pkg = intent.getStringExtra("PACKAGE") ?: "Suất ăn Eat Clean"
        val price = intent.getStringExtra("PRICE") ?: "85.000 đ"

        binding.tvDetailOrderId.text = "Mã đơn: $orderId"
        binding.tvDetailCustomer.text = "Khách hàng: $customer"
        binding.tvDetailPackage.text = "Gói: $pkg"
        binding.tvDetailPrice.text = "Tổng tiền: $price"

        binding.btnUpdateStatus.setOnClickListener {
            Toast.makeText(this, "Đã cập nhật trạng thái đơn hàng!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}


