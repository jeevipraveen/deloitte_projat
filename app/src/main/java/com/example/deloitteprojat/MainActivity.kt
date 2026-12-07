package com.example.deloitteprojat

import android.content.Intent
import android.os.Bundle
import android.util.Base64
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.deloitteprojat.Screns2.DashboardActivity
import com.example.deloitteprojat.localData.SharedPrifrence
import com.example.deloitteprojat.responce.LoginResponse
import com.example.deloitteprojat.retrofit.RetrofitClient
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etUserName = findViewById<TextInputEditText>(R.id.etUserName)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val btnLogin = findViewById<MaterialButton>(R.id.btnLogin)

        btnLogin.setOnClickListener {

//            val userName = etUserName.text.toString().trim()
//            val password = etPassword.text.toString().trim()
//
            val userName = etUserName.text.toString()
            Log.d("aehgfdjs","$userName")

            val password = etPassword.text.toString().trim()



            if (userName.isEmpty()) {
                etUserName.error = "Enter Username"
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                etPassword.error = "Enter Password"
                return@setOnClickListener
            }

            val credentials = "$userName:$password"

            val authHeader = "Basic " + Base64.encodeToString(
                credentials.toByteArray(),
                Base64.NO_WRAP
            )

            RetrofitClient.apiService.login(authHeader)
                .enqueue(object : Callback<LoginResponse> {

                    override fun onResponse(
                        call: Call<LoginResponse>,
                        response: Response<LoginResponse>
                    ) {

                        if (response.isSuccessful) {

                            val sharedPreference = SharedPrifrence(this@MainActivity)

                            val ownerData = response.body()?.items?.firstOrNull()

                            sharedPreference.saveUserData(
                                userName,
                                password,
                                authHeader
                            )

                            ownerData?.let {
                                sharedPreference.saveOwnerData(
                                    it.OwnerPartyId ?: "",
                                    it.OwnerName ?: ""
                                )
                            }

                            startActivity(
                                Intent(this@MainActivity, DashboardActivity::class.java)
                            )

                            finish()

                        } else {

                            Toast.makeText(
                                this@MainActivity,
                                "Invalid Username or Password",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }

                    override fun onFailure(
                        call: Call<LoginResponse>,
                        t: Throwable
                    ) {

                        Toast.makeText(
                            this@MainActivity,
                            "Error: ${t.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                })
        }
    }
}