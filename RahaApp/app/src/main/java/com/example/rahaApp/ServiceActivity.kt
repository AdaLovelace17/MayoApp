package com.example.rahaApp

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.Intent
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.content.ContextCompat
import androidx.core.net.toUri
import androidx.drawerlayout.widget.DrawerLayout
import com.bumptech.glide.Glide
import com.example.rahaApp.DataPackage.ServiceData
import com.example.rahaApp.DataPackage.userData
import com.example.rahaApp.DatabaseController.MethodsOnImages
import com.example.rahaApp.Dialogs.MyDialogFragment
import com.example.rahaApp.databinding.ActivityServiceBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue
import com.mikhaellopez.circularimageview.CircularImageView

class ServiceActivity : AppCompatActivity() {

    lateinit var firebaseAuth: FirebaseAuth
    lateinit var binding: ActivityServiceBinding
    lateinit private var ServiceInfo:ArrayList<String>

    @SuppressLint("ResourceAsColor")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service)
        binding = ActivityServiceBinding.inflate(layoutInflater)
        setContentView(binding.root)
        firebaseAuth = FirebaseAuth.getInstance()
        UserService()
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
        val like:ImageView=findViewById(R.id.like)
        val edit: Button =findViewById<Button>(R.id.edit)
        val AddActivity=Intent(this,AddServicesActivity::class.java)
        val follow:ImageButton=findViewById(R.id.followButton)

        //setOnclick
        follow.setOnClickListener{
            if(follow.backgroundTintList == ContextCompat.getColorStateList(this, R.color.purple)){
                follow.backgroundTintList = ContextCompat.getColorStateList(this, R.color.gray)
            }else{
                follow.backgroundTintList = ContextCompat.getColorStateList(this, R.color.purple)
            }
        }

        edit.setOnClickListener{
            startActivity(AddActivity)
        }
        like.setOnClickListener{
            if (like.drawable.constantState == ContextCompat.getDrawable(this, R.drawable.emptyheart)?.constantState){
                like.setImageResource(R.drawable.heart)
            } else {
                like.setImageResource(R.drawable.emptyheart)
            }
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
        binding.back.setOnClickListener{
            finish()
        }

        binding.edit.setOnClickListener{
            val dialogFragment = MyDialogFragment(ServiceInfo[0],ServiceInfo[1],ServiceInfo[2],ServiceInfo[3])
            dialogFragment.show(supportFragmentManager, "MyDialogFragment")
        }


    }

    private fun UserService(){
        Log.e("ServiceActivity", "Hi 1")
        val storedServiceId=intent.getStringExtra("serviceId1")
        val storedId=intent.getStringExtra("userId1")
        val storedTitle=intent.getStringExtra("title1")
        val storedWilaya=intent.getStringExtra("wilaya1")
        val storedPicture=intent.getStringExtra("picture1")
        val storedDescription=intent.getStringExtra("description1")
        val storedPrice=intent.getStringExtra("price1")
        val storedCategory=intent.getStringExtra("category1")
        Log.e("ServiceActivity", "Hi 2")
        val storedServiceId2=intent.getStringExtra("serviceId2")
        val storedId2=intent.getStringExtra("userId2")
        val storedTitle2=intent.getStringExtra("title2")
        val storedWilaya2=intent.getStringExtra("wilaya2")
        val storedPicture2=intent.getStringExtra("picture2")
        val storedDescription2=intent.getStringExtra("description2")
        val storedPrice2=intent.getStringExtra("price2")
        val storedCategory2=intent.getStringExtra("category2")

        val X=intent.getStringExtra("X").toString()
        var serviceId:String?=null

        Log.e("ServiceActivity", "Hi 3")
        val title=findViewById<TextView>(R.id.title)
        val description=findViewById<TextView>(R.id.description)
        val price=findViewById<TextView>(R.id.price)
        val wilaya=findViewById<TextView>(R.id.wilaya)
        val category=findViewById<TextView>(R.id.category)
        val username=findViewById<TextView>(R.id.username)
        val Picture: ImageView =findViewById(R.id.ServiceImage)
        Log.e("ServiceActivity", "Hi 4")
            if(X=="0"){
                Log.e("ServiceActivity", "Hi 5")
                title.text=storedTitle.toString()
                Log.e("ServiceActivity", "Hi 6")
                description.text=storedDescription.toString()
                Log.e("ServiceActivity", "Hi 7")
                price.text= storedPrice.toString()
                Log.e("ServiceActivity", "Hi 8")
                wilaya.text=storedWilaya.toString()
                Log.e("ServiceActivity", "Hi 9")
                category.text=storedCategory.toString()
                Log.e("ServiceActivity", "Hi 10")
                username(storedId.toString(),username)
                Log.e("ServiceActivity", "Hi 11")
                    Glide.with(binding.ServiceImage.context)
                    .load(storedPicture)
                    .error(R.drawable.t1) // Placeholder for error
                    .into(Picture)
               // binding.ServiceImag
            //e.setImageURI(storedPicture?.toUri())
                serviceId=storedServiceId
            }
        if(X=="1"){
                Log.e("ServiceActivity", "Hi 12")
                title.text=storedTitle2.toString()
                Log.e("ServiceActivity", "Hi 13")
                description.text=storedDescription2.toString()
                Log.e("ServiceActivity", "Hi 14")
                price.text= storedPrice2.toString()
                Log.e("ServiceActivity", "Hi 15")
                wilaya.text=storedWilaya2.toString()
                Log.e("ServiceActivity", "Hi 17")
                category.text=storedCategory2.toString()
                Log.e("ServiceActivity", "Hi 18")
                if (storedId2 != null) {
                    Log.e("ServiceActivity", "Hi 19")
                    username(storedId2.toString(),username)
                }
                Log.e("ServiceActivity", "Hi 20")
                Glide.with(binding.ServiceImage.context)
                    .load(storedPicture2)
                    .error(R.drawable.t1) // Placeholder for error
                    .into(Picture)
            serviceId=storedServiceId2
            //binding.ServiceImage.setImageURI(storedPicture2?.toUri())
            }
        ServiceInfo= arrayListOf(title.text.toString(),description.text.toString(),price.text.toString(),Picture.toString(),wilaya.toString()
        , category.text.toString(),username.text.toString())
        binding.delete.setOnClickListener{
            val builder = AlertDialog.Builder(this)
            builder.apply {
                Log.d("ServiceActivity", "Delete button clicked")
                Log.d("ServiceActivity", "serviceId: $serviceId")
                setTitle("Warning")
                setMessage("Are you sure you want to delete this service?")
                setPositiveButton("Yes") { dialog, which ->
                  val ServicesRef =  FirebaseDatabase.getInstance().reference.child("services")
                                    ServicesRef.child(serviceId.toString()).removeValue().addOnCompleteListener { task ->
                                        if (task.isSuccessful) {
                                            Log.d("ServiceActivity", "Service deleted successfully")
                                            Toast.makeText(this@ServiceActivity, "Successfully deleted!!", Toast.LENGTH_SHORT).show()
                                            finish()
                                        } else {
                                            Log.e("ServiceActivity", "Failed to delete service")
                                            Toast.makeText(this@ServiceActivity, "Failed to delete service", Toast.LENGTH_SHORT).show()
                                            finish()
                                        }
                                    }
                           }
                setNegativeButton("No") { dialog, which ->
                    dialog.dismiss()
                }
            }
            val dialog = builder.create()
            dialog.show()
        }
    }
    public fun username(userId:String,username:TextView) {
        Log.e("ServiceActivity", "Hi 21")
        if(firebaseAuth.currentUser?.uid.toString()==userId.toString()){
        val databaseRef = firebaseAuth.currentUser?.uid?.let {
            FirebaseDatabase.getInstance()
                .getReference("users").child(it)
        }
        databaseRef?.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    val dataUser = snapshot.getValue(userData::class.java)
                    dataUser?.let {
                        username.text = it.username?.toString()
                        Glide.with(binding.profilePic.context)
                            .load(it.picture)
                            .error(R.drawable.t1) // Placeholder for error
                            .into(binding.profilePic)
                    }
                } else {
                    Log.d("ServiceActivity", "User data not found for ID: $userId")
                }
            }
            override fun onCancelled(error: DatabaseError) {
                Log.e("ServiceActivity", "Error fetching user data: ${error.message}")
            }
        })
    }else{
        Log.d("ServiceActivity", "not matching")
    }}
}