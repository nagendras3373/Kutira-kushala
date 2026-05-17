package com.mindmatrix.kutirakushala

import android.app.AlertDialog
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.mindmatrix.kutirakushala.data.db.AppDatabase
import com.mindmatrix.kutirakushala.data.db.OrderEntity
import com.mindmatrix.kutirakushala.databinding.ActivityProductDetailBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.*

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailBinding

    private var productName    = ""
    private var productDesc    = ""
    private var unitPrice      = 0.0
    private var availableQty   = 0
    private var category       = ""
    private var capacityStatus = "Ready to take orders"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        productName    = intent.getStringExtra("name")           ?: "Product"
        productDesc    = intent.getStringExtra("description")    ?: ""
        unitPrice      = intent.getDoubleExtra("price",   0.0)
        availableQty   = intent.getIntExtra("quantity",   0)
        category       = intent.getStringExtra("category")       ?: ""
        capacityStatus = intent.getStringExtra("capacityStatus") ?: "Ready to take orders"
        val imageResId = intent.getIntExtra("imageResId", -1)

        binding.productDetailName.text        = productName
        binding.productDetailDescription.text = productDesc
        binding.productDetailPrice.text       = "₹${unitPrice.toInt()}/unit"
        binding.productDetailQty.text         = "$availableQty units"
        binding.productDetailCategory.text    = category

        if (imageResId != -1) {
            binding.productDetailHeroImage.setImageResource(imageResId)
            binding.productDetailHeroImage.imageTintList = null
        }

        binding.backButton.setOnClickListener { finish() }

        binding.enquireButton.text = "🛒  Place Order"
        binding.enquireButton.setOnClickListener {
            if (capacityStatus == "Production Full") {
                AlertDialog.Builder(this)
                    .setTitle("⚠️ Production Full")
                    .setMessage("This entrepreneur is not accepting new orders right now.")
                    .setPositiveButton("OK", null)
                    .show()
                return@setOnClickListener
            }
            showQuantityDialog()
        }
    }

    private fun showQuantityDialog() {
        val qtyInput = EditText(this).apply {
            hint = "Enter quantity"
            inputType = android.text.InputType.TYPE_CLASS_NUMBER
            setPadding(60, 32, 60, 32)
        }

        AlertDialog.Builder(this)
            .setTitle("📦 Place Order")
            .setMessage("Product: $productName\nPrice: ₹${unitPrice.toInt()}/unit\n\nEnter quantity:")
            .setView(qtyInput)
            .setPositiveButton("✅ Confirm Order") { _, _ ->
                val qty = qtyInput.text.toString().trim().toIntOrNull()
                when {
                    qty == null || qty <= 0 ->
                        Toast.makeText(this, "❌ Enter a valid quantity", Toast.LENGTH_SHORT).show()
                    qty > availableQty ->
                        Toast.makeText(this, "❌ Only $availableQty units available", Toast.LENGTH_SHORT).show()
                    else -> saveOrderToRoom(qty)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun saveOrderToRoom(qty: Int) {
        val total   = unitPrice * qty
        val emoji   = when (category) {
            "Basket Weaving"  -> "🧺"
            "Food Production" -> "🍛"
            "Agarbatti"       -> "🕯️"
            "Handicrafts"     -> "🎨"
            else              -> "📦"
        }
        val dateStr = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
        val orderId = UUID.randomUUID().toString().take(8).uppercase()

        binding.enquireButton.isEnabled = false
        binding.enquireButton.text      = "Saving..."

        val entity = OrderEntity(
            orderId        = orderId,
            productName    = productName,
            productEmoji   = emoji,
            productDesc    = productDesc,
            qty            = qty,
            unitPrice      = unitPrice,
            total          = total,
            status         = "Confirmed",
            statusEmoji    = "✅",
            buyerName      = "Me",
            buyerLocation  = "Karnataka",
            buyerPhone     = "",
            orderDate      = dateStr,
            category       = category,
            capacityStatus = capacityStatus
        )

        CoroutineScope(Dispatchers.IO).launch {
            try {
                AppDatabase.getInstance(applicationContext).orderDao().insertOrder(entity)
                withContext(Dispatchers.Main) {
                    binding.enquireButton.isEnabled = true
                    binding.enquireButton.text      = "🛒  Place Order"
                    AlertDialog.Builder(this@ProductDetailActivity)
                        .setTitle("✅ Order Placed!")
                        .setMessage("Product: $productName\nQuantity: $qty units\nTotal: ₹${total.toInt()}\n\nView it in 'My Orders'.")
                        .setPositiveButton("View My Orders") { _, _ -> finish() }
                        .setNegativeButton("Continue Shopping", null)
                        .show()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    binding.enquireButton.isEnabled = true
                    binding.enquireButton.text      = "🛒  Place Order"
                    AlertDialog.Builder(this@ProductDetailActivity)
                        .setTitle("❌ Save Failed")
                        .setMessage("Could not save order: ${e.message}")
                        .setPositiveButton("OK", null)
                        .show()
                }
            }
        }
    }
}
