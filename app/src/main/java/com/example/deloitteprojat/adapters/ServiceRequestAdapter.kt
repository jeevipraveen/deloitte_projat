package com.example.deloitteprojat.adapters


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.deloitteprojat.R
import com.example.deloitteprojat.model.ServiceRequestModel

class ServiceRequestAdapter(
    private val list: ArrayList<ServiceRequestModel>
) : RecyclerView.Adapter<ServiceRequestAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val txtTitle: TextView = itemView.findViewById(R.id.txtTitle)
        val txtSrNo: TextView = itemView.findViewById(R.id.txtSrNo)
        val txtClient: TextView = itemView.findViewById(R.id.txtClient)
        val txtSla: TextView = itemView.findViewById(R.id.txtSla)
        val txtPriority: TextView = itemView.findViewById(R.id.txtPriority)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_service_request, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val item = list[position]

        holder.txtTitle.text = item.title
        holder.txtSrNo.text = item.srNo
        holder.txtClient.text = item.clientName
        holder.txtSla.text = item.sla
        holder.txtPriority.text = item.priority

        when (item.priority) {

            "High" -> {
                holder.txtPriority.setTextColor(
                    android.graphics.Color.parseColor("#D32F2F")
                )
                holder.txtPriority.setBackgroundResource(R.drawable.bg_red_chip)
            }

            "Medium" -> {
                holder.txtPriority.setTextColor(
                    android.graphics.Color.parseColor("#F57C00")
                )
                holder.txtPriority.setBackgroundResource(R.drawable.bg_orange_chip)
            }

            "Low" -> {
                holder.txtPriority.setTextColor(
                    android.graphics.Color.parseColor("#2E7D32")
                )
                holder.txtPriority.setBackgroundResource(R.drawable.bg_green_chip)
            }
        }

    }
}