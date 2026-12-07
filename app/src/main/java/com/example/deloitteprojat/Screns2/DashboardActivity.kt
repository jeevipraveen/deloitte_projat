package com.example.deloitteprojat.Screns2

import android.content.Intent
import android.os.Bundle
import android.util.Base64
import android.util.Log
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.deloitteprojat.R
import com.example.deloitteprojat.localData.SharedPrifrence
import com.example.deloitteprojat.request.DashboardApiCall
import com.example.deloitteprojat.responce.BusinessUnitResponce
import com.example.deloitteprojat.retrofit.RetrofitClient
import com.example.deloitteprojat.screens.CreatLeadActivity
import com.example.deloitteprojat.screens.MoreMenuActivity
import com.example.deloitteprojat.screens.NotificationActivity
import com.example.deloitteprojat.screens.ServiceQulaityActivity
import com.example.deloitteprojat.viewModel.DashboardViewModel
import com.google.android.material.bottomnavigation.BottomNavigationView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DashboardActivity : AppCompatActivity() {
    private lateinit var viewModel: DashboardViewModel
    private lateinit var bottomNavigation: BottomNavigationView
    private lateinit var imgNotification: ImageView
    private lateinit var imgSearch: ImageView
    private lateinit var meeting: LinearLayout
    private lateinit var addlead: LinearLayout
    private lateinit var logservice: LinearLayout
    private lateinit var newnote: LinearLayout
    private lateinit var sharedPrifrence: SharedPrifrence

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard2)


        initViews()
        clickListeners()

        sharedPrifrence = SharedPrifrence(this)

        val userName = sharedPrifrence.getUsername()
        val password = sharedPrifrence.getPassword()

        val credentials = "$userName:$password"

        apicallsDashboard(credentials)

        imgNotification.setOnClickListener {
            startActivity(Intent(this, NotificationActivity::class.java))
            true

        }
        imgSearch.setOnClickListener {
            startActivity(Intent(this, SerachActivity::class.java))
            true

        }

//        viewModel = ViewModelProvider(this)[DashboardViewModel::class.java]
//
//
//        viewModel.getDashboard().observe(this) { response ->

                // Update UI here
                // txtLeads.text = response.totalLeads.toString()
                // txtTasks.text = response.totalTasks.toString()
//            }
    }
    private fun initViews() {
        bottomNavigation = findViewById(R.id.bottomNav)
        imgNotification = findViewById(R.id.imgNotification)
        addlead = findViewById(R.id.addLead)
        meeting = findViewById(R.id.imgMeeting)
        logservice = findViewById(R.id.logservice)
        newnote = findViewById(R.id.note)
        imgSearch = findViewById(R.id.imgSearch)

        requireNotNull(bottomNavigation) {
            "bottomNavigation not found in activity_dashboard2.xml"
        }

        requireNotNull(imgNotification) {
            "imgNotification not found in activity_dashboard2.xml"
        }
    }
//    fun apicallsDashboard(credentials: String){
//        val authHeader = "Basic " +
//                Base64.encodeToString(
//                    credentials.toByteArray(),
//                    Base64.NO_WRAP
//                )
//        DashboardApiCall(this).loadMasterData(authHeader)
//
//
//        RetrofitClient.apiService.getbusnesId(authHeader)
//            .enqueue(object : Callback<BusinessUnitResponce> {
//
//                override fun onResponse(
//                    call: Call<BusinessUnitResponce>,
//                    response: Response<BusinessUnitResponce>
//                ) {
//                    if (response.isSuccessful) {
//
//                        val businessUnit = response.body()?.items
//                            ?.firstOrNull { it.DefaultBUFlag == 1L }
//
//                        businessUnit?.let {
//
//                            // Save Business Unit
//                            sharedPrifrence.saveBusinessUnit(it.BUId, it.BUName)
//
//                            // Read saved values
//                            val buId = sharedPrifrence.getBUId()
//                            val buName = sharedPrifrence.getBUName()
//
//                            Log.d("BU_DATA", "BUId: $buId")
//                            Log.d("BU_DATA", "BUName: $buName")
//                        } ?: run {
//                            Log.e("BUSINESS_UNIT", "Default Business Unit not found")
//                        }
//
//                    } else {
//                        Log.e(
//                            "BUSINESS_UNIT",
//                            "API Error: ${response.code()} ${response.message()}"
//                        )
//                    }
//                }
//
//                override fun onFailure(
//                    call: Call<BusinessUnitResponce>,
//                    t: Throwable
//                ) {
//                    Log.e(
//                        "BUSINESS_UNIT",
//                        "API Failure: ${t.message}",
//                        t
//                    )
//                }
//            })
//    }



    fun apicallsDashboard(credentials: String) {

        val authHeader = "Basic " + Base64.encodeToString(
            credentials.toByteArray(Charsets.UTF_8),
            Base64.NO_WRAP
        )

        // Load master data
        DashboardApiCall(this).loadMasterData(authHeader)

        // Get Business Unit API

        RetrofitClient.apiService.getbusnesId(authHeader)
            .enqueue(object : Callback<BusinessUnitResponce> {

                override fun onResponse(
                    call: Call<BusinessUnitResponce>,
                    response: Response<BusinessUnitResponce>
                ) {

                    if (!response.isSuccessful) {
                        Log.e("BU_API", "API Error: ${response.code()}")
                        return
                    }

                    val items = response.body()?.items

                    if (items.isNullOrEmpty()) {
                        Log.e("BU_API", "Business Unit list empty")
                        return
                    }

                    // Find default BU (Boolean true)
                    val businessUnit = items.firstOrNull {
                        it.DefaultBUFlag
                    }

                    if (businessUnit != null) {

                        // Save BU details
                        sharedPrifrence.saveBusinessUnit(
                            businessUnit.BUId,
                            businessUnit.BUName
                        )

                        // Verify saved data
                        Log.d("BU_DATA", "BUId: ${sharedPrifrence.getBUId()}")
                        Log.d("BU_DATA", "BUName: ${sharedPrifrence.getBUName()}")

                    } else {
                        Log.e("BU_API", "Default Business Unit not found")
                    }
                }

                override fun onFailure(
                    call: Call<BusinessUnitResponce>,
                    t: Throwable
                ) {
                    Log.e("BU_API", "API Failure: ${t.message}", t)
                }
            })

    }

    private fun clickListeners() {
        meeting.setOnClickListener {
            startActivity(Intent(this, MeattingDetailsActivity::class.java))
        }
        addlead.setOnClickListener {
            startActivity(Intent(this, CreatLeadActivity::class.java))
        }
        logservice.setOnClickListener {
            startActivity(Intent(this, MyportFolioActivity::class.java))
        }
        bottomNavigation.setOnItemSelectedListener {

            when (it.itemId) {

                R.id.nav_home -> {
                    true
                }

                R.id.nav_customer -> {
                    startActivity(Intent(this, Customer360Activity2::class.java))
                    true
                }

                R.id.nav_lead -> {
                    startActivity(Intent(this, LeadListActivity::class.java))
                    true
                }

                R.id.nav_service -> {
                    startActivity(Intent(this, ServiceQulaityActivity::class.java))
                    true
                }

                R.id.nav_more -> {
                    startActivity(Intent(this, MoreMenuActivity::class.java))
                    true
                }

                else -> false
            }
        }
    }
    override fun onResume() {
        super.onResume()
        bottomNavigation.selectedItemId = R.id.nav_home
    }
}