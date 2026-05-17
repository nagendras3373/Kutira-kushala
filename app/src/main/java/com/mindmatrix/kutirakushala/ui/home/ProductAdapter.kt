package com.mindmatrix.kutirakushala.ui.home

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.mindmatrix.kutirakushala.ProductDetailActivity
import com.mindmatrix.kutirakushala.R
import com.mindmatrix.kutirakushala.data.models.Product

class ProductAdapter(products: List<Product>) :
    RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    private val productList = products.toMutableList()

    fun updateList(newList: List<Product>) {
        productList.clear()
        productList.addAll(newList)
        notifyDataSetChanged()
    }

    inner class ProductViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.productNameTextView)
        val desc: TextView = view.findViewById(R.id.productDescTextView)
        val price: TextView = view.findViewById(R.id.productPriceTextView)
        val quantity: TextView = view.findViewById(R.id.productQuantityTextView)
        val image: ImageView = view.findViewById(R.id.productImageView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]
        holder.name.text = product.name
        holder.desc.text = product.description
        holder.price.text = "₹${product.wholesalePrice.toInt()}"
        holder.quantity.text = "Qty: ${product.availableQuantity}"

        if (product.imageResId != null) {
            holder.image.setImageResource(product.imageResId)
            holder.image.imageTintList = null
        } else {
            holder.image.setImageResource(android.R.drawable.ic_menu_camera)
        }

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, ProductDetailActivity::class.java).apply {
                putExtra("name",               product.name)
                putExtra("description",        product.description)
                putExtra("price",              product.wholesalePrice)
                putExtra("quantity",           product.availableQuantity)
                putExtra("category",           product.category)
                putExtra("capacityStatus",     product.availabilityStatus)
                if (product.imageResId != null) putExtra("imageResId", product.imageResId)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount() = productList.size
}
