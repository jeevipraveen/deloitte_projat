package com.example.deloitteprojat.Screns2

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Base64
import android.util.Log
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.deloitteprojat.R
import com.example.deloitteprojat.adapter.LeadAdapter
import com.example.deloitteprojat.localData.SharedPrifrence
import com.example.deloitteprojat.model.LeadModel
import com.example.deloitteprojat.responce.LeadResponse
import com.example.deloitteprojat.retrofit.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.time.OffsetDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import androidx.appcompat.widget.SearchView

class LeadListActivity : AppCompatActivity() {

    private lateinit var sharedPrifrence: SharedPrifrence
    private lateinit var rvLeads: RecyclerView
    private lateinit var leadAdapter: LeadAdapter
    private lateinit var progres: ProgressBar
    private lateinit var searchView: SearchView

    private var leadList = ArrayList<LeadModel>()
    private var filteredList = ArrayList<LeadModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lead_list)

        sharedPrifrence = SharedPrifrence(this)

        progres = findViewById(R.id.progres)
        rvLeads = findViewById(R.id.rvLeads)
        searchView = findViewById(R.id.searchLead)

        leadAdapter = LeadAdapter(filteredList)

        rvLeads.layoutManager = LinearLayoutManager(this)
        rvLeads.adapter = leadAdapter

        val userName = sharedPrifrence.getUsername()
        val password = sharedPrifrence.getPassword()

        val credentials = "$userName:$password"

        loadLeads(credentials)

        searchView.setOnQueryTextListener(
            object : SearchView.OnQueryTextListener {

                override fun onQueryTextSubmit(query: String?): Boolean {
                    filterData(query ?: "")
                    return true
                }

                override fun onQueryTextChange(newText: String?): Boolean {
                    filterData(newText ?: "")
                    return true
                }
            }
        )
    }

    private fun filterData(text: String) {

        filteredList.clear()

        if (text.isEmpty()) {

            filteredList.addAll(leadList)

        } else {

            leadList.forEach { lead ->

                if (
                    lead.leadName.contains(text, true) ||
                    lead.leadNumber.contains(text, true) ||
                    lead.leadSource.contains(text, true) ||
                    lead.location.contains(text, true)
                ) {
                    filteredList.add(lead)
                }
            }
        }

        leadAdapter.notifyDataSetChanged()
    }

    @SuppressLint("NewApi")
    fun formatDate(dateString: String): String {

        return try {

            val inputDate = OffsetDateTime.parse(dateString)

            val indiaTime =
                inputDate.atZoneSameInstant(ZoneId.of("Asia/Kolkata"))

            val formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm a")

            indiaTime.format(formatter)

        } catch (e: Exception) {

            dateString
        }
    }

    private fun loadLeads(credentials: String) {

        progres.visibility = View.VISIBLE

        val authHeader = "Basic " +
                Base64.encodeToString(
                    credentials.toByteArray(),
                    Base64.NO_WRAP
                )

        RetrofitClient.apiService.Lead(authHeader)
            .enqueue(object : Callback<LeadResponse> {

                override fun onResponse(
                    call: Call<LeadResponse>,
                    response: Response<LeadResponse>
                ) {

                    progres.visibility = View.GONE

                    if (response.isSuccessful && response.body() != null) {

                        leadList.clear()
                        filteredList.clear()

                        response.body()?.items?.forEach { item ->

                            leadList.add(
                                LeadModel(
                                    item.leadName ?: "",
                                    item.leadNumber ?: "",
                                    item.StatusCode ?: "",
                                    (item.leadSource ?: "").toString(),
                                    formatDate(item.CreationDate ?: ""),
                                    item.priority ?: "",
                                    item.city ?: ""
                                )
                            )
                        }

                        filteredList.addAll(leadList)

                        leadAdapter.notifyDataSetChanged()

                    } else {

                        Toast.makeText(
                            this@LeadListActivity,
                            "Response Failed : ${response.code()}",
                            Toast.LENGTH_SHORT
                        ).show()

                        Log.e(
                            "LEAD_API",
                            response.errorBody()?.string()
                                ?: "Unknown Error"
                        )
                    }
                }

                override fun onFailure(
                    call: Call<LeadResponse>,
                    t: Throwable
                ) {

                    progres.visibility = View.GONE

                    Toast.makeText(
                        this@LeadListActivity,
                        t.message ?: "Unknown Error",
                        Toast.LENGTH_LONG
                    ).show()

                    Log.e(
                        "LEAD_API",
                        t.message ?: "Error"
                    )
                }
            })
    }
}