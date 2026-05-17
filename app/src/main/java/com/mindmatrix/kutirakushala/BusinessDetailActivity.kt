package com.mindmatrix.kutirakushala

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.mindmatrix.kutirakushala.databinding.ActivityBusinessDetailBinding

class BusinessDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBusinessDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBusinessDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra("name") ?: "Business"
        val skill = intent.getStringExtra("skill") ?: ""
        val location = intent.getStringExtra("location") ?: "Karnataka"
        val capacity = intent.getStringExtra("capacity") ?: "50/day"
        val status = intent.getStringExtra("status") ?: "Ready to take orders"
        val description = intent.getStringExtra("description") ?: "A skilled cottage industry producing high-quality artisanal products."
        val pricing = intent.getStringExtra("pricing") ?: "Wholesale pricing available on request."
        val phone = intent.getStringExtra("phone") ?: "+91 98765 43210"
        val imageResId = intent.getIntExtra("imageResId", -1)

        binding.detailName.text = name
        binding.detailCategoryBadge.text = skill
        binding.detailLocation.text = location
        binding.detailCapacity.text = capacity
        binding.detailStatus.text = status
        binding.detailDescription.text = description
        binding.detailPricing.text = pricing

        if (imageResId != -1) {
            binding.detailHeroImage.setImageResource(imageResId)
            binding.detailHeroImage.imageTintList = null
        }

        binding.backButton.setOnClickListener { finish() }

        binding.callButton.setOnClickListener {
            val callIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))
            startActivity(callIntent)
        }

        binding.whatsappButton.setOnClickListener {
            try {
                val number = phone.replace(" ", "").replace("+", "")
                val uri = Uri.parse("https://wa.me/$number")
                startActivity(Intent(Intent.ACTION_VIEW, uri))
            } catch (e: Exception) {
                Toast.makeText(this, "WhatsApp not installed", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
