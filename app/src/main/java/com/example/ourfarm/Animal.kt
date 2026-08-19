package com.example.ourfarm

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import org.json.JSONArray

data class Animal (
    val tag: String,
    val name: String,
    val breed: String,
    val gender: String,
    val status: String,
    val dob: String
    )
class AnimalAdapter(private  val animalList: List<Animal>): RecyclerView.Adapter<AnimalAdapter.AnimalViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AnimalViewHolder {

        val view= LayoutInflater.from(parent.context).inflate(R.layout.animal_item,parent,false)

        return AnimalViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: AnimalViewHolder,
        position: Int
    ) {
        val animal=animalList[position]
        holder.txttag.text="Tag: ${animal.tag}"
        holder.txtName.text=" Name: ${animal.name}"
        holder.txtBreed.text="Breed: ${animal.breed}"
        holder.txtGender.text=animal.gender
        holder.txtDob.text=" DOB: ${animal.dob}"
        holder.txtStatus.text=animal.status
    }

    override fun getItemCount(): Int=animalList.size

    companion object{
        fun fromJsonArray(jsonArray: JSONArray):List<Animal>{
            val list =mutableListOf<Animal>()

            for (i in 0 until jsonArray.length()){
                val obj=jsonArray.getJSONObject(i)
                list.add(
                    Animal(
                        tag = obj.getString("tag"),
                        name=obj.getString("name"),
                        breed=obj.getString("breed"),
                        gender = obj.getString("gender"),
                        dob = obj.getString("DOB"),
                        status = obj.getString("status"),


                    )
                )
            }
            return list
        }
    }

    class AnimalViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        val txttag: TextView = itemView.findViewById(R.id.tag)
        val txtName: TextView = itemView.findViewById(R.id.name)
        val txtBreed: TextView = itemView.findViewById(R.id.breed)
        val txtGender: TextView = itemView.findViewById(R.id.gender)
        val txtStatus: TextView = itemView.findViewById(R.id.status)
        val txtDob: TextView = itemView.findViewById(R.id.dob)

    }

}
