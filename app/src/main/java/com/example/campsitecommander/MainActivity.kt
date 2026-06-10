package com.example.campsitecommander

import android.content.Intent
import android.os.Bundle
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
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.campsitecommander.ui.theme.CampsiteCommanderTheme

class MainActivity : ComponentActivity() {

    private lateinit var splashLayout: LinearLayout
    private lateinit var mainLayout: ScrollView
    private lateinit var detailsLayout: ScrollView

    private lateinit var editItemName: EditText

    private lateinit var editQuality: EditText
    private lateinit var editComments: EditText
    private lateinit var spinnerCategory: : Spinner

    private lateinit var txtTotal: TextView
    private lateinit var txtDetails: TextView

    private var itemNames = arrayOf("Tent", "Marshmallows", "Flashlight", "")
    private var category = arrayOf("Shelter", "Food", "Safety","")
    private var quantities = intArrayOf(1, 3, 2, 0)
    private var comments = arrayOf("4-person waterproof", "For S'mores", "Check batteries",""
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

           splashLayout = findViewById(R.id.splashLayout)
        mainLayout =findViewById(R.id.mainLayout)
        detailsLayout = findViewById(R.id.detailsLayout)

        txtTotal = findViewById(R.id.txtTotal)
        txtDetails = findViewById(R.id.txtDetails)

        editItemName = findViewById(R.id.editItemName)
        editQuality = findViewById(R.id.editQuantity)
        editComments = findViewById(R.id.editComments)
        spinnerCategory= findViewById(R.id.spinnerCategory)

        val adapter = ArrayAdapter(this,android.R.layout.simple_spinner_dropdown_item,category)
        spinnerCategory.adapter = adapter

        handler(looper.getMainLooper()).postDelayed({
            splashLayout.visibility = View.GONE
            mainLayout.visibility = View.VISIBLE
        },300)

        val bntAddGear = findViewById<Button>(R.id.bntAddGear)
        bntAddGear.setOnClickListener {
            if (editItemName.text.isEmpty() || editQuality.text.isEmpty())
                Toast.makeText(this,"Please fill in gear name and Quantity", Toast.LENGTH_SHORT).show()
        }else if





