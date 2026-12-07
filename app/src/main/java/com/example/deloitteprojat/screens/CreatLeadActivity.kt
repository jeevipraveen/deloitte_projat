package com.example.deloitteprojat.screens

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Base64
import android.util.Log
import android.widget.ArrayAdapter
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
import android.widget.EditText
import android.widget.ListView
import androidx.lifecycle.lifecycleScope
import com.example.deloitteprojat.room.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CreatLeadActivity : AppCompatActivity() {

    private lateinit var ivBack: ImageView
    private var selectedPartyId: Long = 0


    private lateinit var create: Button
    private lateinit var sharedPrifrence: SharedPrifrence


    private lateinit var etName: TextInputEditText

    private lateinit var etStatusCode: AutoCompleteTextView
    private lateinit var etOwnerId: AutoCompleteTextView
    private lateinit var etBusinessUnitId: AutoCompleteTextView
    private lateinit var etCustomerIdC: AutoCompleteTextView
    private lateinit var etCustomerId: AutoCompleteTextView
    private lateinit var etChannel: AutoCompleteTextView
    private lateinit var deloitte_db: AppDatabase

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
        deloitte_db = AppDatabase.getInstance(this)
        loadCustomers()

        val ownerPartyId = sharedPrifrence.getOwnerPartyId()
        val ownerName = sharedPrifrence.getOwnerName()

        etOwnerId.setText(ownerName)
        ivBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        etCustomerId.inputType = 0
        etCustomerId.isFocusable = false

        etCustomerId.setOnClickListener {
            showCustomerDialog()
        }

        create.setOnClickListener {

            val userName = sharedPrifrence.getUsername()
            val password = sharedPrifrence.getPassword()


            val credentials = "$userName:$password"

            val request = LeadRequest(
                LeadCreatedFor_c = "Account",
                StatusCode = etStatusCode.text.toString(),
                OwnerId = ownerPartyId,
                BusinessUnitId = etBusinessUnitId.text.toString(),
                CustomerID_c ="",
                ChannelType = etChannel.text.toString(),//LookupCode
                Name = etName.text.toString(),
                CustomerId = selectedPartyId.toString()
//                CustomerId = etCustomerId.text.toString()
            )

            createLead(credentials, request)
        }


        // Channel Selection Dialog
        etChannel.inputType = 0
        etChannel.isFocusable = false
        etChannel.isClickable = true

        etChannel.setOnClickListener {

            showChanlType()
        }


//        etChannel.setOnClickListener {
//
//            val items = arrayOf(
//                "COOL",
//                "WARM",
//                "HOT"
//            )
//
//            AlertDialog.Builder(this)
//                .setTitle("Select Channel")
//                .setItems(items) { _, which ->
//                    etChannel.setText(items[which], false)
//                }
//                .show()
//        }



    }
    private fun loadCustomers(){

        CoroutineScope(Dispatchers.IO).launch {

            val accounts = deloitte_db.appDao().getAccounts()
            val contacts = deloitte_db.appDao().getContacts()

            val customerMap = LinkedHashMap<String, Long>()

            // Accounts
            accounts.forEach { account ->

                val name = account.partyUniqueName ?: ""

                if (name.isNotEmpty() && !customerMap.containsKey(name)) {
                    customerMap[name] = account.partyId
                }
            }

            // Contacts
            contacts.forEach { contact ->

                val name = contact.contactUniqueName ?: ""

                if (name.isNotEmpty() && !customerMap.containsKey(name)) {
                    customerMap[name] = contact.partyId
                }
            }

            withContext(Dispatchers.Main) {

                val customerNames = customerMap.keys.toList()

                val adapter = ArrayAdapter(
                    this@CreatLeadActivity,
                    android.R.layout.simple_dropdown_item_1line,
                    customerNames
                )

                etCustomerId.setAdapter(adapter)

                etCustomerId.setOnClickListener {
                    etCustomerId.showDropDown()
                }

                etCustomerId.setOnItemClickListener { _, _, position, _ ->

                    val selectedName = customerNames[position]

                    selectedPartyId = customerMap[selectedName] ?: 0

                    etCustomerId.setText(
                        selectedName,
                        false
                    )
                }
            }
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

//    private fun showCustomerDialog() {
//
//        CoroutineScope(Dispatchers.IO).launch {
//
//            val accounts = deloitte_db.appDao().getAccounts()
//
//            withContext(Dispatchers.Main) {
//
//                val customerNames = accounts.map {
//                    it.partyUniqueName ?: ""
//                }.toTypedArray()
//
//                AlertDialog.Builder(this@CreatLeadActivity)
//                    .setTitle("Select Customer")
//                    .setItems(customerNames) { _, position ->
//
//                        val selectedCustomer = accounts[position]
//
//                        selectedPartyId  = selectedCustomer.partyId
//
//                        etCustomerId.setText(
//                            selectedCustomer.partyUniqueName,
//                            false
//                        )
//
//
//                    }
//                    .show()
//            }
//        }
//    }


//    @SuppressLint("MissingInflatedId")
//    private fun showCustomerDialog() {
//        CoroutineScope(Dispatchers.IO).launch {
//
//            val accounts = deloitte_db.appDao().getAccounts()
//
//            withContext(Dispatchers.Main) {
//
//                val customerNames = accounts.map {
//                    it.partyUniqueName ?: ""
//                }
//
//                val dialogView = layoutInflater.inflate(
//                    R.layout.dialog_search_customer,
//                    null
//                )
//
//                val etSearch = dialogView.findViewById<EditText>(R.id.etSearch)
//                val listView = dialogView.findViewById<ListView>(R.id.listViewCustomers)
//
//                val adapter = ArrayAdapter(
//                    this@CreatLeadActivity,
//                    android.R.layout.simple_list_item_1,
//                    ArrayList(customerNames)
//                )
//
//                listView.adapter = adapter
//
//                val dialog = AlertDialog.Builder(this@CreatLeadActivity)
//                    .setTitle("Select Customer")
//                    .setView(dialogView)
//                    .create()
//
//                etSearch.addTextChangedListener(object : TextWatcher {
//                    override fun beforeTextChanged(
//                        s: CharSequence?,
//                        start: Int,
//                        count: Int,
//                        after: Int
//                    ) {}
//
//                    override fun onTextChanged(
//                        s: CharSequence?,
//                        start: Int,
//                        before: Int,
//                        count: Int
//                    ) {
//                        adapter.filter.filter(s)
//                    }
//
//                    override fun afterTextChanged(s: Editable?) {}
//                })
//
//                listView.setOnItemClickListener { _, _, position, _ ->
//
//                    val selectedName = adapter.getItem(position)
//
//                    val selectedCustomer = accounts.firstOrNull {
//                        it.partyUniqueName == selectedName
//                    }
//
//                    selectedCustomer?.let {
//                        selectedPartyId = it.partyId
//
//                        etCustomerId.setText(
//                            it.partyUniqueName,
//                            false
//                        )
//                    }
//
//                    dialog.dismiss()
//                }
//
//                dialog.show()
//            }
//        }
//    }



    fun showChanlType() {

        CoroutineScope(Dispatchers.IO).launch {

            val channelTypes = deloitte_db.appDao().getChannelTypes()

            val channelTypeMap = mutableMapOf<String, String>()

            channelTypes.forEach { item ->

                val lookupCode = item.lookupCode ?: ""
                val meaning = item.meaning ?: ""

                if (lookupCode.isNotEmpty()) {
                    channelTypeMap[lookupCode] = meaning
                }
            }

            // Show dialog on Main thread
            withContext(Dispatchers.Main) {

                val items = channelTypeMap.keys.toTypedArray()

                AlertDialog.Builder(this@CreatLeadActivity)
                    .setTitle("Select Channel")
                    .setItems(items) { dialog, which ->

                        val selectedLookupCode = items[which]

                        etChannel.setText(selectedLookupCode, false)

                        dialog.dismiss()
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
            }
        }
    }






    private fun showCustomerDialog() {

        lifecycleScope.launch {

            try {
                val (accounts, contacts) = withContext(Dispatchers.IO) {
                    Pair(
                        deloitte_db.appDao().getAccounts(),
                        deloitte_db.appDao().getContacts()
                    )
                }

                val customerMap = LinkedHashMap<String, Long>()

                accounts.forEach { account ->
                    val name = account.partyUniqueName ?: ""

                    if (name.isNotEmpty() && !customerMap.containsKey(name)) {
                        customerMap[name] = account.partyId
                    }
                }

                contacts.forEach { contact ->
                    val name = contact.contactUniqueName ?: ""

                    if (name.isNotEmpty() && !customerMap.containsKey(name)) {
                        customerMap[name] = contact.partyId
                    }
                }

                withContext(Dispatchers.Main) {

                    // Customer names only
                    val items = customerMap.keys.toTypedArray()

                    AlertDialog.Builder(this@CreatLeadActivity)
                        .setTitle("Select Customer")
                        .setItems(items) { dialog, which ->

                            val selectedName = items[which]

                            selectedPartyId = customerMap[selectedName] ?: 0L

                            etCustomerId.setText(selectedName, false)

                            Log.d(
                                "SELECTED_CUSTOMER",
                                "Name: $selectedName, Party ID: $selectedPartyId"
                            )

                            dialog.dismiss()
                        }
                        .setNegativeButton("Cancel", null)
                        .show()
                }

            } catch (e: Exception) {
                Log.e("CUSTOMER_DIALOG", "Error loading customers", e)
            }
        }
    }

}