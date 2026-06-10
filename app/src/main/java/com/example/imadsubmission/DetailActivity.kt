package com.example.imadsubmission

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.imadsubmission.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private val gearAdapter = GearAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Receive data from MainActivity
        val itemNames = intent.getStringArrayListExtra("itemNames") ?: arrayListOf()
        val categories = intent.getStringArrayListExtra("categories") ?: arrayListOf()
        val comments = intent.getStringArrayListExtra("comments") ?: arrayListOf()

        setupRecyclerView()
        populateChecklist(itemNames, categories, comments)
        setupBackButton()
    }

    private fun setupRecyclerView() {
        binding.detailRecycler.layoutManager = LinearLayoutManager(this)
        binding.detailRecycler.adapter = gearAdapter
    }

    private fun populateChecklist(
        itemNames: ArrayList<String>,
        categories: ArrayList<String>,
        comments: ArrayList<String>
    ) {
        val items = itemNames.mapIndexed { index, name ->
            GearItem(
                name = name,
                category = categories.getOrElse(index) { "" },
                comment = comments.getOrElse(index) { "" }
            )
        }
        gearAdapter.submitList(items)

        binding.checklistCount.text = "${items.size} item${if (items.size != 1) "s" else ""} packed"
    }

    private fun setupBackButton() {
        binding.backButton.setOnClickListener {
            Log.d("CampsiteCommander", "Returning to main screen")
            finish()
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
    }
}
