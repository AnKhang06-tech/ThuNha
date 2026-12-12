package com.example.baitapcuoiky.ui.customer

import com.example.baitapcuoiky.R
import com.example.baitapcuoiky.MainActivity

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.baitapcuoiky.ui.admin.AdminDashboardActivity
import com.example.baitapcuoiky.ui.kitchen.KitchenActivity
import com.example.baitapcuoiky.ui.delivery.DeliveryActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

/**
 * Đăng nhập với phân quyền tài khoản:
 * - Admin: ankhang123@gmail.com / ankhang123 -> AdminDashboardActivity
 * - Nhân viên Bếp: Chef01 / chef123 -> KitchenActivity
 * - Nhân viên Giao hàng: Shipper01 / shipper123 -> DeliveryActivity
 * - Khách hàng: quangnhat123@gmail.com / quangnhat123 -> MainActivity (4 tab)
 */
class LoginActivity : AppCompatActivity() {

    private companion object {
        const val MAX_ATTEMPTS = 5
    }

    private var attemptsLeft = MAX_ATTEMPTS

    private lateinit var tilAccount: TextInputLayout
    private lateinit var tilPassword: TextInputLayout
    private lateinit var etAccount: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var bannerError: View
    private lateinit var tvBanner: TextView
    private lateinit var btnLogin: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        tilAccount = findViewById(R.id.tilAccount)
        tilPassword = findViewById(R.id.tilPassword)
        etAccount = findViewById(R.id.etAccount)
        etPassword = findViewById(R.id.etPassword)
        bannerError = findViewById(R.id.bannerError)
        tvBanner = findViewById(R.id.tvBanner)
        btnLogin = findViewById(R.id.btnLogin)

        btnLogin.setOnClickListener { attemptLogin() }
        findViewById<TextView>(R.id.tvRegister).setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
        findViewById<TextView>(R.id.tvForgot).setOnClickListener {
            Toast.makeText(this, "Tính năng quên mật khẩu", Toast.LENGTH_SHORT).show()
        }
    }

    private fun attemptLogin() {
        tilAccount.error = null
        tilPassword.error = null
        bannerError.visibility = View.GONE

        val account = etAccount.text?.toString()?.trim().orEmpty()
        val password = etPassword.text?.toString().orEmpty()

        if (account.isEmpty()) {
            tilAccount.error = "Vui lòng nhập tài khoản hoặc email."
            return
        }
        if (password.isEmpty()) {
            tilPassword.error = "Vui lòng nhập mật khẩu."
            return
        }

        when {
            account.equals("ankhang123@gmail.com", ignoreCase = true) && password == "ankhang123" -> {
                Toast.makeText(this, "Xin chào Admin Nguyễn An Khang!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, AdminDashboardActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(intent)
                finish()
            }
            account.equals("Chef01", ignoreCase = true) && password == "chef123" -> {
                Toast.makeText(this, "Xin chào Nhân viên Bếp!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, KitchenActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(intent)
                finish()
            }
            account.equals("Shipper01", ignoreCase = true) && password == "shipper123" -> {
                Toast.makeText(this, "Xin chào Nhân viên Giao hàng!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, DeliveryActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(intent)
                finish()
            }
            (account.equals("quangnhat123@gmail.com", ignoreCase = true) || account.equals("quangnhat", ignoreCase = true)) && password == "quangnhat123" -> {
                Toast.makeText(this, "Xin chào Nguyễn Quang Nhật!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(intent)
                finish()
            }
            else -> {
                showError()
            }
        }
    }

    private fun showError() {
        attemptsLeft = (attemptsLeft - 1).coerceAtLeast(0)
        tilPassword.error = "Email hoặc mật khẩu chưa đúng."
        tvBanner.text = "Không thể đăng nhập. Bạn còn $attemptsLeft lần thử."
        bannerError.visibility = View.VISIBLE
    }
}
