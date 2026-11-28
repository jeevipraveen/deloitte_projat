package com.example.deloitteprojat.Screns2

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.deloitteprojat.R
import com.example.deloitteprojat.adapters.ServiceRequestAdapter
import com.example.deloitteprojat.model.ServiceRequestModel

class ServiceRequestActivity2 : AppCompatActivity() {

    private lateinit var ivBack: ImageView
    private lateinit var rvServiceRequests: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service_request2)

        ivBack = findViewById(R.id.ivBack)

        rvServiceRequests = findViewById(R.id.rvServiceRequests)
        ivBack.setOnClickListener {
            finish()
        }
        val requestList = arrayListOf(

            ServiceRequestModel(
                "Trade Transaction Failure",
                "#SR-2456",
                "TMB Industries Ltd.",
                "SLA: 6 hrs",
                "High"
            ),

            ServiceRequestModel(
                "Digital Banking Access Issue",
                "#SR-2467",
                "Global Exports Pvt Ltd.",
                "SLA: 1 day",
                "Medium"
            ),

            ServiceRequestModel(
                "Account Statement Delay",
                "#SR-2480",
                "ABC Manufacturing",
                "SLA: 2 days",
                "Medium"
            ),

            ServiceRequestModel(
                "Cheque Clearing Status",
                "#SR-2465",
                "Tata Motors Ltd.",
                "SLA: 4 days",
                "Low"
            )

        )

        rvServiceRequests.layoutManager =
            LinearLayoutManager(this)

        rvServiceRequests.adapter =
            ServiceRequestAdapter(requestList)
    }

}