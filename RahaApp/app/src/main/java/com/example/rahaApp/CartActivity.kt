package com.example.rahaApp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ListView
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.floatingactionbutton.FloatingActionButton

class CartActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)
        val intent = Intent(this, HomeActivity::class.java)
        val intent2 = Intent(this, ProfileActivity::class.java)
        val  profileAct: LinearLayout =findViewById(R.id.profilebtn)
        val  homeAct: LinearLayout =findViewById(R.id.homebtn)
        val linearLayout: LinearLayout = findViewById(R.id.MenuBtn)
        val drawerLayout: DrawerLayout = findViewById(R.id.drawerL)
        val intent3 = Intent(this, SearchActivity::class.java)
        val searchButton:LinearLayout=findViewById(R.id.searchbtn)
        val intent4=Intent(this,this::class.java)
        val CartBtn:LinearLayout=findViewById(R.id.cartbtn)
        val AddButton: FloatingActionButton =findViewById(R.id.fab)
        val AddActivity=Intent(this,AddServicesActivity::class.java)

        //functions
        AddButton.setOnClickListener{
            startActivity(AddActivity)
        }
        CartBtn.setOnClickListener{
            startActivity(intent4)
        }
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
    }
}