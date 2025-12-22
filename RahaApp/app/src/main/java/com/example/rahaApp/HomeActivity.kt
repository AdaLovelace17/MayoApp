package com.example.rahaApp

import android.annotation.SuppressLint
import android.app.ProgressDialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.support.v4.app.INotificationSideChannel
import android.util.Log
import android.view.Gravity
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.TextView
import androidx.drawerlayout.widget.DrawerLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.rahaApp.DataPackage.userData
import com.example.rahaApp.DatabaseController.MethodsOnImages
import com.example.rahaApp.RecyclerView1.AdapterPopularServices
import com.example.rahaApp.RecyclerView1.PopularServices
import com.example.rahaApp.databinding.ActivityHomeBinding
import com.example.rahaApp.databinding.ActivityProfileBinding
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.mikhaellopez.circularimageview.CircularImageView

class HomeActivity : AppCompatActivity() {

    private lateinit var newRecyclerView: RecyclerView
    private lateinit var newArrayList: ArrayList<PopularServices>
    private lateinit var ImageId:Array<Int>
    private lateinit var TitleSer:Array<String>
    private lateinit var ProviderName:Array<String>
    private lateinit var ImageProviderId:Array<Int>
    private lateinit var Price:Array<String>
    private lateinit var Rating:Array<String>
    private lateinit var CatId:Array<Int>
    lateinit var firebaseAuth: FirebaseAuth
    lateinit var binding: ActivityHomeBinding
    private lateinit var progressDialog: ProgressDialog



    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        firebaseAuth = FirebaseAuth.getInstance()
        progressDialog = ProgressDialog(this@HomeActivity)
        progressDialog.setMessage("Loading...")
        progressDialog.setCancelable(false)
        progressDialog.show()

        //variables
        val intent = Intent(this, ProfileActivity::class.java)
        val drawerLayout: DrawerLayout = findViewById(R.id.drawerL)
        val linearLayout: LinearLayout = findViewById(R.id.MenuBtn)
        val profileact:LinearLayout=findViewById(R.id.profilebtn)
        val intent2 = Intent(this, this::class.java)
        val  homeAct: LinearLayout =findViewById(R.id.homebtn)
        val intent3 = Intent(this, SearchActivity::class.java)
        val catIntent = Intent(this, CategoryActivity::class.java)
        val searchButton:LinearLayout=findViewById(R.id.searchbtn)
        val intent4=Intent(this,CartActivity::class.java)
        val CartBtn:LinearLayout=findViewById(R.id.cartbtn)
        val SeeAll:TextView=findViewById(R.id.see_all)
        val SeeAll1:TextView=findViewById(R.id.see_all1)
        val explore:Button=findViewById<Button>(R.id.explore)
        val intentCat=Intent(this,ACategoryActivity::class.java)
        val AddButton:FloatingActionButton=findViewById(R.id.fab)
        val AddActivity=Intent(this,AddServicesActivity::class.java)
        val Notification:ImageView=findViewById(R.id.Notification)
        val NotificationIntent=Intent(this,NotificationsActivity::class.java)

        //functions
        Notification.setOnClickListener{
            startActivity(NotificationIntent)
        }
        AddButton.setOnClickListener{
            startActivity(AddActivity)
        }
        explore.setOnClickListener{
            startActivity(catIntent)
        }
        SeeAll1.setOnClickListener{
            startActivity(intentCat)
        }
        SeeAll.setOnClickListener{
            startActivity(catIntent)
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

        // fill arrays
        CatId= arrayOf(R.id.c1,R.id.c2,R.id.c3,R.id.c4)
        for(Category in CatId){
            findViewById<LinearLayout>(Category).setOnClickListener{
                startActivity(intentCat)
            }
        }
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

        newRecyclerView=findViewById(R.id.recycler1)
        newRecyclerView.layoutManager=LinearLayoutManager(this)
        newRecyclerView.setHasFixedSize(true)
        newArrayList= arrayListOf<PopularServices>()
        GetService()
        username()
    }
    private fun GetService(){
        for(i in ImageId.indices){
            val service=PopularServices(ImageId[i],TitleSer[i], ProviderName[i],ImageProviderId[i],Price[i],Rating[i])
            newArrayList.add(service)
        }
        newRecyclerView.adapter=AdapterPopularServices(newArrayList)
    }

    public fun username() {
        val image= MethodsOnImages()
        val profilePic=findViewById<CircularImageView>(R.id.profilePic)
        val userId = firebaseAuth.currentUser?.uid // Get the current user's ID
        val databaseRef = FirebaseDatabase.getInstance()
            .getReference("users").child(userId!!)
        databaseRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    val dataUser = snapshot.getValue(userData::class.java)
                   binding.fullname.text=dataUser?.username?.toString()
                } else {
                    Log.d("ProfileActivity", "User data not found for ID: $userId")
                }
            }
            override fun onCancelled(error: DatabaseError) {
                Log.e("ProfileActivity", "Error fetching user data: ${error.message}")
            }
        })
        progressDialog.dismiss()
    }

}
