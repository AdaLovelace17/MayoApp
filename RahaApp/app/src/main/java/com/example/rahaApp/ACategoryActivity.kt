package com.example.rahaApp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Gravity
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.drawerlayout.widget.DrawerLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.rahaApp.RecyclerView1.AdapterPopularServices
import com.example.rahaApp.RecyclerView1.PopularServices

class ACategoryActivity : AppCompatActivity() {
    private lateinit var newRecyclerView: RecyclerView
    private lateinit var newArrayList: ArrayList<PopularServices>
    private lateinit var ImageId:Array<Int>
    private lateinit var TitleSer:Array<String>
    private lateinit var ProviderName:Array<String>
    private lateinit var ImageProviderId:Array<Int>
    private lateinit var Price:Array<String>
    private lateinit var Rating:Array<String>
    private var service:MyServicesActivity=MyServicesActivity()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_acategory)
        //var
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
        val back: ImageButton =findViewById(R.id.back)
        val intentCat=Intent(this,CategoryActivity::class.java)
        //functions
        back.setOnClickListener{
            finish()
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
        //adapter
        ImageId=arrayOf(
            R.drawable.n1,
            R.drawable.n2,
            R.drawable.bb,
            R.drawable.bb1,
            R.drawable.t1,
            R.drawable.t2

        )
        TitleSer= arrayOf("woman Nurse","Helping old people","BabySitter","BabySitter And teacher","Children Teacher","HighSchool Teacher")
        ProviderName= arrayOf("Chahat Rima","Aouaidjia Houda","Yasmine Fadhli","Nada Zghid","Nouar Wissal","Aouaidjia Mouna")
        ImageProviderId= arrayOf(R.drawable.profile,R.drawable.profile,R.drawable.pr,R.drawable.profile,R.drawable.profile,R.drawable.pr)
        Price= arrayOf("price:1000DA","price:1500DA","price:1000DA","price:2000DA","price:1500DA","price:1500DA")
        Rating= arrayOf("4.5","2.3","4.0","5.0","4.0","4.0")

        newRecyclerView=findViewById(R.id.recycler2)
        newRecyclerView.layoutManager= LinearLayoutManager(this)
        newRecyclerView.setHasFixedSize(true)
        newArrayList= arrayListOf<PopularServices>()
        GetService()
    }
    private fun GetService(){
        for(i in ImageId.indices){
            val service=PopularServices(ImageId[i],TitleSer[i], ProviderName[i],ImageProviderId[i],Price[i],Rating[i])
            newArrayList.add(service)
        }
        newRecyclerView.adapter= AdapterPopularServices(newArrayList)
    }
}