package com.example.imadsubmission

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.imadsubmission.databinding.ActivityMainBinding
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val gearAdapter = GearAdapter()

    // Initial gear arrays as specified in pseudocode
    private val itemNames = mutableListOf("Tent", "Marshmallows", "Flashlight")
    private val categories = mutableListOf("Shelter", "Food", "First Aid")
    private val comments = mutableListOf(
        "4-person waterproof",
        "Mega size for S'mores",
        "Check AA batteries"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupClickListeners()
        refreshGearList()
        calculateTotalItems()
    }

    private fun setupRecyclerView() {
        binding.gearList.layoutManager = LinearLayoutManager(this)
        binding.gearList.adapter = gearAdapter
    }

    private fun setupClickListeners() {
        // Add Gear button
        binding.buttonAdd.setOnClickListener {
            showAddGearDialog()
        }

        // View Detailed Checklist button
        binding.buttonChecklist.setOnClickListener {
            Log.d("CampsiteCommander", "Opening detailed checklist")
            val intent = Intent(this, DetailActivity::class.java)
            intent.putStringArrayListExtra("itemNames", ArrayList(itemNames))
            intent.putStringArrayListExtra("categories", ArrayList(categories))
            intent.putStringArrayListExtra("comments", ArrayList(comments))
            startActivity(intent)
        }
    }

    private fun refreshGearList() {
        val items = itemNames.mapIndexed { index, name ->
            GearItem(
                name = name,
                category = categories.getOrElse(index) { "" },
                comment = comments.getOrElse(index) { "" }
            )
        }
        gearAdapter.submitList(items)
    }

    private fun calculateTotalItems() {
        var totalItems = 0
        for (item in itemNames) {
            totalItems++
        }
        binding.totalItemsCount.text = totalItems.toString()
    }

    private fun showAddGearDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_gear, null)
        val nameInput = dialogView.findViewById<TextInputEditText>(R.id.input_name)
        val categoryInput = dialogView.findViewById<TextInputEditText>(R.id.input_category)
        val commentInput = dialogView.findViewById<TextInputEditText>(R.id.input_comment)

        AlertDialog.Builder(this)
            .setTitle(R.string.add_new_gear)
            .setView(dialogView)
            .setPositiveButton(R.string.add) { _, _ ->
                val name = nameInput.text?.toString()?.trim() ?: ""
                val category = categoryInput.text?.toString()?.trim() ?: ""
                val comment = commentInput.text?.toString()?.trim() ?: ""

                if (name.isEmpty() || category.isEmpty() || comment.isEmpty()) {
                    Toast.makeText(this, R.string.please_complete_fields, Toast.LENGTH_SHORT).show()
                } else {
                    itemNames.add(name)
                    categories.add(category)
                    comments.add(comment)

                    Toast.makeText(this, R.string.gear_added, Toast.LENGTH_SHORT).show()
                    Log.d("CampsiteCommander", "New gear item added")

                    refreshGearList()
                    calculateTotalItems()
                }
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }
}
