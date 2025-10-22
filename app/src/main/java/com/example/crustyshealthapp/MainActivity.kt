package com.example.crustyshealthapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val aboutpage = findViewById<CardView>(R.id.cardabout)
        aboutpage. setOnClickListener {
            val about = Intent(applicationContext, About :: class.java)
            startActivity(about)
        } //end activity
       val causepage = findViewById<CardView>(R.id.cardcauses)
         causepage.setOnClickListener {
             val cause= Intent(applicationContext, Causes::class.java)
             startActivity(cause)
         }//end activity

        val symptomspage = findViewById<CardView>(R.id.cardsymptoms)

        symptomspage.setOnClickListener {
            val symptoms= Intent(applicationContext,Symptoms :: class.java)
            startActivity(symptoms)
        }//end activity
        val preventionpage = findViewById<CardView>(R.id.cardprevention)
        preventionpage.setOnClickListener {
            val prevention = Intent (applicationContext, Prevention:: class.java)
            startActivity(prevention)
        }//end activity
        val tollpage = findViewById<CardView>(R.id.cardtoll)
        tollpage . setOnClickListener {
            val toll = Intent(applicationContext, TollFree :: class.java)
            startActivity(toll)

        }//end activity

        val locatedpage = findViewById<CardView>(R.id.cardlocation)

        locatedpage.setOnClickListener {
            val location = Intent (applicationContext,Located :: class.java)
            startActivity(location)
        }

    }
}