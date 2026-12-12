package com.example.baitapcuoiky.ui.delivery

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
import com.example.baitapcuoiky.databinding.ActivityDeliveryBinding
import com.google.android.material.button.MaterialButton

data class DeliveryOrderModel(
    val id: String,
    val customerInfo: String,
    val address: String,
    var status: String
)

class DeliveryAdapter(
    private val items: List<DeliveryOrderModel>,
    private val onActionClick: (DeliveryOrderModel) -> Unit
) : RecyclerView.Adapter<DeliveryAdapter.DeliveryViewHolder>() {

    class DeliveryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvId: TextView = view.findViewById(R.id.tvDeliveryOrderId)
        val tvStatus: TextView = view.findViewById(R.id.tvDeliveryStatus)
        val tvCustomer: TextView = view.findViewById(R.id.tvDeliveryCustomer)
        val tvAddress: TextView = view.findViewById(R.id.tvDeliveryAddress)
        val btnAction: MaterialButton = view.findViewById(R.id.btnDeliverAction)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DeliveryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_delivery_order, parent, false)
        return DeliveryViewHolder(view)
    }

    override fun onBindViewHolder(holder: DeliveryViewHolder, position: Int) {
        val item = items[position]
        holder.tvId.text = item.id
        holder.tvStatus.text = item.status
        holder.tvCustomer.text = item.customerInfo
        holder.tvAddress.text = item.address

        when (item.status) {
            "Sẵn sàng giao" -> holder.btnAction.text = "Nhận đơn giao"
            "Đang giao" -> holder.btnAction.text = "Đã giao thành công"
            "Hoàn thành" -> holder.btnAction.text = "Đã hoàn thành"
        }

        holder.btnAction.setOnClickListener {
            onActionClick(item)
        }
    }

    override fun getItemCount() = items.size
}

class DeliveryActivity : AppCompatActivity() {

    private var _binding: ActivityDeliveryBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityDeliveryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarDelivery)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarDelivery.setNavigationOnClickListener { finish() }

        val orders = mutableListOf(
            DeliveryOrderModel("#ORD-9821", "Khách: Nguyễn Văn An • SĐT: 0905123456", "Địa chỉ: 54 Nguyễn Lương Bằng, Đà Nẵng", "Sẵn sàng giao"),
            DeliveryOrderModel("#ORD-9820", "Khách: Trần Thị Mai • SĐT: 0914987654", "Địa chỉ: 33 Hoàng Diệu, Đà Nẵng", "Đang giao"),
            DeliveryOrderModel("#ORD-9819", "Khách: Lê Hoàng Long • SĐT: 0935111222", "Địa chỉ: 12 Nguyễn Văn Linh, Đà Nẵng", "Sẵn sàng giao")
        )

        binding.recyclerViewDelivery.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewDelivery.adapter = DeliveryAdapter(orders) { order ->
            if (order.status == "Sẵn sàng giao") {
                order.status = "Đang giao"
                Toast.makeText(this, "Đã nhận đơn ${order.id}, đang di chuyển!", Toast.LENGTH_SHORT).show()
            } else if (order.status == "Đang giao") {
                order.status = "Hoàn thành"
                Toast.makeText(this, "Đã giao thành công đơn ${order.id}!", Toast.LENGTH_SHORT).show()
            }
            binding.recyclerViewDelivery.adapter?.notifyDataSetChanged()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}
