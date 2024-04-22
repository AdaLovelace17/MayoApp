package com.example.rahaApp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageButton
import android.widget.LinearLayout
import com.google.android.material.floatingactionbutton.FloatingActionButton

class CategoryActivity : AppCompatActivity() {
    private lateinit var CatArr:Array<Int>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)
        val back:ImageButton=findViewById(R.id.back)
        val AddButton: FloatingActionButton =findViewById(R.id.fab)
        val AddActivity=Intent(this,AddServicesActivity::class.java)

        //functions
        AddButton.setOnClickListener{
            startActivity(AddActivity)
        }
        back.setOnClickListener{
            finish()
        }
        var catActivity=Intent(this,ACategoryActivity::class.java)

        CatArr=arrayOf(R.id.c1,R.id.c2,R.id.c3,R.id.c4,R.id.c5,R.id.c6,R.id.c7,R.id.c8,R.id.c9,R.id.c10,R.id.c11,R.id.c12)
        ClickCat(catActivity)
    }
    fun ClickCat(intent: Intent){
        for(Category in CatArr){
            var ClickCat: LinearLayout =findViewById(Category)
            ClickCat.setOnClickListener{
                startActivity(intent)
            }
        }
    }
}