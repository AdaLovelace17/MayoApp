package com.example.rahaApp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.rahaApp.DataPackage.ServiceData
import com.example.rahaApp.RecyclerView1.AdabterMyServices
import com.example.rahaApp.RecyclerView1.PopularServices
import com.example.rahaApp.databinding.ActivityMyServicesBinding
import com.example.rahaApp.databinding.ListServicesBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue

class MyServicesActivity : AppCompatActivity() {
    lateinit var firebaseAuth: FirebaseAuth
    lateinit var binding: ActivityMyServicesBinding
    private lateinit var newArrayList: ArrayList<ServiceData>
    private lateinit var newRecyclerView: RecyclerView
    private lateinit var Services:ServiceData

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_services)
        binding =ActivityMyServicesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        newRecyclerView=findViewById(R.id.recycler1)
        newRecyclerView.layoutManager=LinearLayoutManager(this)
        newArrayList= arrayListOf<ServiceData>()
        firebaseAuth = FirebaseAuth.getInstance()
        Log.d("MyServicesActivity", "I am here")
        GetUserServices()
        binding.backProfile.setOnClickListener{
            finish()
        }


    }

    private fun GetUserServices(){
            val servicesRef = FirebaseDatabase.getInstance().getReference("services")
            val userId = firebaseAuth.currentUser?.uid // Exit if no user is logged in
            Log.d("MyServicesActivity", "I am here 7")
            servicesRef.orderByChild("userId").equalTo(userId)
                .addListenerForSingleValueEvent(object : ValueEventListener {
                    override fun onDataChange(snapshot: DataSnapshot) {
                        Log.d("MyServicesActivity", "I am here 8")
                        if (snapshot.exists()) {
                            Log.d("MyServicesActivity", "I am here 9")
                            for (dataSnapshot in snapshot.children) {
                                Log.d("MyServicesActivity", "I am here 10")
                                val serviceData = dataSnapshot.getValue<ServiceData>() ?: continue // Skip null entries
                                val services=ServiceData(serviceData.servicesId,serviceData.userId,serviceData.pictureService,serviceData.title,serviceData.description,
                                    serviceData.category,serviceData.wilaya,serviceData.price)
                                newArrayList.add(services)
                                Log.d("MyServicesActivity", "I am here 11")
                            }
                        }else {
                            Toast.makeText(this@MyServicesActivity, "No Services!!!!", Toast.LENGTH_SHORT).show()
                        }
                            if (newArrayList.isEmpty()) {
                                Toast.makeText(
                                    this@MyServicesActivity,
                                    "No Services!!",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }else{
                                Log.d("MyServicesActivity", "I am here 11")
                                Log.d(
                                    "MyServicesActivity",
                                    "Setting adapter with - ${newArrayList.size} services"
                                )
                                newRecyclerView.adapter = AdabterMyServices(newArrayList)
                            }
                    }
                    override fun onCancelled(error: DatabaseError) {
                        Log.e("MyServicesActivity", "Error fetching services: ${error.message}")
                    }
                })
    }
}