package com.example.ourfarm

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.view.menu.MenuView
import androidx.recyclerview.widget.RecyclerView
import org.json.JSONArray

data class Pastures(
    val pasture_id: String,
    val name: String,
    val size: String,
    val grass_type: String,
    val pcondition:String
)
class PastureAdapter(private val pastureList: List<Pastures>): RecyclerView.Adapter<PastureAdapter.ViewHolder>() {
    class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val txtname:TextView=itemView.findViewById(R.id.txtName)
        val txtsize:TextView=itemView.findViewById(R.id.txtSize)
        val txtcondition:TextView=itemView.findViewById(R.id.txtCondition)
        val txtType:TextView=itemView.findViewById(R.id.txttype)




    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PastureAdapter.ViewHolder {
        val view=LayoutInflater.from(parent.context).inflate(R.layout.single_pasture,parent,false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: PastureAdapter.ViewHolder, position: Int) {
        val pasture=pastureList[position]

        holder.txtname.text=pasture.name
        holder.txtsize.text="${pasture.size}"
        holder.txtType.text="${pasture.grass_type}"
        holder.txtcondition.text="${pasture.pcondition}"
    }

    override fun getItemCount(): Int=pastureList.size

    companion object{
        fun fromJsonArray(jsonArray: JSONArray): List<Pastures>{
            val list=mutableListOf<Pastures>()

            for(i in 0 until jsonArray.length()){
                val obj=jsonArray.getJSONObject(i)
                list.add(
                    Pastures(
                        name = obj.getString("name"),
                        grass_type = obj.getString("grass_type"),
                        size = obj.getString("size"),
                        pcondition = obj.getString("pcondition"),
                        pasture_id = obj.getString("pasture_id"),

                    )
                )
            }
            return list

        }
    }
}