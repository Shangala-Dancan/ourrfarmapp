package com.example.ourfarm

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import org.json.JSONArray



data class Movements(
    val date: String,
    val source: String,
    val animal_id: String,
    val reason: String,
    val type:String,
)
class MovementAdapter (private val movementList: List<Movements>): RecyclerView.Adapter<MovementAdapter.ViewHolder>(){
    class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {


        val txtDate: TextView=itemView.findViewById(R.id.date)
        val txtSource: TextView=itemView.findViewById(R.id.source)
        val txtID: TextView=itemView.findViewById(R.id.animal_id)
        val txtReason: TextView=itemView.findViewById(R.id.reason)



    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MovementAdapter.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.single_movement,parent,false)
        return MovementAdapter.ViewHolder(view)
    }

    override fun onBindViewHolder(holder: MovementAdapter.ViewHolder, position: Int) {
        val movement = movementList[position]

        holder.txtDate.text=movement.date
        holder.txtID.text=movement.animal_id
        holder.txtSource.text=movement.source
        holder.txtReason.text=movement.reason




    }

    override fun getItemCount(): Int=movementList.size



    companion object{
        fun fromJsonArray(jsonArray: JSONArray): List<Movements>{
            val list = mutableListOf<Movements>()

            for (i in 0 until jsonArray.length()){
                val obj=jsonArray.getJSONObject(i)
                list.add(
                    Movements(
                        date = obj.getString("date"),
                        source = obj.getString("source"),
                        animal_id = obj.getString("animalid"),
                        reason = obj.getString("reason"),
                        type = obj.getString("type")

                    )
                )
            }
            return list
        }

    }

}