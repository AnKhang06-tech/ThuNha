package com.example.baitapcuoiky.ui.admin

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.baitapcuoiky.databinding.ActivityAdminAddDishBinding

class AdminAddDishActivity : AppCompatActivity() {

    private var _binding: ActivityAdminAddDishBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityAdminAddDishBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarAddDish)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarAddDish.setNavigationOnClickListener { finish() }

        binding.btnSaveDish.setOnClickListener {
            val name = binding.etAddDishName.text.toString().trim()
            if (name.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập tên món ăn!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Đã thêm món ăn thành công!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}


