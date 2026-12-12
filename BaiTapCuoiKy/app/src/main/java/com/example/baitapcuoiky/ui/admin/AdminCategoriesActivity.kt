package com.example.baitapcuoiky.ui.admin

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.baitapcuoiky.R
import com.example.baitapcuoiky.databinding.ActivityAdminCategoriesBinding

data class CategoryModel(
    val name: String,
    val count: String
)

class CategoryAdapter(private val categories: List<CategoryModel>) :
    RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    class CategoryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvCategoryName)
        val tvCount: TextView = view.findViewById(R.id.tvCategoryCount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_admin_category, parent, false)
        return CategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val cat = categories[position]
        holder.tvName.text = cat.name
        holder.tvCount.text = cat.count
    }

    override fun getItemCount() = categories.size
}

class AdminCategoriesActivity : AppCompatActivity() {

    private var _binding: ActivityAdminCategoriesBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityAdminCategoriesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarCategories)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarCategories.setNavigationOnClickListener { finish() }

        val categories = listOf(
            CategoryModel("Eat Clean", "12 món ăn đang bán"),
            CategoryModel("Keto Diet", "8 món ăn đang bán"),
            CategoryModel("Healthy Giảm Cân", "10 món ăn đang bán"),
            CategoryModel("Đồ uống & Detox", "6 món đang bán"),
            CategoryModel("Món chay thực dưỡng", "5 món ăn đang bán")
        )

        binding.recyclerViewCategories.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewCategories.adapter = CategoryAdapter(categories)

        binding.fabAddCategory.setOnClickListener {
            Toast.makeText(this, "Thêm danh mục mới", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}
