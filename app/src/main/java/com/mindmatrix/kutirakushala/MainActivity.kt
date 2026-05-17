package com.mindmatrix.kutirakushala

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.mindmatrix.kutirakushala.databinding.ActivityMainBinding
import com.mindmatrix.kutirakushala.ui.home.HomeFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        // Initial Fragment
        if (savedInstanceState == null) {
            loadFragment(HomeFragment())
        }

        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    loadFragment(HomeFragment())
                    true
                }
                R.id.nav_search -> {
                    loadFragment(com.mindmatrix.kutirakushala.ui.search.SearchFragment())
                    true
                }
                R.id.nav_add -> {
                    loadFragment(com.mindmatrix.kutirakushala.ui.add.AddFragment())
                    true
                }
                R.id.nav_orders -> {
                    loadFragment(com.mindmatrix.kutirakushala.ui.orders.OrdersFragment())
                    true
                }
                R.id.nav_profile -> {
                    loadFragment(com.mindmatrix.kutirakushala.ui.profile.ProfileFragment())
                    true
                }
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}
