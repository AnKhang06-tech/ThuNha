package com.example.baitapcuoiky.ui.admin

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.baitapcuoiky.databinding.ActivityAdminReportsBinding

class AdminReportsActivity : AppCompatActivity() {

    private var _binding: ActivityAdminReportsBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityAdminReportsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarReports)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarReports.setNavigationOnClickListener { finish() }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}


