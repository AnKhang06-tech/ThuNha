package com.example.baitapcuoiky.ui.admin

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.baitapcuoiky.R
import com.example.baitapcuoiky.databinding.ActivityAdminDishesBinding

data class DishModel(
    val name: String,
    val category: String,
    val calories: String,
    val price: String
)

class DishAdapter(
    private val dishes: List<DishModel>,
    private val onItemClick: (DishModel) -> Unit
) : RecyclerView.Adapter<DishAdapter.DishViewHolder>() {

    class DishViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvDishName: TextView = view.findViewById(R.id.tvDishName)
        val tvDishCategory: TextView = view.findViewById(R.id.tvDishCategory)
        val tvDishPrice: TextView = view.findViewById(R.id.tvDishPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DishViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_admin_dish, parent, false)
        return DishViewHolder(view)
    }

    override fun onBindViewHolder(holder: DishViewHolder, position: Int) {
        val dish = dishes[position]
        holder.tvDishName.text = dish.name
        holder.tvDishCategory.text = "${dish.category} • ${dish.calories}"
        holder.tvDishPrice.text = dish.price

        holder.itemView.setOnClickListener {
            onItemClick(dish)
        }
    }

    override fun getItemCount() = dishes.size
}

class AdminDishesActivity : AppCompatActivity() {

    private var _binding: ActivityAdminDishesBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityAdminDishesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarDishes)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarDishes.setNavigationOnClickListener { finish() }

        val sampleDishes = listOf(
            DishModel("Ức gà áp chảo sốt nấm", "Eat Clean", "350 Kcal", "65.000 đ"),
            DishModel("Cá hồi phi lê nướng bơ tỏi", "Keto", "420 Kcal", "120.000 đ"),
            DishModel("Salad quinoa bơ trứng", "Healthy", "280 Kcal", "55.000 đ"),
            DishModel("Bò lúc lắc khoai lang", "Eat Clean", "400 Kcal", "75.000 đ"),
            DishModel("Mì áp chảo hải sản rau củ", "Healthy", "380 Kcal", "70.000 đ")
        )

        binding.recyclerViewDishes.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewDishes.adapter = DishAdapter(sampleDishes) { dish ->
            val intent = Intent(this, AdminDishDetailActivity::class.java).apply {
                putExtra("DISH_NAME", dish.name)
                putExtra("DISH_CAT", dish.category)
                putExtra("DISH_CAL", dish.calories)
                putExtra("DISH_PRICE", dish.price)
            }
            startActivity(intent)
        }

        binding.fabAddDish.setOnClickListener {
            startActivity(Intent(this, AdminAddDishActivity::class.java))
        }

        binding.btnManageCategories.setOnClickListener {
            startActivity(Intent(this, AdminCategoriesActivity::class.java))
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}
