package com.mindmatrix.kutirakushala.ui.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.mindmatrix.kutirakushala.LoginActivity
import com.mindmatrix.kutirakushala.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Load user info from Firebase
        val currentUser = auth.currentUser
        binding.profileEmailTextView.text = currentUser?.email ?: ""

        currentUser?.uid?.let { uid ->
            db.collection("users").document(uid).get().addOnSuccessListener { doc ->
                if (doc.exists()) {
                    binding.profileNameTextView.text = doc.getString("name") ?: "User"
                    binding.profileRoleTextView.text = doc.getString("role") ?: "Entrepreneur"
                }
            }
            // Load existing business profile
            db.collection("businesses").document(uid).get().addOnSuccessListener { doc ->
                if (doc.exists()) {
                    val bizName  = doc.getString("name") ?: ""
                    val skill    = doc.getString("skillArea") ?: ""
                    val location = doc.getString("location") ?: ""
                    val capacity = doc.getString("dailyCapacity") ?: ""
                    val contact  = doc.getString("contactNumber") ?: ""
                    updateViewMode(bizName, skill, location, capacity, contact)
                }
            }
        }

        // Pencil → switch to edit mode
        binding.editProfileButton.setOnClickListener { switchToEditMode() }
        // Cancel → back to view mode
        binding.cancelEditButton.setOnClickListener { switchToViewMode() }

        // Save
        binding.saveProfileButton.setOnClickListener {
            val bizName  = binding.businessNameEditText.text.toString().trim()
            val skill    = binding.skillAreaEditText.text.toString().trim()
            val location = binding.locationEditText.text.toString().trim()
            val capacity = binding.capacityEditText.text.toString().trim()
            val contact  = binding.contactEditText.text.toString().trim()

            if (bizName.isEmpty() || skill.isEmpty()) {
                Toast.makeText(context, "Business Name and Skill are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val uid = auth.currentUser?.uid ?: return@setOnClickListener
            val data = hashMapOf("name" to bizName, "skillArea" to skill,
                "location" to location, "dailyCapacity" to capacity,
                "contactNumber" to contact, "ownerId" to uid)

            db.collection("businesses").document(uid).set(data)
                .addOnSuccessListener {
                    Toast.makeText(context, "✅ Business profile saved!", Toast.LENGTH_SHORT).show()
                    updateViewMode(bizName, skill, location, capacity, contact)
                    switchToViewMode()
                }
                .addOnFailureListener { e ->
                    Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                }
        }

        // Logout
        binding.logoutButton.setOnClickListener {
            auth.signOut()
            startActivity(Intent(activity, LoginActivity::class.java))
            activity?.finish()
        }
    }

    private fun switchToEditMode() {
        // Pre-fill edit fields from view labels
        binding.businessNameEditText.setText(binding.viewBusinessName.text.toString().takeIf { it != "—" } ?: "")
        binding.skillAreaEditText.setText(binding.viewSkillArea.text.toString().takeIf { it != "—" } ?: "")
        binding.locationEditText.setText(binding.viewLocation.text.toString().takeIf { it != "—" } ?: "")
        binding.capacityEditText.setText(binding.viewCapacity.text.toString().takeIf { it != "—" } ?: "")
        binding.contactEditText.setText(binding.viewContact.text.toString().takeIf { it != "—" } ?: "")

        binding.viewModeCard.visibility = View.GONE
        binding.editModeCard.visibility = View.VISIBLE
    }

    private fun switchToViewMode() {
        binding.editModeCard.visibility = View.GONE
        binding.viewModeCard.visibility = View.VISIBLE
    }

    private fun updateViewMode(bizName: String, skill: String, location: String, capacity: String, contact: String) {
        binding.viewBusinessName.text = bizName.ifEmpty { "—" }
        binding.viewSkillArea.text    = skill.ifEmpty { "—" }
        binding.viewLocation.text     = location.ifEmpty { "—" }
        binding.viewCapacity.text     = capacity.ifEmpty { "—" }
        binding.viewContact.text      = contact.ifEmpty { "—" }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
