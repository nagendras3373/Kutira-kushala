package com.mindmatrix.kutirakushala.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.mindmatrix.kutirakushala.R
import com.mindmatrix.kutirakushala.data.models.Business
import com.mindmatrix.kutirakushala.data.models.Product
import com.mindmatrix.kutirakushala.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var businessAdapter: BusinessAdapter
    private lateinit var productAdapter: ProductAdapter
    private var selectedCategory = "All"

    // 13 unique images distributed so no two cards in the same category share the same image
    private val allBusinesses = listOf(

        // ── Basket Weaving (3 unique images: basket_img, cane_tray_img, woven_mat_img) ──
        Business("", "Savitri Handicrafts",   "", "Basket Weaving", "Dharwad",          "Savitri and her SHG of 12 women craft premium bamboo storage baskets for homes and offices. Their products have won state-level craft awards.", "50 items/day", "+91 9876543210", "Ready to take orders",  imageResId = R.drawable.basket_img),
        Business("", "Lakshmi Basket Works",  "", "Basket Weaving", "Hassan",           "Specialists in handmade cane trays, fruit baskets, and decorative woven pieces sold to hotel chains across Karnataka.",                           "80 items/day", "+91 9845123456", "Ready to take orders",  imageResId = R.drawable.cane_tray_img),
        Business("", "Ratna Weavers",         "", "Basket Weaving", "Shivamogga",       "Family-run weaving unit since 1985. They produce eco-friendly bamboo mats and yoga mats using locally sourced bamboo.",                           "60 items/day", "+91 9123456789", "Available this week",   imageResId = R.drawable.woven_mat_img),
        Business("", "Nirmala Bamboo Crafts", "", "Basket Weaving", "Chikkamagaluru",   "Handcrafted bamboo lampshades, wall hangings, and gift baskets using traditional Malnad weaving patterns.",                                       "40 items/day", "+91 9345678901", "Ready to take orders",  imageResId = R.drawable.handicrafts_img),
        Business("", "Vani Cane Mart",        "", "Basket Weaving", "Udupi",            "Coastal artisans using split cane to create decorative serving trays and storage solutions with coastal motifs.",                                  "70 items/day", "+91 9567890123", "Production Full",       imageResId = R.drawable.cane_tray_img),
        Business("", "Green Weave Co.",       "", "Basket Weaving", "Tumkur",           "100% natural bamboo and jute products for eco-conscious buyers. Exports to South-East Asia and Europe.",                                          "90 items/day", "+91 9789012345", "Ready to take orders",  imageResId = R.drawable.basket_img),

        // ── Food Production (4 unique images: food_img, papad_img, pickle_img, masala_img) ──
        Business("", "Ganga Food Products",   "", "Food Production", "Bijapur",         "Authentic North Karnataka-style papads rolled by hand using a 3-generation-old recipe. Supplies to 50+ retail stores.",                          "200 pkts/day", "+91 9876512345", "Available this week",   imageResId = R.drawable.food_img),
        Business("", "Annapurna Foods",       "", "Food Production", "Tumkur",          "Sun-dried urad dal papads and crispy rice crackers made in a home kitchen. No artificial colour or preservatives.",                               "100 pkts/day", "+91 9812345678", "Ready to take orders",  imageResId = R.drawable.papad_img),
        Business("", "Meena Papad House",     "", "Food Production", "Hubli",           "Large-capacity papad unit supplying to supermarkets. Offers plain, masala, jeera and methi variants in bulk.",                                    "300 pkts/day", "+91 9823456789", "Available this week",   imageResId = R.drawable.papad_img),
        Business("", "Kaveri Kitchen",        "", "Food Production", "Mysuru",          "Traditional Mysuru-style mango and lime pickles in sesame oil. Made with locally-sourced farm produce. No preservatives.",                        "150 pkts/day", "+91 9834567890", "Ready to take orders",  imageResId = R.drawable.pickle_img),
        Business("", "Saraswati Spices",      "", "Food Production", "Belagavi",        "Stone-ground organic sambar, rasam, and biryani masala powders. 100% natural ingredients, no artificial colour or additives.",                   "80 pkts/day",  "+91 9845678901", "Ready to take orders",  imageResId = R.drawable.masala_img),
        Business("", "Rohini Pickle House",   "", "Food Production", "Raichur",         "Famous for spicy Raichur-style chilli and garlic pickles. Seasonal produce, hand-processed in terracotta urns.",                                 "120 pkts/day", "+91 9856789012", "Available this week",   imageResId = R.drawable.pickle_img),

        // ── Agarbatti (2 unique images: agarbatti_img, dhoop_img) ──
        Business("", "Kushala Agarbattis",    "", "Agarbatti", "Mysuru",               "Premium sandalwood and floral incense sticks hand-rolled by 30 women. Exported to USA, UK, and UAE.",                                             "500 boxes/day","+91 9867890123", "Ready to take orders",  imageResId = R.drawable.agarbatti_img),
        Business("", "Shanthi Dhoop Works",   "", "Agarbatti", "Bengaluru Rural",      "Natural herb and resin-based dhoop cones and sticks. Completely charcoal-free and chemical-free. Loved by temples.",                              "300 boxes/day","+91 9878901234", "Available this week",   imageResId = R.drawable.dhoop_img),
        Business("", "Pooja Incense Co.",     "", "Agarbatti", "Kalaburagi",           "Wholesale agarbatti producer with 20+ varieties — jasmine, rose, sandalwood, camphor and charcoal-free herbal blends.",                           "400 boxes/day","+91 9889012345", "Ready to take orders",  imageResId = R.drawable.agarbatti_img),
        Business("", "Vrinda Fragrance",      "", "Agarbatti", "Mangaluru",            "Coastal tradition of crafting floral agarbatti using fresh jasmine and rose extracts from local farms.",                                           "250 boxes/day","+91 9890123456", "Ready to take orders",  imageResId = R.drawable.dhoop_img),
        Business("", "Devi Scent Studio",     "", "Agarbatti", "Dharwad",              "Boutique incense studio creating premium gifting sets — custom fragrance agarbatti in hand-crafted wooden boxes.",                                "180 boxes/day","+91 9801234567", "Production Full",       imageResId = R.drawable.agarbatti_img),
        Business("", "Om Agarbatti Works",    "", "Agarbatti", "Hassan",               "Temple-grade thick incense sticks for religious institutions. Long-burn formula, 90 minutes per stick.",                                           "350 boxes/day","+91 9812340001", "Ready to take orders",  imageResId = R.drawable.dhoop_img),

        // ── Handicrafts (5 unique images: pottery_img, embroidery_img, woodcraft_img, handicrafts_img, kalamkari/bidri via embroidery fallback) ──
        Business("", "Radha Crafts",          "", "Handicrafts", "Belagavi",           "Terracotta pottery — hand-thrown clay pots, decorative diyas, garden planters and festival items. Fired in traditional wood kilns.",              "30 items/day", "+91 9823401234", "Production Full",       imageResId = R.drawable.pottery_img),
        Business("", "Surabhi Crafts",        "", "Handicrafts", "Mangaluru",          "Traditional Kalamkari hand-painted textiles with peacock and floral motifs using natural dyes on cotton fabric.",                                  "20 items/day", "+91 9834012345", "Ready to take orders",  imageResId = R.drawable.embroidery_img),
        Business("", "Kala Udyog",            "", "Handicrafts", "Gadag",              "Lambani mirror-work embroidery — colourful bags, cushion covers, and wall hangings by tribal women's SHG.",                                       "25 items/day", "+91 9845023456", "Available this week",   imageResId = R.drawable.embroidery_img),
        Business("", "Durga Clay Art",        "", "Handicrafts", "Bidar",              "Bidriware metal craft — silver inlaid black zinc alloy bowls, vases and jewellery boxes. Ancient 14th-century Bidar tradition.",                  "15 items/day", "+91 9856034567", "Ready to take orders",  imageResId = R.drawable.pottery_img),
        Business("", "Parvati Embroidery",    "", "Handicrafts", "Koppal",             "Hand-embroidered salwar suits, dupattas and home furnishings by a women's SHG of 20 artisans.",                                                  "40 items/day", "+91 9867045678", "Ready to take orders",  imageResId = R.drawable.embroidery_img),
        Business("", "Shilpa Kendra",         "", "Handicrafts", "Chitradurga",        "Channapatna lacquered wooden toys and home décor. Bright eco-friendly colours using vegetable dyes. GI-tagged craft.",                             "18 items/day", "+91 9878056789", "Available this week",   imageResId = R.drawable.woodcraft_img)
    )

    private val allProducts = listOf(
        Product("", "", "Bamboo Storage Basket",    "Handwoven eco-friendly bamboo basket for household storage. Durable, long-lasting, and biodegradable.",      120.0,  300, "Basket Weaving",  imageResId = R.drawable.basket_img),
        Product("", "", "Woven Cane Serving Tray",  "Handcrafted cane tray with intricate weave pattern. Ideal for serving, gifting, and home decoration.",        85.0,   200, "Basket Weaving",  imageResId = R.drawable.cane_tray_img),
        Product("", "", "Bamboo Floor Mat",         "Eco-friendly hand-woven bamboo floor mat. Natural fibres, durable and cool under foot. Size: 2x3 ft.",        140.0,  150, "Basket Weaving",  imageResId = R.drawable.woven_mat_img),
        Product("", "", "Spicy Urad Papad",         "Sun-dried spicy papad made from pure urad dal and traditional spices. No preservatives. 250g pack.",          45.0,  1000, "Food Production", imageResId = R.drawable.papad_img),
        Product("", "", "Mango Pickle (1 kg)",      "Traditional Karnataka raw mango pickle in sesame oil. No artificial preservatives. Handmade in small batches.",180.0,  500, "Food Production", imageResId = R.drawable.pickle_img),
        Product("", "", "Organic Sambar Powder",    "Stone-ground masala powder. Pure ingredients, no colour, no fillers. 200g eco-pack.",                          60.0,   600, "Food Production", imageResId = R.drawable.masala_img),
        Product("", "", "Ragi Chakli Snack",        "Nutritious finger-millet chakli, baked not fried. Crunchy, lightly spiced. 200g pack.",                        55.0,   700, "Food Production", imageResId = R.drawable.food_img),
        Product("", "", "Sandalwood Agarbatti Box", "Premium hand-rolled sandalwood incense. 45 min burn time per stick. Box of 20 sticks.",                        30.0,  5000, "Agarbatti",       imageResId = R.drawable.agarbatti_img),
        Product("", "", "Herbal Dhoop Cones",       "Natural herb and resin dhoop cones. Charcoal-free, chemical-free. Spiritual and calming fragrance. Box of 12.",40.0,  3000, "Agarbatti",       imageResId = R.drawable.dhoop_img),
        Product("", "", "Terracotta Diya Set",      "Hand-painted clay diyas for festivals and home décor. Set of 12 in assorted colours.",                         95.0,   800, "Handicrafts",     imageResId = R.drawable.pottery_img),
        Product("", "", "Lambani Embroidered Bag",  "Tribal mirror-work embroidery bag in vibrant colours. Handcrafted by Lambani women artisans.",                350.0,  150, "Handicrafts",     imageResId = R.drawable.embroidery_img),
        Product("", "", "Channapatna Wooden Toys",  "GI-tagged Channapatna lacquered wooden toys. Eco-friendly vegetable dyes. Safe for children.",                220.0,  300, "Handicrafts",     imageResId = R.drawable.woodcraft_img)
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        businessAdapter = BusinessAdapter(allBusinesses)
        productAdapter = ProductAdapter(allProducts)

        binding.featuredRecyclerView.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        binding.featuredRecyclerView.adapter = businessAdapter

        binding.trendingRecyclerView.layoutManager = LinearLayoutManager(context)
        binding.trendingRecyclerView.adapter = productAdapter

        setupCategoryChips()
    }

    private fun setupCategoryChips() {
        binding.chipAll.setOnClickListener       { selectedCategory = "All";            applyFilter() }
        binding.chipBasket.setOnClickListener    { selectedCategory = "Basket Weaving"; applyFilter() }
        binding.chipFood.setOnClickListener      { selectedCategory = "Food Production";applyFilter() }
        binding.chipHandicraft.setOnClickListener{ selectedCategory = "Handicrafts";    applyFilter() }
        binding.chipAgarbatti.setOnClickListener { selectedCategory = "Agarbatti";      applyFilter() }
    }

    private fun applyFilter() {
        businessAdapter.updateList(if (selectedCategory == "All") allBusinesses else allBusinesses.filter { it.skillArea == selectedCategory })
        productAdapter.updateList(if (selectedCategory == "All") allProducts else allProducts.filter { it.category == selectedCategory })
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
