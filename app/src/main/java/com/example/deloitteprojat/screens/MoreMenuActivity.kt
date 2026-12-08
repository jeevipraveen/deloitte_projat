package com.example.deloitteprojat.screens

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.deloitteprojat.R
import android.content.Intent
import android.widget.LinearLayout
import android.widget.Toast
import com.example.deloitteprojat.Screns2.CreateOpportunitiesActivity
import com.example.deloitteprojat.Screns2.OpportunitiesListActivity
import com.example.deloitteprojat.Screns2.ServiceRequestActivity2
import com.example.deloitteprojat.adapters.MoreMenuAdapter
import com.example.deloitteprojat.modules.MenuModel

class MoreMenuActivity : AppCompatActivity() {

    private lateinit var ivBack: ImageView
    private lateinit var rvMenu: RecyclerView
    private lateinit var setting: LinearLayout
    private lateinit var help: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_more_menu)

        ivBack = findViewById(R.id.ivBack1)
        rvMenu = findViewById(R.id.rvMenu)
        setting = findViewById(R.id.settings)
        help = findViewById(R.id.help)

        ivBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
        setting.setOnClickListener {
            startActivity(Intent(this, SettingActivity::class.java))
        }
        help.setOnClickListener {
            startActivity(Intent(this, HelpActivity::class.java))
        }

        rvMenu.layoutManager = GridLayoutManager(this, 4)

        val menuList = arrayListOf(

            MenuModel(R.drawable.ic_leads, "Leads"),
            MenuModel(R.drawable.ic_opportunity, "Opportunities"),
            MenuModel(R.drawable.ic_service, "Service\nRequest"),
            MenuModel(R.drawable.ic_activity, "Activities"),

            MenuModel(R.drawable.ic_customer, "Customers"),
            MenuModel(R.drawable.ic_location, "Around\nMe"),
            MenuModel(R.drawable.ic_collection, "Collections"),
            MenuModel(R.drawable.ic_approval, "Approvals"),

            MenuModel(R.drawable.ic_document, "Documents"),
            MenuModel(R.drawable.ic_performance, "Performance"),
            MenuModel(R.drawable.ic_campaign, "Campaigns"),
            MenuModel(R.drawable.ic_ai, "AI Assistant")
        )

        rvMenu.adapter = MoreMenuAdapter(menuList) { menu ->

            when (menu.title) {

                "Leads" -> {
                    startActivity(Intent(this, CreatLeadActivity::class.java))
                }

                "Opportunities" -> {
                    startActivity(Intent(this, CreateOpportunitiesActivity::class.java))
                }

//                "Opportunities" -> {
//                    startActivity(Intent(this, OppornityDetailsActivity::class.java))
//                }

                "Service\nRequest" -> {
//                    startActivity(Intent(this, ServiceRequestActivity2::class.java))
                    startActivity(Intent(this, ServiceQulaityActivity::class.java))
                }

                "Activities" -> {
                    startActivity(Intent(this, ActivityTaskActivity::class.java))
                }

                "Customers" -> {
                    startActivity(Intent(this, customer360Activity::class.java))
                }

                "Around\nMe" -> {
                Toast.makeText(this, "Coming Soon", Toast.LENGTH_SHORT).show()

//                    startActivity(Intent(this, AroundMeActivity::class.java))
                }
//
                "Collections" -> {
//                    Toast.makeText(this, "Coming Soon", Toast.LENGTH_SHORT).show()

                    startActivity(Intent(this, CollectionsActivity::class.java))
                }

                "Approvals" -> {
//                    Toast.makeText(this, "Coming Soon", Toast.LENGTH_SHORT).show()


                    startActivity(Intent(this, ApprovalsActivity::class.java))
                }
//
                "Documents" -> {


                    startActivity(Intent(this, DocumentActivity::class.java))
                }

                "Performance" -> {
//                    Toast.makeText(this, "Coming Soon", Toast.LENGTH_SHORT).show()

                    startActivity(Intent(this, performanceActivity::class.java))
                }

                "Campaigns" -> {
//                    Toast.makeText(this, "Coming Soon", Toast.LENGTH_SHORT).show()

                    startActivity(Intent(this, OffersActivity::class.java))
                }

                "AI Assistant" -> {
//                    Toast.makeText(this, "Coming Soon", Toast.LENGTH_SHORT).show()

                    startActivity(Intent(this, AiActivity::class.java))
                }
            }
        }
    }
}