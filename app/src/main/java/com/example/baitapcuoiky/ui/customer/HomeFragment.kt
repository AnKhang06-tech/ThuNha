package com.example.baitapcuoiky.ui.customer

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import com.example.baitapcuoiky.MainActivity
import com.example.baitapcuoiky.R

class HomeFragment : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View =
        inflater.inflate(R.layout.fragment_home, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val forYou = listOf(
            FoodItem("Cơm gạo lứt ức gà", "Eat Clean", "350 Kcal • Eat Clean", "65.000 đ", R.drawable.dish_1),
            FoodItem("Salad cá hồi sốt mè", "Healthy", "290 Kcal • Healthy", "85.000 đ", R.drawable.dish_2)
        )
        val featured = listOf(
            FoodItem("Bò áp chảo măng tây", "Keto", "410 Kcal • Keto", "95.000 đ", R.drawable.dish_3),
            FoodItem("Mì Ý sốt bò bằm", "Healthy", "380 Kcal • Healthy", "70.000 đ", R.drawable.dish_4)
        )

        val onAdd = { item: FoodItem ->
            val detail = CustomerStore.allDishes.find { it.name == item.name } ?: CustomerStore.allDishes[0]
            CustomerStore.addDishToCart(detail)
            startActivity(Intent(requireContext(), CartActivity::class.java))
        }
        view.findViewById<LinearLayout>(R.id.rowForYou).addFoodCards(forYou, onAdd)
        view.findViewById<LinearLayout>(R.id.rowFeatured).addFoodCards(featured, onAdd)

        val main = activity as? MainActivity
        view.findViewById<View>(R.id.btnExplore).setOnClickListener { main?.openTab(R.id.nav_menu) }
        view.findViewById<View>(R.id.tvSeeMoreMenu).setOnClickListener { main?.openTab(R.id.nav_menu) }
        view.findViewById<View>(R.id.tvSeeAllFeatured).setOnClickListener { main?.openTab(R.id.nav_menu) }
        view.findViewById<View>(R.id.searchBar).setOnClickListener { main?.openTab(R.id.nav_menu) }
        view.findViewById<View>(R.id.tvTrack).setOnClickListener { main?.openTab(R.id.nav_orders) }
        view.findViewById<View>(R.id.tvAvatar).setOnClickListener { main?.openTab(R.id.nav_profile) }
    }
}