

package com.example.campsitecommander

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {

    companion object {
        private const val TAG = "CampsiteCommander"
    }

    // Layout containers
    private lateinit var splashLayout: LinearLayout
    private lateinit var mainLayout: ScrollView
    private lateinit var detailsLayout: ScrollView

    // Input fields
    private lateinit var editItemName: EditText
    private lateinit var editQuantity: EditText
    private lateinit var editComments: EditText
    private lateinit var spinnerCategory: Spinner

    // Display fields
    private lateinit var txtTotal: TextView
    private lateinit var txtDetails: TextView

    // Parallel arrays to store gear items
    private var itemNames = arrayOf("Tent", "Marshmallows", "Flashlight")
    private var categories = arrayOf("Shelter", "Food", "Safety")
    private var quantities = arrayOf("1", "3", "2")
    private var comments = arrayOf("4-person waterproof", "Mega size for S'mores", "Check AA batteries")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Initialize all layout views
        splashLayout = findViewById(R.id.splashLayout)
        mainLayout = findViewById(R.id.mainLayout)
        detailsLayout = findViewById(R.id.detailsLayout)

        txtTotal = findViewById(R.id.txtTotal)
        txtDetails = findViewById(R.id.txtDetails)

        editItemName = findViewById(R.id.editItemName)
        editQuantity = findViewById(R.id.editQuantity)
        editComments = findViewById(R.id.editComments)
        spinnerCategory = findViewById(R.id.spinnerCategory)

        // Set up category spinner with the existing categories
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, categories)
        spinnerCategory.adapter = adapter

        // Splash screen: show for 3 seconds (3000ms) then transition to main screen
        Handler(Looper.getMainLooper()).postDelayed({
            splashLayout.visibility = View.GONE
            mainLayout.visibility = View.VISIBLE
            Log.d(TAG, "Splash screen completed, now showing main screen")
        }, 3000)

        // Calculate and display total items packed using a FOR loop
        updateTotalItems()

        // Setup Add Gear button
        val bntAddGear = findViewById<Button>(R.id.bntAddGear)
        bntAddGear.setOnClickListener {
            addGear()
        }

        // Setup View Check List button
        val bntCheckList = findViewById<Button>(R.id.bntCheckList)
        bntCheckList.setOnClickListener {
            showChecklist()
        }

        // Setup Back to Base button (on detail screen)
        val bntBackToBase = findViewById<Button>(R.id.bntBackToBase)
        bntBackToBase.setOnClickListener {
            detailsLayout.visibility = View.GONE
            mainLayout.visibility = View.VISIBLE
            updateTotalItems()
            Log.d(TAG, "Returned to main screen from detail view")
        }

        // Splash auto-transitions after 3 seconds via Handler above
    }

    /**
     * Calculates the total number of items packed using a FOR loop
     * and updates the total text display.
     */
    private fun updateTotalItems() {
        var total = 0
        // FOR loop to count all items in the parallel arrays
        for (i in itemNames.indices) {
            total++
        }
        txtTotal.text = "Total Items Packed: $total"
        Log.d(TAG, "Total items calculated: $total")
    }

    /**
     * Validates input fields and appends a new gear item to the parallel arrays.
     * Shows a Toast if validation fails.
     */
    private fun addGear() {
        val name = editItemName.text.toString().trim()
        val qty = editQuantity.text.toString().trim()
        val comment = editComments.text.toString().trim()

        // Validate that item name and quantity are not empty
        if (name.isEmpty() || qty.isEmpty()) {
            Toast.makeText(this, "Please fill in gear name and Quantity", Toast.LENGTH_SHORT).show()
            Log.d(TAG, "Add Gear failed: missing name or quantity")
            return
        }

        // Get selected category from spinner
        val selectedCategory = spinnerCategory.selectedItem?.toString() ?: "Other"

        // Append new data to the parallel arrays
        itemNames += name
        categories += selectedCategory
        quantities += qty
        comments += comment

        // Clear input fields after adding
        editItemName.text.clear()
        editQuantity.text.clear()
        editComments.text.clear()

        Toast.makeText(this, "Gear added successfully!", Toast.LENGTH_SHORT).show()
        Log.d(TAG, "Added gear: $name, Category: $selectedCategory")
        updateTotalItems()
    }

    /**
     * Builds and displays the complete checklist from the parallel arrays
     * on the detail screen.
     */
    private fun showChecklist() {
        val sb = StringBuilder()

        // Use a FOR loop to iterate through all items
        for (i in itemNames.indices) {
            sb.append("Item ${i + 1}:\n")
            sb.append("  Name: ${itemNames[i]}\n")
            sb.append("  Category: ${categories[i]}\n")
            sb.append("  Qty: ${quantities[i]}\n")
            sb.append("  Notes: ${comments[i]}\n\n")
        }

        txtDetails.text = sb.toString()

        // Switch to detail screen
        mainLayout.visibility = View.GONE
        detailsLayout.visibility = View.VISIBLE
        Log.d(TAG, "Displaying detailed checklist with ${itemNames.size} items")
    }
}
