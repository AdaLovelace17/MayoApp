package com.example.rahaApp.RecyclerView1

import android.app.Activity
import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import android.widget.Toast
import com.google.firebase.auth.PhoneAuthProvider

class PhoneAuthHelper(private val activity: Activity) {
    private val auth = FirebaseAuth.getInstance()

    fun requestPhoneVerification(phoneNumber: String, callbacks: PhoneAuthProvider.OnVerificationStateChangedCallbacks) {
        PhoneAuthProvider.getInstance().verifyPhoneNumber(
            phoneNumber,
            60, // Timeout duration
            java.util.concurrent.TimeUnit.SECONDS,
            activity,
            callbacks
        )
    }

    fun verifyPhoneNumberWithCode(phone:String,password:String,verificationId: String, verificationCode: String, callback: (Boolean) -> Unit) {
        val credential = PhoneAuthProvider.getCredential(verificationId, verificationCode)
        signInWithPhoneAuthCredential(phone,password, callback)
    }
    fun signInWithPhoneAuthCredential(phone:String,password:String, callback: (Boolean) -> Unit) {
        auth.createUserWithEmailAndPassword(phone,password).addOnCompleteListener{task->
            if (task.isSuccessful) {
                // Sign in success
                Log.d("PhoneAuthHelper", "Verification successful")
                callback(true)
            } else {
                // Sign in failed
                Log.d("PhoneAuthHelper", "Verification failed: ${task.exception?.message}")
                callback(false)
            }
        }

}


}