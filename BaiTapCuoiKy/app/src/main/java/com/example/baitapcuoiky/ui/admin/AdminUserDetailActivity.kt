package com.example.baitapcuoiky.ui.admin

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.baitapcuoiky.databinding.ActivityAdminUserDetailBinding

class AdminUserDetailActivity : AppCompatActivity() {

    private var _binding: ActivityAdminUserDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityAdminUserDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarUserDetail)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarUserDetail.setNavigationOnClickListener { finish() }

        val name = intent.getStringExtra("USER_NAME") ?: "Nguyễn Văn An"
        val contact = intent.getStringExtra("USER_CONTACT") ?: "nguyenvanan@gmail.com • 0905123456"
        val goal = intent.getStringExtra("USER_GOAL") ?: "Mục tiêu: Giảm cân (Eat Clean)"

        binding.tvUserName.text = "Họ tên: $name"
        binding.tvUserContact.text = "Liên hệ: $contact"
        binding.tvUserGoal.text = goal

        binding.btnBlockUser.setOnClickListener {
            Toast.makeText(this, "Đã khóa tài khoản người dùng!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}


