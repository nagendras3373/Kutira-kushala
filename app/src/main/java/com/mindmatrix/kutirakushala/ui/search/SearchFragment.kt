package com.mindmatrix.kutirakushala.ui.search

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.chip.Chip
import com.mindmatrix.kutirakushala.R
import com.mindmatrix.kutirakushala.data.models.Business
import com.mindmatrix.kutirakushala.ui.home.BusinessAdapter
import com.mindmatrix.kutirakushala.databinding.FragmentSearchBinding

class SearchFragment : Fragment() {
    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    private val allBusinesses = listOf(
        Business("","Savitri Handicrafts",   "","Basket Weaving","Dharwad",        "","50 items/day", "+91 9876543210","Ready to take orders", imageResId = R.drawable.basket_img),
        Business("","Lakshmi Basket Works",  "","Basket Weaving","Hassan",         "","80 items/day", "+91 9845123456","Ready to take orders", imageResId = R.drawable.cane_tray_img),
        Business("","Ratna Weavers",         "","Basket Weaving","Shivamogga",     "","60 items/day", "+91 9123456789","Available this week",  imageResId = R.drawable.woven_mat_img),
        Business("","Nirmala Bamboo Crafts", "","Basket Weaving","Chikkamagaluru", "","40 items/day", "+91 9345678901","Ready to take orders", imageResId = R.drawable.handicrafts_img),
        Business("","Vani Cane Mart",        "","Basket Weaving","Udupi",          "","70 items/day", "+91 9567890123","Production Full",      imageResId = R.drawable.cane_tray_img),
        Business("","Green Weave Co.",       "","Basket Weaving","Tumkur",         "","90 items/day", "+91 9789012345","Ready to take orders", imageResId = R.drawable.basket_img),
        Business("","Ganga Food Products",   "","Food Production","Bijapur",       "","200 pkts/day","+91 9876512345","Available this week",   imageResId = R.drawable.food_img),
        Business("","Annapurna Foods",       "","Food Production","Tumkur",        "","100 pkts/day","+91 9812345678","Ready to take orders",  imageResId = R.drawable.papad_img),
        Business("","Meena Papad House",     "","Food Production","Hubli",         "","300 pkts/day","+91 9823456789","Available this week",   imageResId = R.drawable.papad_img),
        Business("","Kaveri Kitchen",        "","Food Production","Mysuru",        "","150 pkts/day","+91 9834567890","Ready to take orders",  imageResId = R.drawable.pickle_img),
        Business("","Saraswati Spices",      "","Food Production","Belagavi",      "","80 pkts/day", "+91 9845678901","Ready to take orders",  imageResId = R.drawable.masala_img),
        Business("","Rohini Pickle House",   "","Food Production","Raichur",       "","120 pkts/day","+91 9856789012","Available this week",   imageResId = R.drawable.pickle_img),
        Business("","Kushala Agarbattis",    "","Agarbatti","Mysuru",              "","500 boxes/day","+91 9867890123","Ready to take orders", imageResId = R.drawable.agarbatti_img),
        Business("","Shanthi Dhoop Works",   "","Agarbatti","Bengaluru Rural",     "","300 boxes/day","+91 9878901234","Available this week",  imageResId = R.drawable.dhoop_img),
        Business("","Pooja Incense Co.",     "","Agarbatti","Kalaburagi",          "","400 boxes/day","+91 9889012345","Ready to take orders", imageResId = R.drawable.agarbatti_img),
        Business("","Vrinda Fragrance",      "","Agarbatti","Mangaluru",           "","250 boxes/day","+91 9890123456","Ready to take orders", imageResId = R.drawable.dhoop_img),
        Business("","Devi Scent Studio",     "","Agarbatti","Dharwad",             "","180 boxes/day","+91 9801234567","Production Full",      imageResId = R.drawable.agarbatti_img),
        Business("","Om Agarbatti Works",    "","Agarbatti","Hassan",              "","350 boxes/day","+91 9812340001","Ready to take orders", imageResId = R.drawable.dhoop_img),
        Business("","Radha Crafts",          "","Handicrafts","Belagavi",          "","30 items/day", "+91 9823401234","Production Full",      imageResId = R.drawable.pottery_img),
        Business("","Surabhi Crafts",        "","Handicrafts","Mangaluru",         "","20 items/day", "+91 9834012345","Ready to take orders", imageResId = R.drawable.embroidery_img),
        Business("","Kala Udyog",            "","Handicrafts","Gadag",             "","25 items/day", "+91 9845023456","Available this week",  imageResId = R.drawable.embroidery_img),
        Business("","Durga Clay Art",        "","Handicrafts","Bidar",             "","15 items/day", "+91 9856034567","Ready to take orders", imageResId = R.drawable.pottery_img),
        Business("","Parvati Embroidery",    "","Handicrafts","Koppal",            "","40 items/day", "+91 9867045678","Ready to take orders", imageResId = R.drawable.embroidery_img),
        Business("","Shilpa Kendra",         "","Handicrafts","Chitradurga",       "","18 items/day", "+91 9878056789","Available this week",  imageResId = R.drawable.woodcraft_img)
    )

    private lateinit var adapter: BusinessAdapter
    private var selectedCategory = "All"
    private var searchQuery = ""

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = BusinessAdapter(allBusinesses)
        binding.searchResultsRecyclerView.layoutManager = LinearLayoutManager(context)
        binding.searchResultsRecyclerView.adapter = adapter

        // Search text filter
        binding.searchEditText.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                searchQuery = s.toString().trim()
                applyFilters()
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // Chip filters
        binding.chipAll.setOnClickListener { selectedCategory = "All"; applyFilters() }
        binding.chipBasket.setOnClickListener { selectedCategory = "Basket Weaving"; applyFilters() }
        binding.chipFood.setOnClickListener { selectedCategory = "Food Production"; applyFilters() }
        binding.chipHandicraft.setOnClickListener { selectedCategory = "Handicrafts"; applyFilters() }
        binding.chipAgarbatti.setOnClickListener { selectedCategory = "Agarbatti"; applyFilters() }
    }

    private fun applyFilters() {
        val filtered = allBusinesses.filter { business ->
            val matchesCategory = selectedCategory == "All" || business.skillArea == selectedCategory
            val matchesSearch = searchQuery.isEmpty() ||
                business.name.contains(searchQuery, ignoreCase = true) ||
                business.skillArea.contains(searchQuery, ignoreCase = true) ||
                business.location.contains(searchQuery, ignoreCase = true)
            matchesCategory && matchesSearch
        }
        adapter.updateList(filtered)
        binding.resultCountTextView.text = "${filtered.size} result(s) found"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
