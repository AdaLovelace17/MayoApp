package com.example.rahaApp.RecyclerView1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.rahaApp.NotificationsActivity
import com.example.rahaApp.R

class PayActvity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pay_actvity)
        val Back:ImageView=findViewById(R.id.back)
        val Notification=Intent(this,NotificationsActivity::class.java)
        Back.setOnClickListener{
            startActivity(Notification)
        }
    }
}