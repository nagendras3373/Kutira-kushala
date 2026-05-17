package com.mindmatrix.kutirakushala.ui.add

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.FileProvider
import androidx.fragment.app.Fragment
import com.mindmatrix.kutirakushala.data.db.AppDatabase
import com.mindmatrix.kutirakushala.data.db.OrderEntity
import com.mindmatrix.kutirakushala.databinding.FragmentAddBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

class AddFragment : Fragment() {
    private var _binding: FragmentAddBinding? = null
    private val binding get() = _binding!!
    private var cameraImageUri: Uri? = null

    // Gallery picker
    private val galleryLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.data?.let { uri ->
                showImage(uri)
            }
        }
    }

    // Camera
    private val cameraLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            cameraImageUri?.let { showImage(it) }
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAddBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.imageUploadBox.setOnClickListener { showImageSourceDialog() }

        binding.addProductButton.setOnClickListener {
            val name = binding.productNameEditText.text.toString().trim()
            val desc = binding.productDescEditText.text.toString().trim()
            val price = binding.productPriceEditText.text.toString().trim()
            val qty = binding.productQtyEditText.text.toString().trim()

            if (name.isEmpty() || desc.isEmpty() || price.isEmpty() || qty.isEmpty()) {
                Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val capacity = when {
                binding.radioReady.isChecked -> "Ready to take orders"
                binding.radioWeek.isChecked  -> "Available this week"
                else                         -> "Production Full"
            }

            val priceVal = price.toDoubleOrNull() ?: 0.0
            val qtyVal   = qty.toIntOrNull() ?: 0
            val dateStr  = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
            val orderId  = UUID.randomUUID().toString().take(8).uppercase()

            val order = OrderEntity(
                orderId        = orderId,
                productName    = name,
                productEmoji   = "📦",
                productDesc    = desc,
                qty            = qtyVal,
                unitPrice      = priceVal,
                total          = priceVal * qtyVal,
                status         = "Confirmed",
                statusEmoji    = "✅",
                buyerName      = "Me",
                buyerLocation  = "Karnataka",
                buyerPhone     = "",
                orderDate      = dateStr,
                category       = "My Product",
                capacityStatus = capacity
            )

            // Save to Room on background thread
            CoroutineScope(Dispatchers.IO).launch {
                AppDatabase.getInstance(requireContext()).orderDao().insertOrder(order)
                withContext(Dispatchers.Main) {
                    Toast.makeText(context,
                        "✅ Product '$name' added!\nCapacity: $capacity",
                        Toast.LENGTH_LONG).show()
                    clearForm()
                }
            }
        }
    }

    private fun showImageSourceDialog() {
        val options = arrayOf("📷  Take Photo with Camera", "🖼️  Choose from Gallery")
        androidx.appcompat.app.AlertDialog.Builder(requireContext())
            .setTitle("Add Product Photo")
            .setItems(options) { _, which ->
                if (which == 0) openCamera() else openGallery()
            }.show()
    }

    private fun openCamera() {
        val imageFile = File(requireContext().cacheDir, "images").also { it.mkdirs() }
            .let { File(it, "product_${System.currentTimeMillis()}.jpg") }
        cameraImageUri = FileProvider.getUriForFile(
            requireContext(),
            "${requireContext().packageName}.provider",
            imageFile
        )
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE).apply {
            putExtra(MediaStore.EXTRA_OUTPUT, cameraImageUri)
        }
        cameraLauncher.launch(intent)
    }

    private fun openGallery() {
        val intent = Intent(Intent.ACTION_GET_CONTENT).apply { type = "image/*" }
        galleryLauncher.launch(intent)
    }

    private fun showImage(uri: Uri) {
        binding.productImagePreview.setImageURI(uri)
        binding.productImagePreview.visibility = View.VISIBLE
        binding.uploadPromptLayout.visibility = View.GONE
        binding.changePhotoLabel.visibility = View.VISIBLE
    }

    private fun clearForm() {
        binding.productNameEditText.text?.clear()
        binding.productDescEditText.text?.clear()
        binding.productPriceEditText.text?.clear()
        binding.productQtyEditText.text?.clear()
        binding.productImagePreview.visibility = View.GONE
        binding.uploadPromptLayout.visibility = View.VISIBLE
        binding.changePhotoLabel.visibility = View.GONE
        binding.radioReady.isChecked = true
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
