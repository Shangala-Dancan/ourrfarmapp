package com.example.ourfarm

import android.os.Bundle
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.loopj.android.http.RequestParams

class Finances : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_finances)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val recyclerView=findViewById<RecyclerView>(R.id.recy)
        val progress=findViewById<ProgressBar>(R.id.progress)
        val txtincome=findViewById<TextView>(R.id.txtIncome)
        val txtExpense=findViewById<TextView>(R.id.txtExpenses)
        val txtprofit=findViewById<TextView>(R.id.txtProfit)
        val txtcount=findViewById<TextView>(R.id.txtCount)
        val add=findViewById<FloatingActionButton>(R.id.fabAdd)

        add.setOnClickListener {
            val dialogView=layoutInflater.inflate(R.layout.addfinance,null)

            val type=dialogView.findViewById<EditText>(R.id.edType)
            val category=dialogView.findViewById<EditText>(R.id.edCategory)
            val amount=dialogView.findViewById<EditText>(R.id.edAmount)
            val date=dialogView.findViewById<EditText>(R.id.edDate)
            val description=dialogView.findViewById<EditText>(R.id.edDescription)


            AlertDialog.Builder(this)
                .setTitle("Add Finances")
                .setView(dialogView)
                .setPositiveButton("Save"){dialog, which ->


                    val animalDate=date.text.toString().trim()
                    val animalType=type.text.toString().trim()
                    val animalAmount=amount.text.toString().trim()
                    val animalCategory=category.text.toString().trim()
                    val animalDescription=description.text.toString().trim()

                    val data= RequestParams()

                    data.put("date",animalDate)
                    data.put("type",animalType)
                    data.put("amount",animalAmount)
                    data.put("category",animalCategory)
                    data.put("description",animalDescription)




                    val api="https://sdl.alwaysdata.net/api/add_finance"

                    val helper= ApiHelper(this)
                    helper.post(api,data)


                }
                .setNegativeButton("Cancel",null)
                .show()
        }






        val helper= ApiHelper(this)
        val api="https://sdl.alwaysdata.net/api/get_finance"

//        helper.loadFinances(api,recyclerView,progress){financesList ->
        helper.loadFinances(api, recyclerView, progress) { financesList ->


            val totalExpense=getTotalExpense(financesList)
            val totalIncome=getIncomeTotal(financesList)
            val profit=totalIncome-totalExpense
            val count=getCount(financesList)




            txtincome.text="Kshs ${totalIncome}"
            txtExpense.text="Kshs ${totalExpense}"
            txtprofit.text="kshs ${profit}"
            txtcount.text="${count}"


        }

    }

    fun getTotalExpense(finances: List<Finance>):Int{

        return finances
            .filter {it.type.equals("expense", ignoreCase = true) }
            .sumOf { it.amount }

    }
    fun getIncomeTotal(finances: List<Finance>):Int{
        return finances
            .filter { it.type.equals("income",ignoreCase = true) }
            .sumOf { it.amount }
    }

    fun getCount(finances: List<Finance>): Int{
        return finances.size
    }
    private fun loadFinances(
        recyclerView: RecyclerView,
        progress: ProgressBar,
        txtincome: TextView,
        txtExpense: TextView,
        txtprofit: TextView,
        txtcount: TextView
    ) {
        val helper = ApiHelper(this)
        val api = "https://sdl.alwaysdata.net/api/get_finance"

        helper.loadFinances(api, recyclerView, progress) { financesList ->

            val totalExpense = getTotalExpense(financesList)
            val totalIncome = getIncomeTotal(financesList)
            val profit = totalIncome - totalExpense
            val count = getCount(financesList)

            txtincome.text = "Kshs $totalIncome"
            txtExpense.text = "Kshs $totalExpense"
            txtprofit.text = "Kshs $profit"
            txtcount.text = "$count"
        }
    }
}