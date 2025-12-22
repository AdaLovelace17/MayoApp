package com.example.rahaApp

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout

class SearchActivity : AppCompatActivity() {
    private var listV: ListView? = null
    private var adapter: ArrayAdapter<String>? = null
    private val data = arrayOf("Healthcare ","Elderly Care","Cooking","Carrying","Childcare","Pet Care","Maintenance","Educational","Transportation","Home Care","Emergency Assistance ","other")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)
        val intent = Intent(this, HomeActivity::class.java)
        val intent2 = Intent(this, ProfileActivity::class.java)
        val  profileAct: LinearLayout =findViewById(R.id.profilebtn)
        val  homeAct: LinearLayout =findViewById(R.id.homebtn)
        val linearLayout: LinearLayout = findViewById(R.id.MenuBtn)
        val drawerLayout: DrawerLayout = findViewById(R.id.drawerl)
        val intent3 = Intent(this, this::class.java)
        val searchButton:LinearLayout=findViewById(R.id.searchbtn)
        val intent4=Intent(this,CartActivity::class.java)
        val CartBtn:LinearLayout=findViewById(R.id.cartbtn)
        listV = findViewById<ListView>(R.id.cat_items)
        adapter = ArrayAdapter<String>(this, R.layout.search_items, data)
        listV?.adapter=adapter

        homeAct.setOnClickListener{
            startActivity(intent)
        }
        profileAct.setOnClickListener{
            startActivity(intent2)
        }
        linearLayout.setOnClickListener {
            drawerLayout.openDrawer(Gravity.LEFT)
        }
        searchButton.setOnClickListener{
            startActivity(intent3)
        }

        CartBtn.setOnClickListener{
            startActivity(intent4)
        }
        listV?.onItemClickListener = AdapterView.OnItemClickListener { parent, view, position, id ->
            val intent = Intent(this, ACategoryActivity::class.java)
            startActivity(intent)
        }
    }
}