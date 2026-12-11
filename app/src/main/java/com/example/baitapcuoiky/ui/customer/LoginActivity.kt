package com.example.baitapcuoiky.ui.customer

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.baitapcuoiky.R
import com.example.baitapcuoiky.ui.admin.AdminDashboardActivity
import com.example.baitapcuoiky.ui.delivery.DeliveryMainActivity
import com.example.baitapcuoiky.ui.kitchen.KitchenMainActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

/**
 * Đăng nhập chung với phân quyền 4 vai trò:
 * - Admin (Nguyễn An Khang): ankhang123@gmail.com / ankhang123 -> AdminDashboardActivity
 * - Khách hàng (Nguyễn Quang Nhật): quangnhat123@gmail.com / quangnhat123 -> ProfileSetupActivity (4 bước) -> MainActivity
 * - Bếp (Cao Phạm Nhật Quang): nhatquang123@gmail.com / nhatquang123 -> KitchenMainActivity
 * - Giao hàng (Nguyễn Phú Huy): phuhuy123@gmail.com / phuhuy123 -> DeliveryMainActivity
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

        val targetIntent: Intent? = when {
            // 1. Admin - Nguyễn An Khang
            (account.equals("ankhang123@gmail.com", ignoreCase = true) || account.equals("ankhang", ignoreCase = true)) && password == "ankhang123" -> {
                Toast.makeText(this, "Xin chào Admin Nguyễn An Khang!", Toast.LENGTH_SHORT).show()
                Intent(this, AdminDashboardActivity::class.java)
            }
            // 2. Khách hàng - Nguyễn Quang Nhật (Vào 4 bước Hồ sơ dinh dưỡng trước rồi mới vào MainActivity)
            (account.equals("quangnhat123@gmail.com", ignoreCase = true) || account.equals("quangnhat", ignoreCase = true)) && password == "quangnhat123" -> {
                Toast.makeText(this, "Xin chào Nguyễn Quang Nhật!", Toast.LENGTH_SHORT).show()
                Intent(this, ProfileSetupActivity::class.java)
            }
            // 3. Bếp - Cao Phạm Nhật Quang
            (account.equals("nhatquang123@gmail.com", ignoreCase = true) || account.equals("nhatquang", ignoreCase = true)) && password == "nhatquang123" -> {
                Toast.makeText(this, "Xin chào Bếp trưởng Nhật Quang!", Toast.LENGTH_SHORT).show()
                Intent(this, KitchenMainActivity::class.java)
            }
            // 4. Giao hàng - Đỗ Phú Huy
            (account.equals("phuhuy123@gmail.com", ignoreCase = true) || account.equals("phuhuy", ignoreCase = true)) && password == "phuhuy123" -> {
                Toast.makeText(this, "Xin chào Shipper Phú Huy!", Toast.LENGTH_SHORT).show()
                Intent(this, DeliveryMainActivity::class.java)
            }
            else -> null
        }

        if (targetIntent != null) {
            targetIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(targetIntent)
            finish()
        } else {
            showError()
        }
    }

    private fun showError() {
        attemptsLeft = (attemptsLeft - 1).coerceAtLeast(0)
        tilPassword.error = "Email hoặc mật khẩu chưa đúng."
        tvBanner.text = "Không thể đăng nhập. Bạn còn $attemptsLeft lần thử."
        bannerError.visibility = View.VISIBLE
    }
}