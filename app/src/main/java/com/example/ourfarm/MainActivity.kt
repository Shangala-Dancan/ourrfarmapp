    package com.example.ourfarm

    import android.content.Intent
    import android.os.Bundle
    import android.os.Handler
    import android.os.Looper
    import android.speech.tts.TextToSpeech
    import android.view.animation.AnimationUtils
    import android.widget.Button
    import android.widget.EditText
    import android.widget.ImageView
    import android.widget.TextView
    import androidx.activity.enableEdgeToEdge
    import androidx.appcompat.app.AppCompatActivity
    import androidx.core.os.postDelayed
    import androidx.core.view.ViewCompat
    import androidx.core.view.WindowInsetsCompat
    import java.util.Locale


    class MainActivity : AppCompatActivity() {
        lateinit var tts: TextToSpeech
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            enableEdgeToEdge()
            setContentView(R.layout.activity_main)
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }

            val img=findViewById<ImageView>(R.id.splashimg)
            val txt=findViewById<TextView>(R.id.splashtxt)

            img.animate().apply {
                duration=1000
                rotationYBy(360f)

            }.start()

            txt.animate().apply {
                duration=1000
                rotationYBy(-360f)
            }.start()

            Handler().postDelayed({
                val intent= Intent(this, Home::class.java)
                startActivity(intent)
                finish()
            },3000)






        }
    }