package com.example.ourfarm

import android.os.Bundle
import android.widget.EditText
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.loopj.android.http.RequestParams

class AddAnimal : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_animal)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val add =findViewById<FloatingActionButton>(R.id.fabAddAnimal)

        val progressBar=findViewById<ProgressBar>(R.id.progress)

        val recyclerView=findViewById<RecyclerView>(R.id.recy)

        val helper= ApiHelper(applicationContext)
        val api="https://sdl.alwaysdata.net/api/get_animal"

        helper.loadAnimals(api,recyclerView,progressBar)



        add.setOnClickListener {view ->
            val dialogView=layoutInflater.inflate(R.layout.add_dialog,null)


            val tag=dialogView.findViewById<EditText>(R.id.edTag)
            val name=dialogView.findViewById<EditText>(R.id.edName)
            val breed=dialogView.findViewById<EditText>(R.id.edBreed)
            val gender=dialogView.findViewById<EditText>(R.id.edGender)
            val status=dialogView.findViewById<EditText>(R.id.edStatus)
            val dateOB=dialogView.findViewById<EditText>(R.id.edDob)


            AlertDialog.Builder(this)
                .setTitle("Add Animal")
                .setView(dialogView)
                .setPositiveButton("Save"){dia,which ->
                    val animalTag=tag.text.toString().trim()
                    val animalName=name.text.toString().trim()
                    val animalBreed=breed.text.toString().trim()
                    val animalGender=gender.text.toString().trim()
                    val animalStatus=status.text.toString().trim()
                    val animalDOB=dateOB.text.toString().trim()

                    val data= RequestParams()

                    data.put("tag",animalTag)
                    data.put("name",animalName)
                    data.put("breed",animalBreed)
                    data.put("gender",animalGender)
                    data.put("status",animalStatus)
                    data.put("DOB",animalDOB)


                    val api="https://sdl.alwaysdata.net/api/add_animal"

                    val helper= ApiHelper(this)

                    helper.post(api,data)




                }
                .setNegativeButton("Cancel",null)
                .show()



        }
    }
}