package com.example.rahaApp

import android.app.ProgressDialog
import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.net.toUri
import com.bumptech.glide.Glide
import com.example.rahaApp.DataPackage.userData
import com.example.rahaApp.DatabaseController.MethodsOnImages
import com.example.rahaApp.databinding.ActivityUserBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.mikhaellopez.circularimageview.CircularImageView

class User: AppCompatActivity() {

    lateinit var firebaseAuth: FirebaseAuth
    lateinit var binding: ActivityUserBinding
    val Images= MethodsOnImages()
    private var imageUri: Uri = Uri.parse("gs://rahaapplication.appspot.com/pr.png")
    var position:Int?=-1
    private lateinit var progressDialog: ProgressDialog


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user)

        binding = ActivityUserBinding.inflate(layoutInflater)
        setContentView(binding.root)
        firebaseAuth = FirebaseAuth.getInstance()
        progressDialog = ProgressDialog(this@User)
        progressDialog.setMessage("Loading...")
        progressDialog.setCancelable(false)
        progressDialog.show()
        getUserDataFromDB()
         binding.edit.setOnClickListener{
            editProfile(binding.bio.text.toString(),binding.fullName.text.toString(),
                binding.email.text.toString(),binding.password.text.toString(),binding.birthdate.text.toString(),
                binding.Phone.text.toString(),binding.wilaya.selectedItem.toString())
        }

        binding.profilePic.setOnClickListener{
            progressDialog.show()
            openGallery()
        }

        savedInstanceState?.let {
            val savedUriString = it.getString("imageUri")
            if (savedUriString != null) {
                imageUri = Uri.parse(savedUriString)
                binding.profilePic.setImageURI(imageUri)
            }
        }
        val items = listOf(
            "Select a Wilaya",
            "Adrar",
            "Chlef",
            "Laghouat",
            "Oum El Bouaghi",
            "Batna",
            "Bejaia",
            "Biskra",
            "Bechar",
            "Blida",
            "Bouira",
            "Tamanrasset",
            "Tebessa",
            "Tlemcen",
            "Tiaret",
            "Tizi Ouzou",
            "Algiers",
            "Djelfa",
            "Jijel",
            "Setif",
            "Saïda",
            "Skikda",
            "Sidi Bel Abbes",
            "Annaba",
            "Guelma",
            "Constantine",
            "Medea",
            "Mostaganem",
            "Msila",
            "Mascara",
            "Ouargla",
            "Oran",
            "El Bayadh ",
            "Illizi ",
            "Bordj Bou Arreridj",
            "Boumerdes ",
            "El Tarf",
            "Tindouf",
            "Tissemsilt",
            "El Oued ",
            "Khenchela",
            "Souk Ahras",
            "Tipaza ",
            "Mila",
            "Aïn Defla",
            "Naama ",
            "Aïn Temouchent",
            "Ghardaia",
            "Relizane",
            "Timimoun",
            "Bordj Badji Mokhtar ",
            "Ouled  Djellal",
            "Béni Abbès",
            "In Salah",
            "In Guezzam",
            "Touggourt",
            "Djanet",
            "El M’Ghaier",
            "El Meniaa"
        )
        val adapter = ArrayAdapter(this@User, android.R.layout.simple_spinner_item, items)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.wilaya.prompt="select your Wilaya"
        binding.wilaya.adapter = adapter
        position = adapter.getPosition(binding.wilaya.selectedItem.toString())

        binding.backProfile.setOnClickListener{
            finish()
        }
    }

    private fun openGallery() {
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        intent.action=Intent.ACTION_GET_CONTENT
        startActivityForResult(intent,100)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100 && resultCode == RESULT_OK && data != null && data.data != null) {
            try {
                imageUri = data.data!!

                Log.e("ProfileActivity", "uri image: ${imageUri}")

                imageUri?.let {
                    val inputStream = contentResolver.openInputStream(it)
                    inputStream?.let { stream ->
                        // Upload the image data to Firebase Storage
                        binding.profilePic.setImageURI(imageUri)
                        Images.uploadImageToFirebase(
                            stream,
                            binding.profilePic
                        ) { downloadUrl, exception ->
                            if (exception != null) {
                                Log.e(
                                    "ProfileActivity",
                                    "Failed to upload image: ${exception.message}"
                                )
                            } else {
                                // Update user profile picture after uploading image
                                firebaseAuth.currentUser?.let { it1 ->
                                    Images.updateUserProfilePicture(
                                        it1, imageUri.toString())
                                }
                                val databaseRef = firebaseAuth.currentUser?.uid?.let { it1 ->
                                    FirebaseDatabase.getInstance()
                                        .getReference("users").child(it1)
                                }
                                databaseRef?.child("picture")?.setValue(imageUri.toString())
                            }
                        }
                    }
                }

                if (imageUri != null) {
                    val bundle = Bundle()
                    bundle.putString("imageUri", imageUri.toString())
                    onSaveInstanceState(bundle)
                }} // Call upload function here}
            catch (e: Exception) {
                Log.e("ProfileActivity", "Error in onActivityResult: ${e.message}")
                e.printStackTrace()
            }
        }
        progressDialog.dismiss()
    }

    private fun editProfile(
        bio: String,
        fullName: String,
        email: String,
        password: String,
        birthDate: String,
       // picture: ConstraintLayout,
        phone: String,
        wilaya: String
    ) {
        val databaseRef = firebaseAuth.currentUser?.uid?.let {
            FirebaseDatabase.getInstance().reference.child("users").child(
                it
            )
        }
        databaseRef?.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()) {
                    val dataUser = snapshot.getValue(userData::class.java)
                    if(bio.isNotEmpty() && fullName.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()
                        && birthDate.isNotEmpty() && phone.isNotEmpty() && wilaya.isNotEmpty()){
                      if(imageUri.toString().equals("gs://rahaapplication.appspot.com/pr.png")){
                            imageUri= dataUser?.picture?.toUri()!!
                        }
                        var Wilaya:String?
                        if(wilaya.equals("Select a Wilaya")){
                             Wilaya=dataUser?.wilaya.toString()
                        }else{
                            Wilaya=wilaya
                        }
                        val user= dataUser?.followers?.toInt()?.let {

                                userData(fullName,email,bio,password,
                                    it, imageUri.toString(),phone,Wilaya,birthDate,false)

                        }
                        databaseRef.setValue(user)
                        Toast.makeText(this@User, "Successfully updated!", Toast.LENGTH_SHORT).show()
                    }else{
                        Toast.makeText(this@User, "Empty fields are not allowed!", Toast.LENGTH_SHORT).show()
                    }
                }}
            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }
        })
        progressDialog.dismiss()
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
                    binding.fullName.setText(dataUser?.username.toString())
                    binding.email.setText(dataUser?.email.toString())
                    binding.password.setText(dataUser?.password.toString())
                    binding.Phone.setText(dataUser?.phoneNumber.toString())
                    binding.birthdate.setText(dataUser?.Birthday_Date.toString())
                    binding.bio.setText(dataUser?.bio.toString())
                    if (position != -1) { // Check if value exists in adapter
                        position?.let { binding.wilaya.setSelection(it) }
                    }
                    Glide.with(binding.profilePic.context)
                        .load(dataUser?.picture ?: imageUri ?: "gs://rahaapplication.appspot.com/pr.png")  // Default image URL
                        .into(binding.profilePic)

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