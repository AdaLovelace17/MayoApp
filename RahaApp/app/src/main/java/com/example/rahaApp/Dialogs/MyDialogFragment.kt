package com.example.rahaApp.Dialogs

import android.content.ContentValues
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.Toast
import androidx.core.net.toUri
import androidx.fragment.app.DialogFragment
import com.bumptech.glide.Glide
import com.example.rahaApp.DataPackage.ServiceData
import com.example.rahaApp.DataPackage.userData
import com.example.rahaApp.DatabaseController.DatarRepository
import com.example.rahaApp.MyServicesActivity
import com.example.rahaApp.R
import com.example.rahaApp.databinding.ActivityServiceBinding
import com.example.rahaApp.databinding.DialogLayoutBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue

class MyDialogFragment (private val Title:String,private val Description:String, private val Price:String,private val Picture:String): DialogFragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?

    ): View? {
        return inflater.inflate(R.layout.dialog_layout, container, false)

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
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
        val Category= arrayOf("Select a category","Healthcare "
            ,"Elderly Care","Cooking","Carrying","Childcare"
            ,"Pet Care","Maintenance","Educational","Transportation"
            ,"Home Care","Emergency Assistance ","other")
        val spinnerStates = view?.findViewById<Spinner>(R.id.Wilaya)
        val spinnerCat = view?.findViewById<Spinner>(R.id.Cate)
        val adapter = ArrayAdapter(view.context, android.R.layout.simple_spinner_item, states)
        val adapter2 = ArrayAdapter(view.context, android.R.layout.simple_spinner_item, Category)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        adapter2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerStates?.adapter = adapter
        spinnerCat?.adapter=adapter2
        var arrayList: ArrayList<ServiceData>
        arrayList= arrayListOf<ServiceData>()
        val image=view.findViewById<ImageView>(R.id.imageView)
        val title=view.findViewById<EditText>(R.id.Stitle)
        val description=view.findViewById<EditText>(R.id.Sdescription)
        val price=view.findViewById<EditText>(R.id.Sprice)

        title.setText(Title)
        description.setText(Description)
        price.setText(Price)
        Glide.with(image.context)
            .load(Picture.toUri())
            .error(R.drawable.t1) // Error image if loading fails
            .into(image)

        val cancel =view.findViewById<Button>(R.id.Cancel)
        cancel.setOnClickListener{
            dismiss()
        }
        val edit =view.findViewById<Button>(R.id.editB)
        edit.setOnClickListener{
            val ServicesRef =  FirebaseDatabase.getInstance().reference.child("services")
            var imageUri: Uri? = null
            var firebaseAuth: FirebaseAuth
            firebaseAuth = FirebaseAuth.getInstance()
            ServicesRef?.orderByChild("title")?.equalTo(Title)?.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()) {
                        var services:ServiceData?=null
                        var cate:String?=null
                        var Wilaya:String?=null
                        if(title.text.isNotEmpty() && price.text.isNotEmpty() && description.text.isNotEmpty()){
                            for (dataSnapshot in snapshot.children) {
                                Log.d("MyServicesActivity", "I am here 10")
                                val serviceData = dataSnapshot.getValue<ServiceData>() ?: continue // Skip null entries
                                if(firebaseAuth.currentUser?.uid.toString() ==  serviceData.userId.toString() ){
                                services=ServiceData(serviceData.servicesId,serviceData.userId,serviceData.pictureService
                                    ,serviceData.title,serviceData.description,
                                    serviceData.category,serviceData.wilaya,serviceData.price)
                                }
                            }
                            if(imageUri==null && services!= null){
                                imageUri= services.pictureService.toString().toUri()
                            }
                            if(spinnerStates?.selectedItem.toString() == "Select a Wilaya" ){
                                Wilaya=services?.wilaya.toString()
                            }else{
                                Wilaya=spinnerStates?.selectedItem.toString()
                            }
                            if(spinnerCat?.selectedItem.toString() == "Select a category" ){
                                cate=services?.category.toString()
                            }else{
                                cate=spinnerCat?.selectedItem.toString()
                            }
                        } else {
                            Toast.makeText(view.context, "No Services!!!!", Toast.LENGTH_SHORT).show()
                        }
                            val service=ServiceData(services?.servicesId.toString(),services?.userId.toString()
                                    ,imageUri.toString(),title.text.toString(),description.text.toString(),cate.toString()
                            ,Wilaya.toString(),price.text.toString().toDouble())
                            ServicesRef.child(services?.servicesId.toString()).setValue(service)

                            Toast.makeText(view.context, "Successfully updated!", Toast.LENGTH_SHORT).show()
                        }else{
                            Toast.makeText(view.context, "Empty fields are not allowed!", Toast.LENGTH_SHORT).show()
                        }
                    }

                override fun onCancelled(error: DatabaseError) {
                    TODO("Not yet implemented")
                }
            } )

    }
}}

