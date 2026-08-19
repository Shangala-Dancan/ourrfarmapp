package com.example.ourfarm

import android.os.Bundle
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class Pasture : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pasture)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

val progress=findViewById<ProgressBar>(R.id.progress)
        val recyclerView=findViewById<RecyclerView>(R.id.recyclerPastures)
        val ttpasture=findViewById<TextView>(R.id.txtTotalPastures)
        val ttacred=findViewById<TextView>(R.id.txtTotalAcres)
        val pconditions=findViewById<TextView>(R.id.txtGoodPastures)



        val api="https://sdl.alwaysdata.net/api/get_pasture"

        val helper= MyApiHelper(applicationContext)
        helper.loadPasture(api,recyclerView,progress){pastureList->


            val getpas=getCondition(pastureList)
            val acre=getSumAcre(pastureList)
            val condition=getTotal(pastureList)
            ttpasture.text="${condition}"
            ttacred.text="$acre"
            pconditions.text="${getpas}"
        }



    }

    fun getCondition(pastures: List<Pastures>):Int{

        return  pastures
            .filter { it.pcondition.equals("good",ignoreCase = true) }
            .sumOf { it.size.toInt() }

    }
    fun getTotal(pasture: List<Pastures>):Int{
        return  pasture.size

    }
    fun getSumAcre(pasture: List<Pastures>):Int{
        return pasture
            .sumOf { it.size.toInt() }
    }
}