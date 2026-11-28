package com.example.deloitteprojat.screens

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Switch
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.deloitteprojat.MainActivity
import com.example.deloitteprojat.R

class SettingActivity : AppCompatActivity() {
    private lateinit var ivBack: ImageView
    private lateinit var Logout: Button
    private lateinit var Profile: LinearLayout
    private lateinit var ChangePassword: LinearLayout
    private lateinit var About: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_setting)


        ivBack = findViewById(R.id.ivBack)
        Logout = findViewById(R.id.btnLogout)
        Profile = findViewById(R.id.layoutProfile)
        ChangePassword = findViewById(R.id.layoutChangePassword)
//        About = findViewById(R.id.btnLogout)
        val Notification = findViewById<Switch>(R.id.switchNotification)

        ivBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        Logout.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
        Profile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
        ChangePassword.setOnClickListener {
            startActivity(Intent(this, PasswordActivity::class.java))
        }


    }
}