package com.example.deloitteprojat.Screns2

import android.graphics.Color
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.deloitteprojat.R
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry

class MyportFolioActivity : AppCompatActivity() {
    private lateinit var ivBack: ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_myport_folio)
        ivBack = findViewById(R.id.ivBack)
        ivBack.setOnClickListener {
            finish()
        }


        val pieChart = findViewById<PieChart>(R.id.pieChart)

        val entries = arrayListOf(
            PieEntry(45f, "Loans"),
            PieEntry(28f, "CASA"),
            PieEntry(15f, "Trade Finance"),
            PieEntry(8f, "Treasury"),
            PieEntry(4f, "Others")
        )

        val dataSet = PieDataSet(entries, "")

        dataSet.colors = listOf(
            Color.parseColor("#0D4BFF"),
            Color.parseColor("#2C7BFF"),
            Color.parseColor("#29C7E7"),
            Color.parseColor("#7A869A"),
            Color.parseColor("#C0C0C0")
        )

        pieChart.holeRadius = 55f
        pieChart.transparentCircleRadius = 60f
        pieChart.description.isEnabled = false
        pieChart.legend.isEnabled = false

        pieChart.data = PieData(dataSet)
        pieChart.invalidate()

    }
}