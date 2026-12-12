package com.example.baitapcuoiky.ui.admin

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.baitapcuoiky.R
import com.example.baitapcuoiky.databinding.ActivityAdminPromotionsBinding

data class PromotionModel(
    val code: String,
    val description: String,
    val expiry: String
)

class PromotionAdapter(private val promotions: List<PromotionModel>) :
    RecyclerView.Adapter<PromotionAdapter.PromoViewHolder>() {

    class PromoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvCode: TextView = view.findViewById(R.id.tvPromoCode)
        val tvDesc: TextView = view.findViewById(R.id.tvPromoDesc)
        val tvExpiry: TextView = view.findViewById(R.id.tvPromoExpiry)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PromoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_admin_promotion, parent, false)
        return PromoViewHolder(view)
    }

    override fun onBindViewHolder(holder: PromoViewHolder, position: Int) {
        val promo = promotions[position]
        holder.tvCode.text = promo.code
        holder.tvDesc.text = promo.description
        holder.tvExpiry.text = promo.expiry
    }

    override fun getItemCount() = promotions.size
}

class AdminPromotionsActivity : AppCompatActivity() {

    private var _binding: ActivityAdminPromotionsBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityAdminPromotionsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarPromotions)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarPromotions.setNavigationOnClickListener { finish() }

        val promotions = listOf(
            PromotionModel("NUTRI20", "Giảm 20% cho đơn hàng từ 100.000 đ", "Hạn: 30/11/2026"),
            PromotionModel("FREESHIP", "Miễn phí vận chuyển cho đơn tuần", "Hạn: 25/11/2026"),
            PromotionModel("HEALTHY50", "Giảm 50.000 đ gói Eat Clean tháng", "Hạn: 15/12/2026"),
            PromotionModel("KETO10", "Giảm 10% thực đơn Keto buổi tối", "Hạn: 20/11/2026")
        )

        binding.recyclerViewPromotions.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewPromotions.adapter = PromotionAdapter(promotions)
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}


