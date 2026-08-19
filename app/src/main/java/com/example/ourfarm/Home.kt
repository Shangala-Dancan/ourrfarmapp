package com.example.ourfarm

import android.content.Intent
import android.content.SharedPreferences
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.ImageButton
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.recyclerview.widget.RecyclerView
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.loopj.android.http.AsyncHttpClient
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.google.android.material.navigation.NavigationView
import com.loopj.android.http.JsonHttpResponseHandler
import cz.msebera.android.httpclient.Header
import org.json.JSONArray

class Home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val incometxt=findViewById<TextView>(R.id.income)
        val addanimalbtn=findViewById<Button>(R.id.add)
        val addfinanceslbtn=findViewById<Button>(R.id.addtrasaction)
        val addmovementbtn=findViewById<Button>(R.id.addmovement)
        val addmilkbtn=findViewById<Button>(R.id.addmilk)
        val mychart=findViewById<BarChart>(R.id.mychart)
        val activityRecycler=findViewById<RecyclerView>(R.id.activityRecycler)
        val progressbar=findViewById<ProgressBar>(R.id.progress)
        val menubtn=findViewById<ImageButton>(R.id.menu)
        val name =findViewById<TextView>(R.id.name)

        val prefs=getSharedPreferences("user_session",MODE_PRIVATE)

        val username=prefs.getString("username","")
        name.text=username

        val logout = findViewById<TextView>(R.id.logout);

logout.setOnClickListener{
    val prefs = getSharedPreferences("user_session", MODE_PRIVATE);
    prefs.edit().clear().apply()
    val intent= Intent(this, Signin::class.java)
    startActivity(intent);
    finish();
}





        val api1="https://sdl.alwaysdata.net/api/get_recent"
        val helper= MyApiHelper(this)
        helper.loadRecent(api1, activityRecycler ,progressbar)
         val drawable=findViewById<DrawerLayout>(R.id.drawable)
        val nav=findViewById<NavigationView>(R.id.nav)

        nav.setNavigationItemSelectedListener { item->
            when(item.itemId){
                R.id.dashbord->{
                    val intent= Intent(this, Home::class.java)
                    startActivity(intent)
                }
                R.id.finances->{
                    val intent= Intent(this, Finances::class.java)
                    startActivity(intent)
                }
                R.id.movement->{
                    val intent= Intent(this, Movement::class.java)
                    startActivity(intent)
                }
                R.id.milk->{
                    val intent= Intent(this, Milk::class.java)
                    startActivity(intent)
                }
                R.id.animal->{
                    val intent= Intent(this, AddAnimal::class.java)
                    startActivity(intent)
                }
                R.id.pasture->{
                    val intent= Intent(this, Pasture::class.java)
                    startActivity(intent)
                }

            }
            drawable.closeDrawer(GravityCompat.START)
            true
        }

        menubtn.setOnClickListener {
            drawable.openDrawer(GravityCompat.START)
        }




        addanimalbtn.setOnClickListener {
            val intent= Intent(this, AddAnimal::class.java)
            startActivity(intent)
        }
        addfinanceslbtn.setOnClickListener {
            val intent=Intent(this, Finances::class.java)
            startActivity(intent)
        }
        addmovementbtn.setOnClickListener {
            val intent= Intent(this, Movement::class.java)
            startActivity(intent)
        }
        addmilkbtn.setOnClickListener {
            val intent=Intent(this,Milk::class.java)
            startActivity(intent)
        }




        val api="https://sdl.alwaysdata.net/api/get_animal"
        val total =findViewById<TextView>(R.id.total)
        val client= AsyncHttpClient(true,80,40)

        client.get(api,object: JsonHttpResponseHandler(){
            override fun onSuccess(
                statusCode: Int,
                headers: Array<out Header?>?,
                response: JSONArray?
            ) {
                if (response!=null){
               val animallist= AnimalAdapter.fromJsonArray(response)
                val count=animallist.size

                total.text="Total animals $count"}




            }

            override fun onFailure(
                statusCode: Int,
                headers: Array<out Header?>?,
                responseString: String?,
                throwable: Throwable?
            ) {
                super.onFailure(statusCode, headers, responseString, throwable)
            }
        })

        val financeApi = "https://sdl.alwaysdata.net/api/get_finance"

        client.get(financeApi,object : JsonHttpResponseHandler(){
            override fun onSuccess(
                statusCode: Int,
                headers: Array<out Header?>?,
                response: JSONArray?
            ) {
                if (response!=null){
                    val financeList= FinanceAdapter.fromJsonArray(response)
                    val totalincome=financeList.filter { it.type.equals("income",ignoreCase = true) }
                        .sumOf { it.amount }

                    incometxt.text="Kshs $totalincome"

                    val totalExpense=financeList.filter { it.type.equals("expense",ignoreCase = true) }
                        .sumOf { it.amount }



                    val entries=listOf(
                        BarEntry(0f,totalincome.toFloat()),
                        BarEntry(1f,totalExpense.toFloat())
                    )

                    val dataset= BarDataSet(entries,"Financial overview")
                    dataset.colors=listOf(
                        Color.parseColor("#4CAF50"), // Income green
                        Color.parseColor("#F44336")
                    )


                    val data= BarData(dataset)

                    mychart.data=data
                    mychart.animateY(1200)
                    mychart.description.isEnabled=false
                    mychart.xAxis.setDrawGridLines(false)
                    mychart.xAxis.setDrawAxisLine(false)
                    mychart.xAxis.setDrawLabels(true)

                    mychart.legend.isEnabled = false
                    mychart.setDrawGridBackground(false)
                    mychart.xAxis.granularity = 1f

                    mychart.setTouchEnabled(false)
                    mychart.setPinchZoom(false)
                    mychart.setScaleEnabled(false)
                    mychart.axisLeft.setDrawAxisLine(false)

                    mychart.xAxis.valueFormatter =
                        com.github.mikephil.charting.formatter.IndexAxisValueFormatter(
                            listOf("Income", "Expense")
                        )

                    mychart.invalidate()
                }
            }

            override fun onFailure(
                statusCode: Int,
                headers: Array<out Header?>?,
                responseString: String?,
                throwable: Throwable?
            ) {
                incometxt.text="Kshs 0"
            }

        })





//        displaying the income



    }

    fun getTotalIncome(finances: List<Finance>):Int{
        return finances
            .filter { it.type.equals("income",ignoreCase = true) }
            .sumOf {  it.amount}
    }



}