package com.mindmatrix.kutirakushala.ui.orders

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.mindmatrix.kutirakushala.data.db.AppDatabase
import com.mindmatrix.kutirakushala.data.db.OrderEntity
import com.mindmatrix.kutirakushala.databinding.FragmentOrdersBinding

class OrdersFragment : Fragment() {
    private var _binding: FragmentOrdersBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentOrdersBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.ordersRecyclerView.layoutManager = LinearLayoutManager(context)

        showLoading()

        // Observe Room LiveData — updates instantly whenever a new order is inserted
        AppDatabase.getInstance(requireContext())
            .orderDao()
            .getAllOrdersLive()
            .observe(viewLifecycleOwner) { entities ->
                if (_binding == null) return@observe
                if (entities.isNullOrEmpty()) {
                    showEmpty()
                } else {
                    showOrders(entities)
                }
            }
    }

    private fun showLoading() {
        binding.ordersProgressBar.visibility  = View.VISIBLE
        binding.ordersRecyclerView.visibility = View.GONE
        binding.emptyOrdersView.visibility    = View.GONE
    }

    private fun showOrders(entities: List<OrderEntity>) {
        val orders = entities.map { e ->
            OrderModel(
                orderId       = e.orderId,
                productName   = e.productName,
                productEmoji  = e.productEmoji,
                productDesc   = e.productDesc,
                qty           = e.qty,
                unitPrice     = e.unitPrice,
                total         = e.total,
                status        = e.status,
                statusEmoji   = e.statusEmoji,
                buyerName     = e.buyerName,
                buyerLocation = e.buyerLocation,
                buyerPhone    = e.buyerPhone,
                orderDate     = e.orderDate,
                category      = e.category,
                capacityStatus = e.capacityStatus
            )
        }
        binding.ordersProgressBar.visibility  = View.GONE
        binding.emptyOrdersView.visibility    = View.GONE
        binding.ordersRecyclerView.adapter    = OrdersAdapter(orders)
        binding.ordersRecyclerView.visibility = View.VISIBLE
    }

    private fun showEmpty() {
        binding.ordersProgressBar.visibility  = View.GONE
        binding.ordersRecyclerView.visibility = View.GONE
        binding.emptyOrdersView.visibility    = View.VISIBLE
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
