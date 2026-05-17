package com.mindmatrix.kutirakushala.ui.orders

import android.content.Intent
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView
import com.mindmatrix.kutirakushala.OrderDetailActivity
import com.mindmatrix.kutirakushala.R

class OrdersAdapter(private val orders: List<OrderModel>) :
    RecyclerView.Adapter<OrdersAdapter.OrderViewHolder>() {

    inner class OrderViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val card: MaterialCardView = view.findViewById(R.id.orderItemCard)
        val statusBar: View       = view.findViewById(R.id.orderStatusBar)
        val orderId: TextView     = view.findViewById(R.id.orderItemId)
        val badge: TextView       = view.findViewById(R.id.orderItemStatusBadge)
        val product: TextView     = view.findViewById(R.id.orderItemProduct)
        val total: TextView       = view.findViewById(R.id.orderItemTotal)
        val date: TextView        = view.findViewById(R.id.orderItemDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_order, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val o = orders[position]

        holder.orderId.text = "Order #${o.orderId}"
        holder.badge.text   = "${o.statusEmoji} ${o.status}"
        holder.product.text = "${o.productEmoji}  ${o.productName} × ${o.qty} units"
        holder.total.text   = "Total: ₹${o.total.toInt()}"
        holder.date.text    = "${o.orderDate} →"

        // Color-code by status
        val (barHex, bgHex, txtHex) = when (o.status) {
            "In Progress" -> Triple("#FF9800", "#FFF3E0", "#FF9800")
            "Completed"   -> Triple("#795548", "#EFEBE9", "#795548")
            else          -> Triple("#4CAF50", "#E8F5E9", "#4CAF50") // Confirmed
        }
        holder.statusBar.setBackgroundColor(Color.parseColor(barHex))
        holder.badge.setTextColor(Color.parseColor(txtHex))
        try { holder.badge.setBackgroundColor(Color.parseColor(bgHex)) } catch (_: Exception) {}

        holder.card.setOnClickListener {
            val ctx = holder.card.context
            Intent(ctx, OrderDetailActivity::class.java).apply {
                putExtra("orderId",     o.orderId)
                putExtra("product",     "${o.productEmoji} ${o.productName}")
                putExtra("qty",         o.qty)
                putExtra("unitPrice",   o.unitPrice)
                putExtra("total",       "₹${o.total.toInt()}")
                putExtra("status",      o.status)
                putExtra("statusEmoji", o.statusEmoji)
                putExtra("buyer",       o.buyerName)
                putExtra("buyerLoc",    o.buyerLocation)
                putExtra("orderDate",   o.orderDate)
                putExtra("buyerPhone",  o.buyerPhone)
                // Pass extended product details for detail view
                putExtra("productDesc",     o.productDesc)
                putExtra("category",        o.category)
                putExtra("capacityStatus",  o.capacityStatus)
            }.also { ctx.startActivity(it) }
        }
    }

    override fun getItemCount() = orders.size
}

data class OrderModel(
    val orderId:        String = "",
    val productName:    String = "",
    val productEmoji:   String = "📦",
    val productDesc:    String = "",
    val qty:            Int    = 0,
    val unitPrice:      Double = 0.0,
    val total:          Double = 0.0,
    val status:         String = "Confirmed",
    val statusEmoji:    String = "✅",
    val buyerName:      String = "",
    val buyerLocation:  String = "",
    val buyerPhone:     String = "",
    val orderDate:      String = "",
    val category:       String = "",
    val capacityStatus: String = ""
)
