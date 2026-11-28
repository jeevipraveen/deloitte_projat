package com.example.deloitteprojat.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.deloitteprojat.R
import com.example.deloitteprojat.model.LeadModel
import java.time.OffsetDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter

class LeadAdapter(
    private val leadList: List<LeadModel>
) : RecyclerView.Adapter<LeadAdapter.LeadViewHolder>() {

    class LeadViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val txtLeadName: TextView = itemView.findViewById(R.id.txtLeadName)
        val txtLeadId: TextView = itemView.findViewById(R.id.txtLeadId)
        val txtLeadType: TextView = itemView.findViewById(R.id.txtLeadType)
        val txtSource: TextView = itemView.findViewById(R.id.txtSource)
        val txtProduct: TextView = itemView.findViewById(R.id.txtProduct)
        val txtPriority: TextView = itemView.findViewById(R.id.txtPriority)
        val txtLocation: TextView = itemView.findViewById(R.id.txtLocation)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): LeadViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_lead, parent, false)

        return LeadViewHolder(view)
    }

    @SuppressLint("NewApi")
    fun formatDate(dateString: String): String {
        val inputDate = OffsetDateTime.parse(dateString)

        val indiaTime = inputDate.atZoneSameInstant(ZoneId.of("Asia/Kolkata"))

        val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm a")

        return indiaTime.format(formatter)
    }
    override fun onBindViewHolder(
        holder: LeadViewHolder,
        position: Int
    ) {

        val lead = leadList[position]

        holder.txtLeadName.text = "Name: ${lead.leadName}"
        holder.txtLeadId.text = "Lead Number: ${lead.leadNumber}"
        holder.txtLeadType.text = "Status: ${lead.StatusCode}"
        holder.txtSource.text = "Score: ${lead.leadSource}"
//        holder.txtProduct.text = "Date: ${formatDate(lead.CreationDate)}"
        holder.txtProduct.text = "Date: ${lead.CreationDate}"
        holder.txtPriority.text = "Priority: ${lead.priority}"
        holder.txtLocation.text = "Location: ${lead.location}"
    }

    override fun getItemCount(): Int {
        return leadList.size
    }
}

//item.leadName ?: "",
//item.leadNumber ?: "",
//item.StatusCode ?: "",
//item.leadSource ?: "",
//item.CreationDate ?: "",
//item.priority ?: "",
//item.city ?: