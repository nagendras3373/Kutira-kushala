package com.mindmatrix.kutirakushala

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.mindmatrix.kutirakushala.databinding.ActivityOnboardingBinding

class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding
    private lateinit var onboardingAdapter: OnboardingAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupOnboardingItems()
        
        binding.viewPager.adapter = onboardingAdapter
        
        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                if (position == onboardingAdapter.itemCount - 1) {
                    binding.nextButton.visibility = View.GONE
                    binding.skipButton.visibility = View.GONE
                    binding.getStartedButton.visibility = View.VISIBLE
                } else {
                    binding.nextButton.visibility = View.VISIBLE
                    binding.skipButton.visibility = View.VISIBLE
                    binding.getStartedButton.visibility = View.GONE
                }
            }
        })

        binding.nextButton.setOnClickListener {
            if (binding.viewPager.currentItem + 1 < onboardingAdapter.itemCount) {
                binding.viewPager.currentItem += 1
            }
        }

        binding.skipButton.setOnClickListener {
            navigateToLogin()
        }

        binding.getStartedButton.setOnClickListener {
            navigateToLogin()
        }
    }

    private fun setupOnboardingItems() {
        val items = listOf(
            OnboardingItem(
                "Empower Local Businesses",
                "Helping cottage industries grow digitally and build a professional identity.",
                android.R.drawable.ic_menu_gallery
            ),
            OnboardingItem(
                "Showcase Your Products",
                "Upload products and display your daily production capacity.",
                android.R.drawable.ic_menu_camera
            ),
            OnboardingItem(
                "Connect With Bulk Buyers",
                "Enable direct business communication and wholesale orders.",
                android.R.drawable.ic_menu_call
            )
        )
        onboardingAdapter = OnboardingAdapter(items)
    }

    private fun navigateToLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}

data class OnboardingItem(
    val title: String,
    val description: String,
    val imageResId: Int
)

class OnboardingAdapter(private val items: List<OnboardingItem>) :
    RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder>() {

    inner class OnboardingViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.slideImageView)
        val title: TextView = view.findViewById(R.id.slideTitleTextView)
        val description: TextView = view.findViewById(R.id.slideDescriptionTextView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnboardingViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_onboarding_slide, parent, false)
        return OnboardingViewHolder(view)
    }

    override fun onBindViewHolder(holder: OnboardingViewHolder, position: Int) {
        val item = items[position]
        holder.title.text = item.title
        holder.description.text = item.description
        holder.image.setImageResource(item.imageResId)
    }

    override fun getItemCount() = items.size
}
