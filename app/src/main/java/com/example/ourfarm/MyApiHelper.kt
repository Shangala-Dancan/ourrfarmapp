package com.example.ourfarm

import android.content.Context
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.loopj.android.http.AsyncHttpClient
import com.loopj.android.http.JsonHttpResponseHandler
import cz.msebera.android.httpclient.Header
import org.json.JSONArray

class MyApiHelper(var context: Context) {

    fun loadRecent(url: String,recyclerView: RecyclerView,progressBar: ProgressBar?=null){
        progressBar?.visibility= View.VISIBLE
        val layoutManager= LinearLayoutManager(context)
        recyclerView.layoutManager=layoutManager
        val client= AsyncHttpClient(true,80,443)
        client.get(context,url,null,"application/json",object : JsonHttpResponseHandler(){
            override fun onSuccess(
                statusCode: Int,
                headers: Array<out Header?>?,
                response: JSONArray
            ) {
               progressBar?.visibility=View.GONE

                val activityList= AcivityAdapter.fromJsonArray(response)
                val adapter= AcivityAdapter(activityList)
                recyclerView.adapter=adapter
            }

            override fun onFailure(
                statusCode: Int,
                headers: Array<out Header?>?,
                responseString: String?,
                throwable: Throwable?
            ) {
                progressBar?.visibility= View.GONE
                Toast.makeText(context, "Failed to load products", Toast.LENGTH_SHORT).show()
            }
        })
    }

    fun loadPasture(url:String,recyclerView: RecyclerView,progressBar: ProgressBar?=null,onDataLoaded: (List<Pastures>)-> Unit){
        progressBar?.visibility=View.VISIBLE
        val layoutManager= LinearLayoutManager(context)
        recyclerView.layoutManager=layoutManager
        val client= AsyncHttpClient(true,80,443)

        client.get(context,url,null,"application/json",object : JsonHttpResponseHandler(){
            override fun onSuccess(
                statusCode: Int,
                headers: Array<out Header?>?,
                response: JSONArray
            ) {
                progressBar?.visibility= View.GONE
                val pastureList= PastureAdapter.fromJsonArray(response)
                val adapter= PastureAdapter(pastureList)
                recyclerView.adapter=adapter
                onDataLoaded(pastureList)


            }

            override fun onFailure(
                statusCode: Int,
                headers: Array<out Header?>?,
                responseString: String?,
                throwable: Throwable?
            ) {
                progressBar?.visibility=View.GONE
                Toast.makeText(context, "failed to load products", Toast.LENGTH_SHORT).show()
            }
        })


    }
}