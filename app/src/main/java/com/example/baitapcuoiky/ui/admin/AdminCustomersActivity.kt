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
import com.example.baitapcuoiky.databinding.ActivityAdminCustomersBinding

data class CustomerModel(
    val name: String,
    val contact: String,
    val goal: String
)

class CustomerAdapter(
    private val customers: List<CustomerModel>,
    private val onItemClick: (CustomerModel) -> Unit
) : RecyclerView.Adapter<CustomerAdapter.CustomerViewHolder>() {

    class CustomerViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvCustomerName)
        val tvEmail: TextView = view.findViewById(R.id.tvCustomerEmail)
        val tvGoal: TextView = view.findViewById(R.id.tvCustomerGoal)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CustomerViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_admin_customer, parent, false)
        return CustomerViewHolder(view)
    }

    override fun onBindViewHolder(holder: CustomerViewHolder, position: Int) {
        val customer = customers[position]
        holder.tvName.text = customer.name
        holder.tvEmail.text = customer.contact
        holder.tvGoal.text = customer.goal

        holder.itemView.setOnClickListener {
            onItemClick(customer)
        }
    }

    override fun getItemCount() = customers.size
}

class AdminCustomersActivity : AppCompatActivity() {

    private var _binding: ActivityAdminCustomersBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityAdminCustomersBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarCustomers)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarCustomers.setNavigationOnClickListener { finish() }

        val customers = listOf(
            CustomerModel("Nguyễn Văn An", "nguyenvanan@gmail.com • 0905123456", "Mục tiêu: Giảm cân (Eat Clean) • 18 đơn"),
            CustomerModel("Trần Thị Mai", "tranthimai@gmail.com • 0914987654", "Mục tiêu: Tăng cơ (Keto) • 25 đơn"),
            CustomerModel("Lê Hoàng Long", "lelong@gmail.com • 0935111222", "Mục tiêu: Duy trì sức khỏe (Healthy) • 12 đơn"),
            CustomerModel("Phạm Thị Hương", "huongpham@gmail.com • 0978333444", "Mục tiêu: Giảm cân (Eat Clean) • 9 đơn")
        )

        binding.recyclerViewCustomers.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewCustomers.adapter = CustomerAdapter(customers) { customer ->
            val intent = Intent(this, AdminUserDetailActivity::class.java).apply {
                putExtra("USER_NAME", customer.name)
                putExtra("USER_CONTACT", customer.contact)
                putExtra("USER_GOAL", customer.goal)
            }
            startActivity(intent)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}


