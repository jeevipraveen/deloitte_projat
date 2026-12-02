package com.example.deloitteprojat.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.deloitteprojat.R
import com.example.deloitteprojat.responce.OpportunityItem

class OpportunityAdapter(
    private val opportunityList: List<OpportunityItem>,
    private val onItemClick: (OpportunityItem) -> Unit
) : RecyclerView.Adapter<OpportunityAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val txtLeadName: TextView = itemView.findViewById(R.id.txtLeadName)
        val txtLeadId: TextView = itemView.findViewById(R.id.txtLeadId)
        val txtLeadType: TextView = itemView.findViewById(R.id.txtLeadType)
        val txtSource: TextView = itemView.findViewById(R.id.txtSource)
        val txtProduct: TextView = itemView.findViewById(R.id.txtProduct)
        val txtPriority: TextView = itemView.findViewById(R.id.txtPriority)
        val txtLocation: TextView = itemView.findViewById(R.id.txtLocation)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_opportunities, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = opportunityList.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val item = opportunityList[position]

        holder.txtLeadName.text = item.Name ?: ""

        holder.txtLeadId.text =
            "Opportunity ID : ${item.OptyNumber ?: ""}"

        holder.txtLeadType.text =
            item.HBL_Opportunit_Type_c ?: "New"

        holder.txtSource.text =
            item.HBL_Source_c ?: ""

//        holder.txtProduct.text =
//            "Product : ${item.Product_c ?: "N/A"}"

        holder.txtPriority.text =
            item.Priority_c ?: ""

        if (!item.BranchID_c.isNullOrEmpty()) {
            holder.txtLocation.visibility = View.VISIBLE
            holder.txtLocation.text = "📍 ${item.BranchID_c}"
        } else {
            holder.txtLocation.visibility = View.GONE
        }

        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }
}