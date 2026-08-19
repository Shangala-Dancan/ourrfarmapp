package com.example.ourfarm

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import org.json.JSONArray

data class Milks(
    val date: String,
    val session: String,
    val animalId: String,
    val yield: String,
)

class MilkAdapter (private val milkList: List<Milks>): RecyclerView.Adapter<MilkAdapter.ViewHolder>() {

    class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val txtDate: TextView=itemView.findViewById(R.id.date)
        val txtsession: TextView=itemView.findViewById(R.id.session)
        val txtanimalId: TextView=itemView.findViewById(R.id.animal_id)
        val txtyield: TextView=itemView.findViewById(R.id.yield)
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MilkAdapter.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.single_milk,parent,false)
        return MilkAdapter.ViewHolder(view)
    }

    override fun onBindViewHolder(holder: MilkAdapter.ViewHolder, position: Int) {
        val milk = milkList[position]

        holder.txtDate.text = milk.date
        holder.txtsession.text = milk.session
        holder.txtanimalId.text = "${milk.animalId}"
        holder.txtyield.text = "${milk.yield}"

    }

    override fun getItemCount(): Int = milkList.size

    companion object{
        fun fromJsonArray(jsonArray: JSONArray): List<Milks>{
            val list = mutableListOf<Milks>()

            for (i in 0 until jsonArray.length()){
                val obj=jsonArray.getJSONObject(i)
                list.add(
                    Milks(
                        date = obj.getString("date"),
                        session = obj.getString("session"),
                        animalId = obj.getString("animalID"),
                        yield = obj.getString("yieldLiters"),

                        )
                )
            }
            return list
        }

    }
}