package com.example.ourfarm

import android.os.Bundle
import android.widget.EditText
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.loopj.android.http.RequestParams

class Milk : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_milk)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val recy=findViewById<RecyclerView>(R.id.recyclerRecords)
        val progress=findViewById<ProgressBar>(R.id.progress)
        val add=findViewById<FloatingActionButton>(R.id.addBtn)



        add.setOnClickListener {
            val dialogView=layoutInflater.inflate(R.layout.addmilkdialog,null)

            val date=dialogView.findViewById<EditText>(R.id.edDate)
            val session=dialogView.findViewById<EditText>(R.id.edSession)
            val animalId=dialogView.findViewById<EditText>(R.id.edAnimalId)
            val yield=dialogView.findViewById<EditText>(R.id.edYield)



            AlertDialog.Builder(this)
                .setTitle("Add Milk")
                .setView(dialogView)
                .setPositiveButton("Save"){dialog,which->

                    val animalDate=date.text.toString().trim()
                    val animalsession=session.text.toString().trim()
                    val animalIds=animalId.text.toString().trim()
                    val animalYield=yield.text.toString().trim()

                    val data= RequestParams()

                    data.put("date",animalDate)
                    data.put("session",animalsession)
                    data.put("animalId",animalIds)
                    data.put("yield",animalYield)

                    val helper= ApiHelper(this)

                    val api="https://duncan.alwaysdata.net/api/add_milk"

                    helper.post(api,data)




                }
                .setNegativeButton("Cancel",null)
                .show()

        }

        val api="https://sdl.alwaysdata.net/api/get_milk"

        val helper= ApiHelper(this)

        helper.loadMilk(api,recy,progress)

    }
}