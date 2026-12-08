package com.example.deloitteprojat.Screns2

import android.app.AlertDialog
import android.os.Bundle
import android.util.Base64
import android.util.Log
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.deloitteprojat.R
import com.example.deloitteprojat.localData.SharedPrifrence
import com.example.deloitteprojat.request.CreateOpportunityRequest
import com.example.deloitteprojat.responce.OpportunityResponse
import com.example.deloitteprojat.retrofit.RetrofitClient
import com.example.deloitteprojat.room.AppDatabase
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CreateOpportunitiesActivity : AppCompatActivity() {
    private var selectedPartyId: Long = 0
    private lateinit var ivBack: ImageView
    private lateinit var create: Button
    private lateinit var sharedPrifrence: SharedPrifrence

//    private lateinit var etOpportunityName: TextInputEditText
//    private lateinit var etAccountName: TextInputEditText
//    private lateinit var etRevenue: TextInputEditText
//    private lateinit var etSalesStage: AutoCompleteTextView
//    private lateinit var etCloseDate: TextInputEditText
//    private lateinit var etProbability: TextInputEditText
//    private lateinit var etDescription: TextInputEditText

    private lateinit var etOpportunityName: TextInputEditText
    private lateinit var etAccountName: MaterialAutoCompleteTextView
    private lateinit var etRevenue: TextInputEditText
    private lateinit var etSalesStage: MaterialAutoCompleteTextView
    private lateinit var etCloseDate: MaterialAutoCompleteTextView
    private lateinit var etProbability: MaterialAutoCompleteTextView
    private lateinit var etEffectiveDate: TextInputEditText
    private lateinit var etDescription: TextInputEditText

    private lateinit var deloitte_db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_opportunities)

        sharedPrifrence = SharedPrifrence(this)
        deloitte_db = AppDatabase.getInstance(this)

        ivBack = findViewById(R.id.ivBack)
        create = findViewById(R.id.btnCreateOpportunity)

        etOpportunityName = findViewById(R.id.etOpportunityName)
        etAccountName = findViewById(R.id.etAccountName)
        etRevenue = findViewById(R.id.etRevenue)
        etSalesStage = findViewById(R.id.etSalesStage)
        etCloseDate = findViewById(R.id.etCloseDate)
        etProbability = findViewById(R.id.etProbability)
        etDescription = findViewById(R.id.etDescription)

        ivBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        val ownerPartyId = sharedPrifrence.getOwnerPartyId()
        val ownerName = sharedPrifrence.getOwnerName()

        val BUId = sharedPrifrence.getBUId()
        val BUName = sharedPrifrence.getBUName()
        etSalesStage.setText(BUName)

        etAccountName.inputType = 0
        etAccountName.isFocusable = false
        etAccountName.setOnClickListener {  showAccount() }

        create.setOnClickListener {

            val userName = sharedPrifrence.getUsername()
            val password = sharedPrifrence.getPassword()

            val credentials = "$userName:$password"

            val opportunityName =
                etOpportunityName.text.toString().trim()

            val accountName =
                etAccountName.text.toString().trim()

            val revenue =
                etRevenue.text.toString().trim()

            val salesStage =
                etSalesStage.text.toString().trim()

            val closeDate =
                etCloseDate.text.toString().trim()

            val probability =
                etProbability.text.toString().trim()

            val description =
                etDescription.text.toString().trim()



            val request = CreateOpportunityRequest(
                Name = opportunityName,
                TargetPartyId = selectedPartyId.toString(),
                CurrencyCode = "INR",
                BranchID_c = "CHENNAI",
                PrimaryOrganizationId = BUId,
                SalesMethodId = "300000094094927",
                EffectiveDate = closeDate
            )

            createOpportunity(credentials, request)
        }
    }

    private fun createOpportunity(
        credentials: String,
        request: CreateOpportunityRequest
    ) {

        val authHeader = "Basic " +
                Base64.encodeToString(
                    credentials.toByteArray(),
                    Base64.NO_WRAP
                )

        RetrofitClient.apiService.CreateOpportunities(
            authHeader,
            request
        ).enqueue(object : Callback<OpportunityResponse> {

            override fun onResponse(
                call: Call<OpportunityResponse>,
                response: Response<OpportunityResponse>
            ) {

                if (response.isSuccessful &&
                    response.body() != null
                ) {

                    Log.d(
                        "CREATE_OPTY",
                        response.body().toString()
                    )

                    showSuccessDialog(
                        "Opportunity Created Successfully"
                    )

                } else {

                    val errorMsg =
                        response.errorBody()?.string()
                            ?: "Opportunity Creation Failed"

                    Log.e(
                        "CREATE_OPTY",
                        errorMsg
                    )

                    showFailureDialog(errorMsg)
                }
            }

            override fun onFailure(
                call: Call<OpportunityResponse>,
                t: Throwable
            ) {

                Log.e(
                    "CREATE_OPTY",
                    t.message ?: "Unknown Error"
                )

                showFailureDialog(
                    t.message ?: "Network Error"
                )
            }
        })
    }

    private fun showSuccessDialog(message: String) {

        val dialogView = layoutInflater.inflate(
            R.layout.dialog_result,
            null
        )

        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .setCancelable(false)
            .create()

        dialogView.findViewById<ImageView>(R.id.imgStatus)
            .setImageResource(
                android.R.drawable.checkbox_on_background
            )

        dialogView.findViewById<TextView>(R.id.txtTitle).text =
            "Success"

        dialogView.findViewById<TextView>(R.id.txtMessage).text =
            message

        dialogView.findViewById<Button>(R.id.btnOk)
            .setOnClickListener {
                dialog.dismiss()
                finish()
            }

        dialog.show()
    }

    private fun showFailureDialog(message: String) {

        val dialogView = layoutInflater.inflate(
            R.layout.dialog_result,
            null
        )

        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .create()

        dialogView.findViewById<ImageView>(R.id.imgStatus)
            .setImageResource(
                android.R.drawable.ic_delete
            )

        dialogView.findViewById<TextView>(R.id.txtTitle).text =
            "Failed"

        dialogView.findViewById<TextView>(R.id.txtMessage).text =
            message

        dialogView.findViewById<Button>(R.id.btnOk)
            .setOnClickListener {
                dialog.dismiss()
            }

        dialog.show()
    }


    private fun showAccount() {

        CoroutineScope(Dispatchers.IO).launch {

            val accounts = deloitte_db.appDao().getAccounts()

            val accountMap = LinkedHashMap<String, Long>()

            accounts.forEach { account ->

                val name = account.partyUniqueName ?: ""

                if (name.isNotEmpty()) {
                    accountMap[name] = account.partyId
                }
            }

            withContext(Dispatchers.Main) {

                val items = accountMap.keys.toTypedArray()

                AlertDialog.Builder(this@CreateOpportunitiesActivity)
                    .setTitle("Select Account")
                    .setItems(items) { dialog, which ->

                        val selectedName = items[which]

                        selectedPartyId = accountMap[selectedName] ?: 0L

                        etAccountName.setText(selectedName, false)

                        Log.d(
                            "SELECTED_ACCOUNT",
                            "Name: $selectedName, PartyId: $selectedPartyId"
                        )

                        dialog.dismiss()
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
            }
        }
    }

}