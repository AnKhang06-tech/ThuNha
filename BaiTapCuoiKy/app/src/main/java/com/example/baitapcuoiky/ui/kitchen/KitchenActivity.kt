package com.example.baitapcuoiky.ui.kitchen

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
import com.example.baitapcuoiky.databinding.ActivityKitchenBinding
import com.google.android.material.button.MaterialButton

data class KitchenOrderModel(
    val id: String,
    val dishInfo: String,
    var status: String
)

class KitchenAdapter(
    private val items: List<KitchenOrderModel>,
    private val onActionClick: (KitchenOrderModel, MaterialButton) -> Unit
) : RecyclerView.Adapter<KitchenAdapter.KitchenViewHolder>() {

    class KitchenViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvId: TextView = view.findViewById(R.id.tvKitchenOrderId)
        val tvStatus: TextView = view.findViewById(R.id.tvKitchenStatus)
        val tvDish: TextView = view.findViewById(R.id.tvKitchenDish)
        val btnAction: MaterialButton = view.findViewById(R.id.btnCookAction)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KitchenViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_kitchen_order, parent, false)
        return KitchenViewHolder(view)
    }

    override fun onBindViewHolder(holder: KitchenViewHolder, position: Int) {
        val item = items[position]
        holder.tvId.text = item.id
        holder.tvStatus.text = item.status
        holder.tvDish.text = item.dishInfo

        when (item.status) {
            "Chờ chuẩn bị" -> holder.btnAction.text = "Bắt đầu nấu"
            "Đang nấu" -> holder.btnAction.text = "Nấu xong"
            "Hoàn thành" -> holder.btnAction.text = "Đã giao bếp"
        }

        holder.btnAction.setOnClickListener {
            onActionClick(item, holder.btnAction)
        }
    }

    override fun getItemCount() = items.size
}

class KitchenActivity : AppCompatActivity() {

    private var _binding: ActivityKitchenBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityKitchenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarKitchen)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarKitchen.setNavigationOnClickListener { finish() }

        val orders = mutableListOf(
            KitchenOrderModel("#ORD-9821", "2x Ức gà áp chảo sốt nấm (Eat Clean)", "Chờ chuẩn bị"),
            KitchenOrderModel("#ORD-9820", "1x Cá hồi phi lê nướng bơ tỏi (Keto)", "Đang nấu"),
            KitchenOrderModel("#ORD-9819", "3x Salad quinoa bơ trứng (Healthy)", "Chờ chuẩn bị")
        )

        binding.recyclerViewKitchen.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewKitchen.adapter = KitchenAdapter(orders) { order, btn ->
            if (order.status == "Chờ chuẩn bị") {
                order.status = "Đang nấu"
                Toast.makeText(this, "Đã bắt đầu nấu đơn ${order.id}", Toast.LENGTH_SHORT).show()
            } else if (order.status == "Đang nấu") {
                order.status = "Hoàn thành"
                Toast.makeText(this, "Đã nấu xong đơn ${order.id}!", Toast.LENGTH_SHORT).show()
            }
            binding.recyclerViewKitchen.adapter?.notifyDataSetChanged()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}
