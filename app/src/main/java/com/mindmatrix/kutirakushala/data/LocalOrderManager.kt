package com.mindmatrix.kutirakushala.data

import android.content.Context
import com.mindmatrix.kutirakushala.ui.orders.OrderModel
import org.json.JSONArray
import org.json.JSONObject

object LocalOrderManager {
    private const val PREFS_NAME = "kutirakushala_orders"
    private const val KEY_ORDERS = "saved_orders_json"

    fun saveOrder(context: Context, order: OrderModel) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val currentOrders = getOrders(context).toMutableList()
        currentOrders.add(0, order) // Add to top
        
        val jsonArray = JSONArray()
        for (o in currentOrders) {
            val obj = JSONObject()
            obj.put("orderId", o.orderId)
            obj.put("productName", o.productName)
            obj.put("productEmoji", o.productEmoji)
            obj.put("productDesc", o.productDesc)
            obj.put("qty", o.qty)
            obj.put("unitPrice", o.unitPrice)
            obj.put("total", o.total)
            obj.put("status", o.status)
            obj.put("statusEmoji", o.statusEmoji)
            obj.put("buyerName", o.buyerName)
            obj.put("buyerLocation", o.buyerLocation)
            obj.put("buyerPhone", o.buyerPhone)
            obj.put("orderDate", o.orderDate)
            obj.put("category", o.category)
            obj.put("capacityStatus", o.capacityStatus)
            jsonArray.put(obj)
        }
        
        prefs.edit().putString(KEY_ORDERS, jsonArray.toString()).apply()
    }

    fun getOrders(context: Context): List<OrderModel> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_ORDERS, null) ?: return emptyList()
        
        val list = mutableListOf<OrderModel>()
        try {
            val jsonArray = JSONArray(json)
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                list.add(OrderModel(
                    orderId = obj.optString("orderId", ""),
                    productName = obj.optString("productName", ""),
                    productEmoji = obj.optString("productEmoji", "📦"),
                    productDesc = obj.optString("productDesc", ""),
                    qty = obj.optInt("qty", 0),
                    unitPrice = obj.optDouble("unitPrice", 0.0),
                    total = obj.optDouble("total", 0.0),
                    status = obj.optString("status", "Confirmed"),
                    statusEmoji = obj.optString("statusEmoji", "✅"),
                    buyerName = obj.optString("buyerName", ""),
                    buyerLocation = obj.optString("buyerLocation", ""),
                    buyerPhone = obj.optString("buyerPhone", ""),
                    orderDate = obj.optString("orderDate", ""),
                    category = obj.optString("category", ""),
                    capacityStatus = obj.optString("capacityStatus", "")
                ))
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return list
    }
    
    fun clearOrders(context: Context) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit().clear().apply()
    }
}
