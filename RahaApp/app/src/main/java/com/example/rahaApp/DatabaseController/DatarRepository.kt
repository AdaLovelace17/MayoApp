package com.example.rahaApp.DatabaseController

import android.app.Activity
import android.content.ContentValues.TAG
import android.util.Log
import android.widget.Toast
import com.example.rahaApp.DataPackage.FollowersList
import com.example.rahaApp.DataPackage.ServiceData
import com.example.rahaApp.DataPackage.userData
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.FirebaseDatabase


class DatarRepository(private val itemView: Activity) {


        public fun CreatUser(
            user:FirebaseUser, username:String, phoneNumber: String,
            email: String, wilaya:String, birthdayDate:String, password:String,
            bio:String, followers:Int, picture:String){

        val databaseRef = FirebaseDatabase.getInstance().reference.child("users").child(user.uid)
        val userData= userData(username,email,bio,password,followers,picture,phoneNumber,wilaya,birthdayDate,false, HashMap())
        databaseRef.setValue(userData)
            .addOnCompleteListener {
            }
    }

   public fun addServiceToBD(
       user: FirebaseUser,
       picture:String,
       title:String,
       description:String,
       price:String,
       wilaya:String,
       category:String)
   {

       val ServicesRef =  FirebaseDatabase.getInstance().reference.child("services")
       val servicesId=ServicesRef.push().key
       val service= ServiceData(servicesId,user.uid,picture,title,description,category,wilaya,   try {
           price.toDouble()
       } catch (e: NumberFormatException) {
           Toast.makeText(itemView, "You have to add a correct price", Toast.LENGTH_SHORT).show()
           return
       },0,0.0)
       ServicesRef.child(servicesId.toString()).setValue(service) .addOnSuccessListener { documentReference ->
           Toast.makeText(itemView, "Service added !! check your services", Toast.LENGTH_SHORT).show()
           Log.d(TAG, "Service added !! check your services")
       }
           .addOnFailureListener { e ->
               Toast.makeText(itemView, "Error adding service", Toast.LENGTH_SHORT).show()
               Log.w(TAG, "Error adding service", e)
           }
   }

}