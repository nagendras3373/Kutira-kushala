package com.mindmatrix.kutirakushala.ui.home

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.mindmatrix.kutirakushala.BusinessDetailActivity
import com.mindmatrix.kutirakushala.R
import com.mindmatrix.kutirakushala.data.models.Business

class BusinessAdapter(businesses: List<Business>) :
    RecyclerView.Adapter<BusinessAdapter.BusinessViewHolder>() {

    private val businessList = businesses.toMutableList()

    fun updateList(newList: List<Business>) {
        businessList.clear()
        businessList.addAll(newList)
        notifyDataSetChanged()
    }

    inner class BusinessViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.businessNameTextView)
        val skill: TextView = view.findViewById(R.id.businessSkillTextView)
        val capacity: TextView = view.findViewById(R.id.businessCapacityTextView)
        val image: ImageView = view.findViewById(R.id.businessImageView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BusinessViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_business, parent, false)
        return BusinessViewHolder(view)
    }

    override fun onBindViewHolder(holder: BusinessViewHolder, position: Int) {
        val business = businessList[position]
        holder.name.text = business.name
        holder.skill.text = business.skillArea
        holder.capacity.text = "${business.dailyCapacity} • ${business.availabilityStatus}"

        if (business.imageResId != null) {
            holder.image.setImageResource(business.imageResId)
            holder.image.imageTintList = null
        } else {
            holder.image.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, BusinessDetailActivity::class.java).apply {
                putExtra("name", business.name)
                putExtra("skill", business.skillArea)
                putExtra("location", business.location)
                putExtra("capacity", business.dailyCapacity)
                putExtra("status", business.availabilityStatus)
                putExtra("description", business.description.ifEmpty {
                    "A skilled ${business.skillArea} cottage industry producing high-quality artisanal products from ${business.location}, Karnataka."
                })
                putExtra("pricing", "Wholesale orders: Contact for bulk pricing\nMinimum order: 50 units\nDelivery: Pan-Karnataka")
                putExtra("phone", business.contactNumber.ifEmpty { "+91 98765 43210" })
                if (business.imageResId != null) putExtra("imageResId", business.imageResId)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount() = businessList.size
}
