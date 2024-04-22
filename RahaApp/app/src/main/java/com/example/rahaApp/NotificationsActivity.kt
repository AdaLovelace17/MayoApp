package com.example.rahaApp

import android.app.AlertDialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.example.rahaApp.RecyclerView1.PayActvity

class NotificationsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notifications)
        val intent = Intent(this, ProfileActivity::class.java)
        val drawerLayout: DrawerLayout = findViewById(R.id.drawerL)
        val linearLayout: LinearLayout = findViewById(R.id.MenuBtn)
        val profileact: LinearLayout =findViewById(R.id.profilebtn)
        val intent2 = Intent(this, HomeActivity::class.java)
        val  homeAct: LinearLayout =findViewById(R.id.homebtn)
        val intent3 = Intent(this, SearchActivity::class.java)
        val catIntent = Intent(this, CategoryActivity::class.java)
        val searchButton: LinearLayout =findViewById(R.id.searchbtn)
        val intent4= Intent(this,CartActivity::class.java)
        val CartBtn: LinearLayout =findViewById(R.id.cartbtn)
        val clear:TextView=findViewById(R.id.clear)
        val clear1:TextView=findViewById(R.id.clear1)
        val clear2:TextView=findViewById(R.id.clear2)
        val Refuse: Button =findViewById<Button>(R.id.refuse)
        val Accept: Button =findViewById<Button>(R.id.accept)
        val Daddy:LinearLayout=findViewById(R.id.daddy)
        val Request:LinearLayout=findViewById(R.id.NotRequest)
        val clear3:TextView=findViewById(R.id.clear3)
        val Pay:LinearLayout=findViewById(R.id.ClickToPay)
        val PayActivity=Intent(this,PayActvity::class.java)
       // val clear4:TextView=findViewById(R.id.clear5)

        //methods
       /* clear4.setOnClickListener{
            val refuser:LinearLayout=findViewById(R.id.refused_)
            Daddy.removeView(refused)
        }*/
        Pay.setOnClickListener{
            startActivity(PayActivity)
        }
        clear.setOnClickListener{
            val NotLike:LinearLayout=findViewById(R.id.NotLike)
            Daddy.removeView(NotLike)
        }
        clear1.setOnClickListener {
            val NotFollower:LinearLayout=findViewById(R.id.NotFollower)
            Daddy.removeView(NotFollower)
        }
        clear2.setOnClickListener {
            val NotRating:LinearLayout=findViewById(R.id.NotRating)
            Daddy.removeView(NotRating)
        }
        clear3.setOnClickListener{
            Daddy.removeView(Request)
        }
        Refuse.setOnClickListener{
            val builder = AlertDialog.Builder(this)
            builder.apply {
                setTitle("Warning")
                setMessage("Are you sure you want to refuse?")
                setPositiveButton("Yes") { dialog, which ->
                    Daddy.removeView(Request)
                }
                setNegativeButton("No") { dialog, which ->
                    dialog.dismiss()
                }
            }
            val dialog = builder.create()
            dialog.show()
        }
        Accept.setOnClickListener {
            val builder = AlertDialog.Builder(this)
            builder.apply {
                setMessage("Accepted!")
                setPositiveButton("OK") { dialog, which ->
                    dialog.dismiss()
                    Refuse.visibility = View.GONE
                    Accept.visibility = View.GONE
                    clear3.visibility=View.VISIBLE
                    val backgroundColor = ContextCompat.getColor(context, R.color.LightGray)
                    Request.setBackgroundColor(backgroundColor)
                }
            }
            val dialog = builder.create()
            dialog.show()
        }

        CartBtn.setOnClickListener{
            startActivity(intent4)
        }
        homeAct.setOnClickListener{
            startActivity(intent2)
        }
        linearLayout.setOnClickListener {
            drawerLayout.openDrawer(Gravity.LEFT)
        }
        profileact.setOnClickListener{
            startActivity(intent)
        }
        searchButton.setOnClickListener{
            startActivity(intent3)
        }
    }
}



