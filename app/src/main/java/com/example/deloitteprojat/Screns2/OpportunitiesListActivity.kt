package com.example.deloitteprojat.Screns2

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Base64
import android.util.Log
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.deloitteprojat.R
import com.example.deloitteprojat.adapters.OpportunityAdapter
import com.example.deloitteprojat.localData.SharedPrifrence
import com.example.deloitteprojat.responce.OpportunitiesResponse
import com.example.deloitteprojat.responce.OpportunityItem
import com.example.deloitteprojat.retrofit.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class OpportunitiesListActivity : AppCompatActivity() {

    private lateinit var sharedPrifrence: SharedPrifrence
    private lateinit var rvLeads: RecyclerView
    private lateinit var opportunityAdapter: OpportunityAdapter
    private lateinit var progres: ProgressBar
    private lateinit var searchView: SearchView

    private var opportunityList = ArrayList<OpportunityItem>()
    private var filteredList = ArrayList<OpportunityItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_opportunities)

        sharedPrifrence = SharedPrifrence(this)

        progres = findViewById(R.id.progres)
        rvLeads = findViewById(R.id.rvLeads)
        searchView = findViewById(R.id.searchLead)

        opportunityAdapter = OpportunityAdapter(filteredList) { item ->

            Toast.makeText(
                this,
                item.Name ?: "",
                Toast.LENGTH_SHORT
            ).show()
        }

        rvLeads.layoutManager = LinearLayoutManager(this)
        rvLeads.adapter = opportunityAdapter

        val userName = sharedPrifrence.getUsername()
        val password = sharedPrifrence.getPassword()

        val credentials = "$userName:$password"

        loadOpportunities(credentials)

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

            filteredList.addAll(opportunityList)

        } else {

            opportunityList.forEach { item ->

                if (
                    item.Name?.contains(text, true) == true ||
                    item.OptyNumber?.contains(text, true) == true ||
                    item.TargetPartyName?.contains(text, true) == true ||
                    item.BranchID_c?.contains(text, true) == true
                ) {
                    filteredList.add(item)
                }
            }
        }

        opportunityAdapter.notifyDataSetChanged()
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun loadOpportunities(credentials: String) {

        progres.visibility = View.VISIBLE

        val authHeader = "Basic " +
                Base64.encodeToString(
                    credentials.toByteArray(),
                    Base64.NO_WRAP
                )

        RetrofitClient.apiService.Opportunities(authHeader)
            .enqueue(object : Callback<OpportunitiesResponse> {

                override fun onResponse(
                    call: Call<OpportunitiesResponse>,
                    response: Response<OpportunitiesResponse>
                ) {

                    progres.visibility = View.GONE

                    if (response.isSuccessful && response.body() != null) {

                        opportunityList.clear()
                        filteredList.clear()

                     
                        response.body()?.items?.let { items ->
                            opportunityList.addAll(items)
                        }

                        filteredList.addAll(opportunityList)

                        opportunityAdapter.notifyDataSetChanged()

                    } else {

                        Toast.makeText(
                            this@OpportunitiesListActivity,
                            "Response Failed : ${response.code()}",
                            Toast.LENGTH_SHORT
                        ).show()

                        Log.e(
                            "OPPORTUNITY_API",
                            response.errorBody()?.string()
                                ?: "Unknown Error"
                        )
                    }
                }

                override fun onFailure(
                    call: Call<OpportunitiesResponse>,
                    t: Throwable
                ) {

                    progres.visibility = View.GONE

                    Toast.makeText(
                        this@OpportunitiesListActivity,
                        t.message ?: "Unknown Error",
                        Toast.LENGTH_LONG
                    ).show()

                    Log.e(
                        "OPPORTUNITY_API",
                        t.message ?: "Error"
                    )
                }
            })
    }
}