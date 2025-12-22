package com.example.rahaApp

import android.app.Activity
import android.app.ProgressDialog
import android.content.Intent
import android.net.Uri

import android.os.Bundle
import android.provider.ContactsContract.Data
import android.util.Log
import android.view.Gravity
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.net.toUri
import androidx.drawerlayout.widget.DrawerLayout
import com.bumptech.glide.Glide
import com.example.rahaApp.DataPackage.userData
import com.example.rahaApp.DatabaseController.DatarRepository
import com.example.rahaApp.DatabaseController.MethodsOnImages
import com.example.rahaApp.databinding.ActivityProfileBinding
import com.google.android.material.floatingactionbutton.FloatingActionButton import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.ChildEventListener
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue
import com.mikhaellopez.circularimageview.CircularImageView
import com.google.firebase.database.DataSnapshot as DataSnapshot


class ProfileActivity : AppCompatActivity() {


    // Get the FirebaseAuth instance
    lateinit var firebaseAuth: FirebaseAuth
    lateinit var binding: ActivityProfileBinding
    lateinit var userD: DatarRepository
    val Images=MethodsOnImages()
    private val PICK_IMAGE_REQUEST = 1
    private var imageUri:Uri=Uri.parse("gs://rahaapplication.appspot.com/pr.png")
    private lateinit var progressDialog: ProgressDialog


    private var listV: ListView? = null
    private var adapter: ArrayAdapter<String>? = null
    private val data = arrayOf("My services", "Notifications", "Balance", "edit profile", "log out")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)
        firebaseAuth = FirebaseAuth.getInstance()
        val user = firebaseAuth.currentUser
        progressDialog = ProgressDialog(this@ProfileActivity)
        progressDialog.setMessage("Loading...")
        progressDialog.setCancelable(false)
        progressDialog.show()
        if (firebaseAuth.currentUser != null) {
            getUserDataFromDB()
        } else {
            Toast.makeText(this, "you have to try again", Toast.LENGTH_SHORT).show()
        }
        //isaFollower()
        //populateUserProfile()
        val intent = Intent(this, HomeActivity::class.java)
        val intent2 = Intent(this, this::class.java)
        val profileAct: LinearLayout = findViewById(R.id.profilebtn)
        val homeAct: LinearLayout = findViewById(R.id.homebtn)
        listV = findViewById<ListView>(R.id.listView)
        adapter = ArrayAdapter(this, R.layout.simple_list_item_1, data)

        val linearLayout: LinearLayout = findViewById(R.id.MenuBtn)
        val drawerLayout: DrawerLayout = findViewById(R.id.drawerL)
        val intent3 = Intent(this, SearchActivity::class.java)
        val searchButton: LinearLayout = findViewById(R.id.searchbtn)
        val intent4 = Intent(this, CartActivity::class.java)
        val CartBtn: LinearLayout = findViewById(R.id.cartbtn)
        val AddButton: FloatingActionButton = findViewById(R.id.fab)
        val AddActivity = Intent(this, AddServicesActivity::class.java)

        //functions
        AddButton.setOnClickListener {
            startActivity(AddActivity)
        }
        CartBtn.setOnClickListener {
            startActivity(intent4)
        }
        homeAct.setOnClickListener {
            startActivity(intent)
        }
        profileAct.setOnClickListener {
            startActivity(intent2)
        }
        linearLayout.setOnClickListener {
            drawerLayout.openDrawer(Gravity.LEFT)
        }
        searchButton.setOnClickListener {
            startActivity(intent3)
        }
        listV?.adapter = adapter
        listV?.onItemClickListener = AdapterView.OnItemClickListener { parent, view, position, id ->
            when (position) {
                0 -> {
                    startActivity(Intent(this@ProfileActivity, MyServicesActivity::class.java))
                }

                1 -> {
                    val intent = Intent(this@ProfileActivity, NotificationsActivity::class.java)
                    startActivity(intent)
                }

                2 -> {
                    val intent = Intent(this, BalanceActivity::class.java)
                    startActivity(intent)
                }

                3 -> {
                    val intent = Intent(this@ProfileActivity, User::class.java)
                    startActivity(intent)
                }

                4 -> {

                    val intent = Intent(this, LoginActivity::class.java)
                    firebaseAuth.signOut()
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                }
            }
        }
        savedInstanceState?.let {
            val savedUriString = it.getString("imageUri")
            if (savedUriString != null) {
                imageUri = Uri.parse(savedUriString)
                binding.profilePic.setImageURI(imageUri)
            }
        }
     binding.followButton.setOnClickListener{
       followUser()
    }


    }


    public fun getUserDataFromDB() {
        val image=MethodsOnImages()
        val profilePic=findViewById<CircularImageView>(R.id.profilePic)
        val userId = firebaseAuth.currentUser?.uid // Get the current user's ID
        val databaseRef = FirebaseDatabase.getInstance()
            .getReference("users").child(userId!!)
        databaseRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    val dataUser = snapshot.getValue(userData::class.java)
                    binding.username.text = dataUser?.username.toString()// Set empty string if null
                    binding.bio.text = dataUser?.bio.toString()
                    binding.followers.text = dataUser?.followers.toString() ?: "0"
                    Glide.with(binding.profilePic.context)
                        .load(dataUser?.picture ?: imageUri ?: "gs://rahaapplication.appspot.com/pr.png")  // Default image URL
                        .into(profilePic)
                        // binding.profilePic.setImageURI(imageUri)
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
    private fun followUser() { // Pass the followed user's ID

            val currentUserUid = firebaseAuth.currentUser?.uid
            val followedUserRef = currentUserUid?.let {
                FirebaseDatabase.getInstance().getReference("users").child(it)
            }

            followedUserRef?.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()) {
                        val followedUserData = snapshot.getValue(userData::class.java)
                        val followedUserRef =
                            FirebaseDatabase.getInstance().getReference("users").child(currentUserUid)


                        followedUserRef?.addListenerForSingleValueEvent(object : ValueEventListener {
                            override fun onDataChange(snapshot: DataSnapshot) {
                                if (snapshot.exists()) {
                                    val followedUserData = snapshot.getValue(userData::class.java)
                                    val followerCount = followedUserData?.followers ?: 0

                                    if (binding.followButton.backgroundTintList == ContextCompat.getColorStateList(
                                            this@ProfileActivity,
                                            R.color.purple
                                        ) && followedUserData?.followList?.getValue(currentUserUid) == false
                                    ) {
                                        followedUserData?.followers = followerCount + 1
                                        followedUserData?.followList?.put(currentUserUid, true)
                                    } else {
                                        if (followerCount > 0) {
                                            followedUserData?.followers = followerCount - 1
                                            followedUserData?.followList?.remove(currentUserUid)
                                        }
                                    }

                                    followedUserRef.setValue(followedUserData)
                                    binding.followButton.backgroundTintList =
                                        ContextCompat.getColorStateList(this@ProfileActivity, R.color.purple)

                                    Toast.makeText(
                                        this@ProfileActivity,
                                        "You are now following ${followedUserData?.username}",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }

                            override fun onCancelled(error: DatabaseError) {
                                Log.e("ProfileActivity", "Failed to fetch followed user data: ${error.message}")
                            }
                        })
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    Log.e("ProfileActivity", "Failed to fetch current user data: ${error.message}")
                }
            })

    }

    private fun isaFollower(){
        val followedUserRef =
            firebaseAuth.currentUser?.let {
                FirebaseDatabase.getInstance().getReference("users").child(
                    it.uid)
            }
        followedUserRef?.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    val followedUserData = snapshot.getValue(userData::class.java)
                if(followedUserData?.followList?.getValue(firebaseAuth.currentUser?.uid.toString()) == true){
                    binding.followButton.backgroundTintList = ContextCompat.getColorStateList(this@ProfileActivity, R.color.gray)
                }else{
                    binding.followButton.backgroundTintList = ContextCompat.getColorStateList(this@ProfileActivity, R.color.purple)
                }
            }}

            override fun onCancelled(error: DatabaseError) {
                Log.e("ProfileActivity", "Failed to update followers count: ${error.message}")
            }
        })
    }
}







