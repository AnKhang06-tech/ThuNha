package com.example.baitapcuoiky.ui.admin

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.baitapcuoiky.databinding.ActivityAdminDishDetailBinding

class AdminDishDetailActivity : AppCompatActivity() {

    private var _binding: ActivityAdminDishDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityAdminDishDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarDishDetail)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarDishDetail.setNavigationOnClickListener { finish() }

        val name = intent.getStringExtra("DISH_NAME") ?: "Ức gà áp chảo sốt nấm"
        val category = intent.getStringExtra("DISH_CAT") ?: "Eat Clean"
        val calories = intent.getStringExtra("DISH_CAL") ?: "350 Kcal"
        val price = intent.getStringExtra("DISH_PRICE") ?: "65.000 đ"

        binding.tvDetailDishName.text = "Tên món: $name"
        binding.tvDetailDishCategory.text = "Danh mục: $category"
        binding.tvDetailDishCalories.text = "Năng lượng: $calories"
        binding.tvDetailDishPrice.text = "Giá: $price"

        binding.btnEditDish.setOnClickListener {
            Toast.makeText(this, "Chuyển đến màn hình chỉnh sửa món ăn!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}


