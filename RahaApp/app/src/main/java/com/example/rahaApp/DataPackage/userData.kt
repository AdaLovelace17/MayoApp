package com.example.rahaApp.DataPackage

import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import java.util.Objects

data class userData(
    var username: String = "",
    var email: String = "",
    var bio: String = "",
    var password: String = "",
    var followers: Int = 0,
    var picture: String = "gs://rahaapplication.appspot.com/pr.png",
    var phoneNumber: String = "",
    var wilaya: String = "",
    var Birthday_Date: String = "",
    val services:Boolean=false,
    val followList:HashMap<String, Boolean> = HashMap()
) : DatabaseReference.CompletionListener {
    override fun onComplete(error: DatabaseError?, ref: DatabaseReference) {
        TODO("Not yet implemented")
    }
}

