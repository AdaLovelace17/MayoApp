package com.example.rahaApp

import android.app.ProgressDialog
import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.widget.ArrayAdapter
import android.widget.ImageButton
import android.widget.Spinner
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.rahaApp.DataPackage.ServiceData
import com.example.rahaApp.DatabaseController.DatarRepository
import com.example.rahaApp.RecyclerView1.AdabterMyServices
import com.example.rahaApp.databinding.ActivityAddServicesBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class AddServicesActivity : AppCompatActivity() {
    lateinit var firebaseAuth: FirebaseAuth
    lateinit var binding: ActivityAddServicesBinding
    private var imageUri: Uri = Uri.parse("gs://rahaapplication.appspot.com/pr.png")


     var service=DatarRepository(this@AddServicesActivity)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_services)
        val back=findViewById<ImageButton>(R.id.back)

        binding = ActivityAddServicesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        firebaseAuth = FirebaseAuth.getInstance()

        val HomeActivity= Intent(this,HomeActivity::class.java)
        back.setOnClickListener{
            startActivity(HomeActivity)
        }
        setupSpinner()

        binding.Submit.setOnClickListener{
            addService(binding.imageService.toString(),binding.serviceTitle.text.toString(),binding.description.text.toString()
                ,binding.price.text.toString(),binding.WilayaSpinner.selectedItem.toString()
                ,binding.CatSpinner.selectedItem.toString())
        }

        binding.imageService.setOnClickListener{
            openGallery()
        }

        binding.back.setOnClickListener{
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
        if (requestCode == 100 && resultCode == AppCompatActivity.RESULT_OK && data != null && data.data != null) {
            try {
                imageUri = data.data!!
                binding.imageService.setImageURI(imageUri)
             } // Call upload function here}
            catch (e: Exception) {
                Log.e("ProfileActivity", "Error in onActivityResult: ${e.message}")
                e.printStackTrace()
            }
        }}

    private fun setupSpinner() {
        val states = listOf(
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
        val Category= arrayOf("Healthcare ","Elderly Care","Cooking","Carrying","Childcare","Pet Care","Maintenance","Educational","Transportation","Home Care","Emergency Assistance ","other")
        val spinnerStates = findViewById<Spinner>(R.id.WilayaSpinner)
        val spinnerCat = findViewById<Spinner>(R.id.CatSpinner)
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, states)
        val adapter2 = ArrayAdapter(this, android.R.layout.simple_spinner_item, Category)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        adapter2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerStates.adapter = adapter
        spinnerCat.adapter=adapter2
    }

private fun addService(picture:String,title:String,description:String,price:String,wilaya:String,category:String){
        val createUser = DatarRepository(this@AddServicesActivity)
        val user=firebaseAuth.currentUser
    if(title.isNotEmpty() && description.isNotEmpty() && price.isNotEmpty() && category.isNotEmpty() && wilaya.isNotEmpty()){
        if(imageUri.toString().equals("")){
            Toast.makeText(this@AddServicesActivity, "You have to upload an image!!", Toast.LENGTH_SHORT).show()
        }else{
            if(binding.check.isChecked){
        createUser.addServiceToBD(user!!,imageUri.toString(),title,description,price,wilaya,category)}else{
                Toast.makeText(this@AddServicesActivity, "you have to agree to the terms and conditions", Toast.LENGTH_SHORT).show()
        }}
       }else {
        Toast.makeText(this@AddServicesActivity, "Ensure all fields are completed!!", Toast.LENGTH_SHORT).show()
}}
}