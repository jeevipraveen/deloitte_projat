package com.example.deloitteprojat

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.deloitteprojat.Screns2.DashboardActivity
import com.example.deloitteprojat.localData.SharedPrifrence

class SplachActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splach)

        Handler(Looper.getMainLooper()).postDelayed({

            val sharedPrifrence = SharedPrifrence(this)

            if (sharedPrifrence.isLogin()) {
                // Already logged in -> Dashboard
                startActivity(
                    Intent(
                        this,
                        DashboardActivity::class.java
                    )
                )
            } else {
                // Not logged in -> Login Screen
                startActivity(
                    Intent(
                        this,
                        MainActivity::class.java
                    )
                )
            }

            finish()

        }, 2000)
    }
}