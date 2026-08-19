package com.example.ourfarm

import android.app.DatePickerDialog
import android.icu.util.Calendar
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.DatePicker
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.loopj.android.http.RequestParams

class Movement : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_movement)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val recy=findViewById<RecyclerView>(R.id.recyclerView)
        val progress=findViewById<ProgressBar>(R.id.progress)
        val add=findViewById<FloatingActionButton>(R.id.addMovements)

        val ttMovement=findViewById<TextView>(R.id.tt_movement)
        val ttEntries=findViewById<TextView>(R.id.entries)
        val ttExit=findViewById<TextView>(R.id.exits)
        val ttMonth=findViewById<TextView>(R.id.this_month)


        add.setOnClickListener {
            val dialogView=layoutInflater.inflate(R.layout.addmovement,null)

            val animalId=dialogView.findViewById<EditText>(R.id.animalId)
            val type=dialogView.findViewById<Spinner>(R.id.spinner)
            val date=dialogView.findViewById<EditText>(R.id.date)
            val reason=dialogView.findViewById<EditText>(R.id.reason)
            val source=dialogView.findViewById<EditText>(R.id.source)
            val destination=dialogView.findViewById<EditText>(R.id.eddestination)
            val notes=dialogView.findViewById<EditText>(R.id.ednotes)

            date.setOnClickListener {
                val calendar= Calendar.getInstance()

                val year=calendar.get(Calendar.YEAR)
                val month=calendar.get(Calendar.MONTH)
                val day=calendar.get(Calendar.DAY_OF_MONTH)

                val datePicker= DatePickerDialog(this,{_,selectedYear,selectedMonth,selectedDay ->
                    val selectedDate="$selectedYear/$selectedMonth/$selectedDay"
                    date.setText(selectedDate)
                },year,month,day)
                datePicker.show()
            }

            val moveList=arrayListOf(
                "In",
                "Out",
                "Transfer",
                "Sold",
                "Dead"
            )

            val moveAdapter= ArrayAdapter(this,android.R.layout.simple_spinner_dropdown_item,moveList)

            type.adapter=moveAdapter

            AlertDialog.Builder(this)
                .setTitle("Add Finances")
                .setView(dialogView)
                .setPositiveButton("Save"){dialog, which ->


                    val animalDate=date.text.toString().trim()
                    val animalType=type.selectedItem.toString()
                    val animalID=animalId.text.toString().trim()
                    val animalreason=reason.text.toString().trim()
                    val animalSource=source.text.toString().trim()
                    val animaldestination=destination.text.toString().trim()
                    val animalnotes=notes.text.toString().trim()



                    val data= RequestParams()
                    data.put("date",animalDate)
                    data.put("type",animalType)
                    data.put("animalId",animalID)
                    data.put("source",animalSource)
                    data.put("reason",animalreason)
                    data.put("destination",animaldestination)
                    data.put("notes",animalnotes)


                    val api="https://sdl.alwaysdata.net/api/add_move"


                    val helper= ApiHelper(this)
                    helper.post(api,data)




                }
                .setNegativeButton("Cancel",null)
                .show()
        }






        val helper= ApiHelper(this)

        val api="https://sdl.alwaysdata.net/api/get_move"

        helper.loadMovement(api,recy,progress){
            movemeList->


            val totalEntries=getTotalEntries(movemeList)
            val totalExits=getTotalExit(movemeList)
            val totalMovements=getTotalMovements(movemeList)

            ttEntries.text="${totalEntries}"
            ttExit.text="${totalExits}"
            ttMovement.text="${totalMovements}"

        }
    }

    fun getTotalExit(movement: List<Movements>):Int{

        return movement.count{
            it.type.equals("Out",ignoreCase = true)
        }


    }
    fun getTotalEntries(movements: List<Movements>):Int{
        return  movements.count{
            it.type.equals("In",ignoreCase = true)
        }
    }
    fun getTotalMovements(movements: List<Movements>):Int{

            return  movements.size

    }
}