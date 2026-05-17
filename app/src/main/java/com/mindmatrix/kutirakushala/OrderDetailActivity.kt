package com.mindmatrix.kutirakushala

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.mindmatrix.kutirakushala.databinding.ActivityOrderDetailBinding

class OrderDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityOrderDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val orderId      = intent.getStringExtra("orderId")      ?: "KK-001"
        val product      = intent.getStringExtra("product")      ?: "Product"
        val qty          = intent.getIntExtra("qty", 0)
        val unitPrice    = intent.getDoubleExtra("unitPrice", 0.0)
        val total        = intent.getStringExtra("total")        ?: "₹0"
        val status       = intent.getStringExtra("status")       ?: "Confirmed"
        val statusEmoji  = intent.getStringExtra("statusEmoji")  ?: "✅"
        val buyer        = intent.getStringExtra("buyer")        ?: "Buyer"
        val buyerLoc     = intent.getStringExtra("buyerLoc")     ?: ""
        val orderDate    = intent.getStringExtra("orderDate")    ?: "15 May 2026"
        val buyerPhone   = intent.getStringExtra("buyerPhone")   ?: "+91 9876543210"

        binding.orderDetailId.text          = "Order #$orderId"
        binding.orderDetailStatusText.text  = "Order $status"
        binding.orderDetailStatusEmoji.text = statusEmoji
        binding.orderDetailProduct.text     = product
        binding.orderDetailQty.text         = "$qty units"
        binding.orderDetailUnitPrice.text   = "₹${unitPrice.toInt()} / unit"
        binding.orderDetailTotal.text       = total
        binding.orderDetailBuyer.text       = buyer
        binding.orderDetailBuyerLocation.text = buyerLoc
        binding.orderDetailDate.text        = orderDate

        binding.backButton.setOnClickListener { finish() }

        binding.contactBuyerButton.setOnClickListener {
            val callIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$buyerPhone"))
            startActivity(callIntent)
        }
    }
}
