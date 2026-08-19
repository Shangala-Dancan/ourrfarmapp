package com.example.ourfarm

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.AsyncHttpClient
import com.loopj.android.http.RequestParams
import com.loopj.android.http.TextHttpResponseHandler
import cz.msebera.android.httpclient.Header
import java.io.ByteArrayInputStream

class AddProduct : AppCompatActivity() {

    private val PICK_IMAGE_REQUEST = 1
    private var selectedImageUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_product)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etProductName = findViewById<EditText>(R.id.etProductName)
        val etProductCost = findViewById<EditText>(R.id.etProductCost)
        val etProductDescription = findViewById<EditText>(R.id.etProductDescription)
        val imgProductPhoto = findViewById<ImageView>(R.id.imgProductPhoto)
        val btnSelectPhoto = findViewById<Button>(R.id.btnSelectPhoto)
        val btnSaveProduct = findViewById<Button>(R.id.btnSaveProduct)

        // Handle image selection
        btnSelectPhoto.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent, PICK_IMAGE_REQUEST)
        }

        // Handle save button click
        btnSaveProduct.setOnClickListener {
            val name = etProductName.text.toString().trim()
            val cost = etProductCost.text.toString().trim()
            val description = etProductDescription.text.toString().trim()

            val client = AsyncHttpClient()
            val url = "https://sdl.alwaysdata.net/api/add_product" // Replace with your server URL

            val params = RequestParams()
            params.put("product_name", name)
            params.put("product_description", description)
            params.put("product_cost", cost)

            // Attach image if selected
            selectedImageUri?.let {
                val inputStream = contentResolver.openInputStream(it)
                val bytes = inputStream?.readBytes()
                inputStream?.close()
                if (bytes != null) {
                    params.put("product_image", ByteArrayInputStream(bytes), "product_image.jpg")
                }
            }

            // Send POST request
            client.post(url, params, object : TextHttpResponseHandler() {
                override fun onSuccess(statusCode: Int, headers: Array<Header>?, responseString: String?) {
                    // Handle success (e.g., show message)
                }

                override fun onFailure(statusCode: Int, headers: Array<Header>?, responseString: String?, e: Throwable?) {
                    // Handle failure
                }
            })
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK) {
            selectedImageUri = data?.data
            val imgProductPhoto = findViewById<ImageView>(R.id.imgProductPhoto)
            imgProductPhoto.setImageURI(selectedImageUri)
        }
    }
}