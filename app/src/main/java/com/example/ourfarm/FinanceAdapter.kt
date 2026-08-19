    package com.example.ourfarm

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Adapter
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import org.json.JSONArray
import java.util.Date

data class Finance(
    val type:String,
    val category:String,
    val amount: Int,
    val date: String,
    val description:String,
)
class FinanceAdapter(private val financesList: List<Finance>): RecyclerView.Adapter<FinanceAdapter.ViewHolder>() {
    class ViewHolder(itemview: View): RecyclerView.ViewHolder(itemview) {

        val datetxt: TextView=itemview.findViewById(R.id.txtDate)
        val datetype: TextView=itemview.findViewById(R.id.txtType)
        val datecategory: TextView=itemview.findViewById(R.id.txtCategory)
        val datedescription: TextView=itemview.findViewById(R.id.txtDescription)
        val dateamount: TextView=itemview.findViewById(R.id.txtAmount)





    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FinanceAdapter.ViewHolder {
       val view = LayoutInflater.from(parent.context).inflate(R.layout.single_finance,parent,false)
        return  FinanceAdapter.ViewHolder(view)
    }

    override fun onBindViewHolder(holder: FinanceAdapter.ViewHolder, position: Int) {
    val finance=financesList[position]

        holder.datetxt.text=finance.date
        holder.datetype.text=finance.type
        holder.datedescription.text=finance.description
        holder.datecategory.text=finance.category
        holder.dateamount.text="Ksh ${finance.amount}"

    }

    override fun getItemCount(): Int =financesList.size


    companion object{
        fun fromJsonArray(jsonArray: JSONArray): List<Finance>{
            val list=mutableListOf<Finance>()

            for (i in 0 until jsonArray.length() ){
                val obj=jsonArray.getJSONObject(i)
                list.add(
                    Finance(
                        type = obj.getString("type"),
                        date = obj.getString("date"),
                        category = obj.getString("category"),
                        amount = obj.getInt("amount"),
                        description = obj.getString("description"),
                    )
                )
            }
            return  list
        }

    }


}
