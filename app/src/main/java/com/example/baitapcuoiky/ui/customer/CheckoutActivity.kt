package com.example.baitapcuoiky.ui.customer

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.baitapcuoiky.MainActivity
import com.example.baitapcuoiky.R
import com.google.android.material.button.MaterialButton

class CheckoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        val grandTotal = intent.getIntExtra("GRAND_TOTAL", 192000)
        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }

        val tvAddressTitle = findViewById<TextView>(R.id.tvAddressTitle)
        val tvRecipient = findViewById<TextView>(R.id.tvRecipientInfo)
        val tvAddressFull = findViewById<TextView>(R.id.tvAddressFull)

        fun bindAddress() {
            tvAddressTitle.text = CustomerStore.userAddressTitle
            tvRecipient.text = "${CustomerStore.userName} • ${CustomerStore.userPhone}"
            tvAddressFull.text = CustomerStore.userAddressDetail
        }
        bindAddress()

        // Thay đổi địa chỉ nhanh (Màn 10 Thêm địa chỉ)
        findViewById<TextView>(R.id.btnChangeAddress).setOnClickListener {
            val input = EditText(this).apply { setText(CustomerStore.userAddressDetail) }
            AlertDialog.Builder(this)
                .setTitle("Địa chỉ giao hàng")
                .setView(input)
                .setPositiveButton("Lưu địa chỉ") { _, _ ->
                    val newAddr = input.text.toString().trim()
                    if (newAddr.isNotEmpty()) {
                        CustomerStore.userAddressDetail = newAddr
                        bindAddress()
                    }
                }
                .setNegativeButton("Hủy", null)
                .show()
        }

        val spinnerTime = findViewById<Spinner>(R.id.spinnerDeliveryTime)
        spinnerTime.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            listOf("11:30 – 11:45", "12:00 – 12:15", "18:00 – 18:15", "18:30 – 18:45")
        )

        val btnConfirm = findViewById<MaterialButton>(R.id.btnConfirmOrder)
        btnConfirm.text = "Xác nhận đặt hàng • ${CustomerStore.formatMoney(grandTotal)}"

        btnConfirm.setOnClickListener {
            val code = "#NM${(10250..10999).random()}"
            val slot = spinnerTime.selectedItem.toString()
            val payment = if (findViewById<RadioButton>(R.id.rbCash).isChecked) {
                "Tiền mặt khi nhận hàng"
            } else {
                "Chuyển khoản ngân hàng"
            }
            val summary = CustomerStore.cartItems.joinToString("\n") { "${it.quantity} × ${it.dish.name}" }

            CustomerStore.orders.add(
                0,
                CustomerOrder(
                    orderCode = code,
                    dateTime = "11/10/2026 • Vừa đặt",
                    deliverySlot = slot,
                    status = "Đang chế biến",
                    itemsSummary = summary.ifEmpty { "1 × Cơm gà sả gạo lứt" },
                    totalAmount = grandTotal,
                    address = CustomerStore.userAddressDetail,
                    paymentMethod = payment
                )
            )
            CustomerStore.cartItems.clear()

            findViewById<TextView>(R.id.tvCheckoutTitle).text = "Cảm ơn bạn, Nhật!"
            findViewById<TextView>(R.id.tvOrderReceiptBox).text =
                "Đơn hàng $code • Đã tiếp nhận\nNhận lúc $slot\nTổng thanh toán: ${CustomerStore.formatMoney(grandTotal)}\n$payment"
            findViewById<View>(R.id.layoutCheckoutForm).visibility = View.GONE
            findViewById<View>(R.id.layoutOrderSuccess).visibility = View.VISIBLE
        }

        findViewById<MaterialButton>(R.id.btnBackHomeAfterOrder).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            intent.putExtra("OPEN_ORDERS", true)
            startActivity(intent)
            finish()
        }
    }
}