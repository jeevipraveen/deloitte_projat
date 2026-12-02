package com.example.deloitteprojat.screens

import android.app.AlertDialog
import android.os.Bundle
import android.util.Base64
import android.util.Log
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.deloitteprojat.R
import com.example.deloitteprojat.localData.SharedPrifrence
import com.example.deloitteprojat.request.LeadRequest
import com.example.deloitteprojat.responce.CreateLeadResponse
import com.example.deloitteprojat.retrofit.RetrofitClient
import com.google.android.material.textfield.TextInputEditText
import android.widget.AutoCompleteTextView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CreatLeadActivity : AppCompatActivity() {

    private lateinit var ivBack: ImageView
    private lateinit var create: Button
    private lateinit var sharedPrifrence: SharedPrifrence


    private lateinit var etName: TextInputEditText

    private lateinit var etStatusCode: AutoCompleteTextView
    private lateinit var etOwnerId: AutoCompleteTextView
    private lateinit var etBusinessUnitId: AutoCompleteTextView
    private lateinit var etCustomerIdC: AutoCompleteTextView
    private lateinit var etCustomerId: AutoCompleteTextView
    private lateinit var etChannel: AutoCompleteTextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_creat_lead)

        sharedPrifrence = SharedPrifrence(this)

        ivBack = findViewById(R.id.ivBack)
        create = findViewById(R.id.create1)

        etName = findViewById(R.id.name)
        etStatusCode = findViewById(R.id.status_code)
        etOwnerId = findViewById(R.id.ownerid)
        etBusinessUnitId = findViewById(R.id.busnesid)
        etCustomerIdC = findViewById(R.id.customerid_c)
        etCustomerId = findViewById(R.id.customerid)
        etChannel = findViewById(R.id.Channel)

        ivBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        create.setOnClickListener {

            val userName = sharedPrifrence.getUsername()
            val password = sharedPrifrence.getPassword()

            val credentials = "$userName:$password"

            val request = LeadRequest(
                LeadCreatedFor_c = "Account",
                StatusCode = etStatusCode.text.toString(),
                OwnerId = etOwnerId.text.toString(),
                BusinessUnitId = etBusinessUnitId.text.toString(),
                CustomerID_c = etCustomerIdC.text.toString(),
                ChannelType = etChannel.text.toString(),
                Name = etName.text.toString(),
                CustomerId = etCustomerId.text.toString()
            )

            createLead(credentials, request)
        }
    }

    private fun createLead(
        credentials: String,
        request: LeadRequest
    ) {

        val authHeader = "Basic " +
                Base64.encodeToString(
                    credentials.toByteArray(),
                    Base64.NO_WRAP
                )

        RetrofitClient.apiService.CreateLead(
            authHeader,
            request
        ).enqueue(object : Callback<CreateLeadResponse> {

            override fun onResponse(
                call: Call<CreateLeadResponse>,
                response: Response<CreateLeadResponse>
            ) {

                if (response.isSuccessful && response.body() != null) {

                    val lead = response.body()!!

                    Log.d("CREATE_LEAD", "Lead ID: ${lead.LeadId}")
                    Log.d("CREATE_LEAD", "Lead Number: ${lead.LeadNumber}")
                    Log.d("CREATE_LEAD", "Lead Name: ${lead.Name}")

                    showSuccessDialog(lead.LeadNumber)

                } else {

                    val errorMsg = response.errorBody()?.string()
                        ?: "Lead Creation Failed"

                    Log.e("CREATE_LEAD", errorMsg)

                    showFailureDialog(errorMsg)
                }
            }

            override fun onFailure(
                call: Call<CreateLeadResponse>,
                t: Throwable
            ) {

                Log.e(
                    "CREATE_LEAD",
                    t.message ?: "Unknown Error"
                )

                showFailureDialog(
                    t.message ?: "Network Error"
                )
            }
        })
    }

    private fun showSuccessDialog(leadNumber: String) {

        val dialogView = layoutInflater.inflate(
            R.layout.dialog_result,
            null
        )

        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .setCancelable(false)
            .create()

        dialogView.findViewById<ImageView>(R.id.imgStatus)
            .setImageResource(android.R.drawable.checkbox_on_background)

        dialogView.findViewById<TextView>(R.id.txtTitle)
            .text = "Success"

        dialogView.findViewById<TextView>(R.id.txtMessage)
            .text = "Lead Created Successfully\n\nLead Number : $leadNumber"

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
            .setImageResource(android.R.drawable.ic_delete)

        dialogView.findViewById<TextView>(R.id.txtTitle)
            .text = "Failed"

        dialogView.findViewById<TextView>(R.id.txtMessage)
            .text = message

        dialogView.findViewById<Button>(R.id.btnOk)
            .setOnClickListener {
                dialog.dismiss()
            }

        dialog.show()
    }
}