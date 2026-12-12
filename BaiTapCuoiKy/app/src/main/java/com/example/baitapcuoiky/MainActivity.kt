package com.example.baitapcuoiky

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.baitapcuoiky.ui.customer.HomeFragment
import com.example.baitapcuoiky.ui.customer.PlaceholderFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nav = findViewById<BottomNavigationView>(R.id.bottomNav)
        nav.setOnItemSelectedListener { item ->
            show(
                when (item.itemId) {
                    R.id.nav_home -> HomeFragment()
                    R.id.nav_menu -> PlaceholderFragment.of("Thực đơn")
                    R.id.nav_orders -> PlaceholderFragment.of("Đơn hàng")
                    else -> PlaceholderFragment.of("Hồ sơ")
                }
            )
            true
        }
        if (savedInstanceState == null) nav.selectedItemId = R.id.nav_home
    }

    fun openTab(itemId: Int) {
        findViewById<BottomNavigationView>(R.id.bottomNav).selectedItemId = itemId
    }

    private fun show(f: Fragment) {
        supportFragmentManager.beginTransaction().replace(R.id.fragmentContainer, f).commit()
    }
}
