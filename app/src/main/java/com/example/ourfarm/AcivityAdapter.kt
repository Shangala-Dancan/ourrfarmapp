package com.example.ourfarm

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.view.menu.MenuView
import androidx.recyclerview.widget.RecyclerView
import org.json.JSONArray


data class ActivityData(
    val title: String,
    val date: String,
    val type: String,
)

class AcivityAdapter(private  val activityList: List<ActivityData>): RecyclerView.Adapter<AcivityAdapter.ViewHolder>() {
    class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {

        val titletxt: TextView=itemView.findViewById(R.id.txtTitle)
        val datetxt: TextView=itemView.findViewById(R.id.txtDate)
        val typetxt: TextView=itemView.findViewById(R.id.txtType)


    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AcivityAdapter.ViewHolder {
        val view= LayoutInflater.from(parent.context).inflate(R.layout.single_recent,parent,false)

        return AcivityAdapter.ViewHolder(view)
    }

    override fun onBindViewHolder(holder: AcivityAdapter.ViewHolder, position: Int) {
        val recent=activityList[position]

        holder.typetxt.text=recent.type
        holder.datetxt.text=recent.date
        holder.titletxt.text=recent.title

    }

    override fun getItemCount(): Int =activityList.size


    companion object{
        fun fromJsonArray(jsonArray: JSONArray):List<ActivityData>{
            val list=mutableListOf<ActivityData>()

            for (i in 0 until jsonArray.length()){
                val obj=jsonArray.getJSONObject(i)
                list.add(
                    ActivityData(
                        title = obj.getString("title"),
                        type = obj.getString("type"),
                        date = obj.getString("time"),
                    )
                )
            }

         return list
        }

    }
}