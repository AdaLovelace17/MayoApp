package com.example.rahaApp.DatabaseController

import android.content.ContentValues.TAG
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.util.Log
import android.widget.ImageView
import androidx.activity.result.contract.ActivityResultContracts
import com.bumptech.glide.Glide
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import com.mikhaellopez.circularimageview.CircularImageView
import java.io.File
import java.io.InputStream
import java.lang.ref.WeakReference
import java.util.UUID

class MethodsOnImages {

    fun uploadImageToFirebase(inputStream:InputStream, image: CircularImageView, callback: (String?, Exception?) -> Unit) {
        val storageRef = FirebaseStorage.getInstance("gs://rahaapplication.appspot.com").getReference("images")
        val filename = UUID.randomUUID().toString() + ".jpg" ?: ".png" // Generate unique filename
        val imageRef = storageRef.child("$filename")
        Log.d(TAG, "Uploading image to Firebase Storage")
        imageRef.putStream(inputStream)
            .addOnSuccessListener { taskSnapshot ->
                Log.d(TAG, "Image upload successful")
                imageRef.downloadUrl.addOnSuccessListener { uri ->
                    val downloadUrl = uri.toString()
                    Log.d(TAG, "Image upload successful")
                    Glide.with(image.context)
                        .load(downloadUrl)
                        .into(image)

                }.addOnFailureListener { exception ->
                    Log.e(TAG, "Failed to get download URL: ${exception.message}")
                }
            }.addOnFailureListener { exception ->
                Log.e(TAG, "Failed to upload image: ${exception.message}")
            }
    }

    fun updateUserProfilePicture(userId: FirebaseUser, imageUrl: String) {
        val databaseRef = FirebaseDatabase.getInstance().getReference("users").child(userId.uid)
        databaseRef.child("picture").setValue(imageUrl)
            .addOnSuccessListener {
                Log.d(TAG, "User profile picture updated successfully")
            }
            .addOnFailureListener { exception ->
                Log.e(TAG, "Failed to update user profile picture: ${exception.message}")
            }
    }
}
