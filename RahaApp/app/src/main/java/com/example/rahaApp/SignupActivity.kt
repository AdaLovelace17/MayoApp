package com.example.rahaApp

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.NonNull
import androidx.appcompat.app.AppCompatActivity
import com.example.rahaApp.DatabaseController.DatarRepository
import com.example.rahaApp.DatabaseController.MethodsOnImages
import com.example.rahaApp.databinding.ActivitySignupBinding
import com.example.rahaApp.phoneSaveCofirmation.UserPreferences
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthProvider
import com.google.firebase.database.*
import java.util.*
import java.util.concurrent.TimeUnit
import javax.mail.*


class SignupActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySignupBinding
    private lateinit var firebaseAuth: FirebaseAuth
    lateinit var resendToken: PhoneAuthProvider.ForceResendingToken
    private var verificationId: String? = ""
    private lateinit var callbacks: PhoneAuthProvider.OnVerificationStateChangedCallbacks
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)
        firebaseAuth = FirebaseAuth.getInstance()
        binding.signupButton.setOnClickListener {
            val username = binding.username.text.toString()
            val email = binding.email.text.toString()
            val password = binding.password.text.toString()
            val wilaya = binding.wilaya.selectedItem.toString()
            val confirmPassword = binding.confirmPassword.text.toString()
            val phone = "+213"+binding.phone.text.toString()
            val check = binding.check.isChecked

            if (phone.isNotEmpty() && username.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty() && wilaya.isNotEmpty() && confirmPassword.isNotEmpty()) {
                if (isPhoneNumberValid(phone)) {
                        if(checkForPhoneNumber(phone)){
                            Toast.makeText(this@SignupActivity, "this phone number already exists", Toast.LENGTH_SHORT).show()
                        }else{
                            if (isEmailValid(email)) {
                                if (password == confirmPassword) {
                                    if (check) {
                                        val builder: AlertDialog.Builder = AlertDialog.Builder(this)
                                        builder.apply {
                                            setTitle("which way you prefer to confirm your account?")
                                            setPositiveButton("Phone") { dialog, which ->
                                                PhoneAuthProvider.getInstance().verifyPhoneNumber(
                                                    phone,
                                                    60,
                                                    TimeUnit.SECONDS,
                                                    this@SignupActivity,
                                                    object :
                                                        PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                                                        override fun onVerificationCompleted(
                                                            credential: PhoneAuthCredential
                                                        ) {
                                                            UserPreferences.savePhoneConfirmation(this@SignupActivity,true)
                                                            firebaseAuth.createUserWithEmailAndPassword(phone+"@raha.com", password)
                                                                .addOnSuccessListener {
                                                                            AddMoreUserInfo(username,phone,
                                                                                email,wilaya,"01/01/2000",password,
                                                                                "tell us about you",0,"gs://rahaapplication.appspot.com/pr.png")
                                                                    }
                                                        }
                                                        override fun onVerificationFailed(e: FirebaseException) {
                                                            Toast.makeText(
                                                                applicationContext,
                                                                e.message,
                                                                Toast.LENGTH_SHORT
                                                            ).show()
                                                        }

                                                        override fun onCodeSent(
                                                            verificationId: String,
                                                            token: PhoneAuthProvider.ForceResendingToken
                                                        ) {
                                                            this@SignupActivity.verificationId =
                                                                verificationId
                                                            Toast.makeText(
                                                                applicationContext,
                                                                "Verification code sent",
                                                                Toast.LENGTH_SHORT
                                                            ).show()
                                                            val intent =
                                                                Intent(
                                                                    this@SignupActivity,
                                                                    ConfirmCode::class.java
                                                                )
                                                            intent.putExtra(
                                                                "Vid",
                                                                this@SignupActivity.verificationId
                                                            )
                                                            intent.putExtra(
                                                                "phone",
                                                                phone
                                                            )
                                                            intent.putExtra(
                                                                "email",
                                                                email
                                                            )
                                                            intent.putExtra(
                                                                "password",
                                                                password
                                                            )
                                                            intent.putExtra(
                                                                "username",
                                                                username
                                                            )
                                                            intent.putExtra(
                                                                "wilaya",
                                                                wilaya
                                                            )
                                                            startActivity(intent)
                                                        }
                                                    })
                                            }
                                            setNegativeButton("email") { dialog, which ->
                                                firebaseAuth.createUserWithEmailAndPassword(email, password)
                                                    .addOnSuccessListener {
                                                        val user = firebaseAuth.currentUser
                                                        user?.sendEmailVerification()
                                                            ?.addOnCompleteListener { task ->
                                                                if (task.isSuccessful) {
                                                                    Toast.makeText(applicationContext, "Verification email sent to ${email}", Toast.LENGTH_SHORT).show()
                                                                    AddMoreUserInfo(username,phone,
                                                                        email,wilaya,"01/01/2000",password,
                                                                        "tell us about you",0,"gs://rahaapplication.appspot.com/pr.png")
                                                                    startActivity(Intent(this@SignupActivity, VerifiyEmail::class.java))
                                                                } else {
                                                                    Toast.makeText(
                                                                        applicationContext,
                                                                        "Failed to send verification email: ${task.exception?.message}",
                                                                        Toast.LENGTH_SHORT
                                                                    ).show()
                                                                }
                                                            }

                                                    }?.addOnFailureListener {
                                                        Toast.makeText(
                                                            this@SignupActivity,
                                                            "email already exists, try again!!",
                                                            Toast.LENGTH_SHORT
                                                        ).show()
                                                    }
                                            }

                                            val dialog = builder.create()
                                            dialog.show()
                                        }
                                    } else {
                                        Toast.makeText(
                                            this@SignupActivity,
                                            "You have to agree to the terms and conditions!",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                } else {
                                    Toast.makeText(
                                        this@SignupActivity,
                                        "Passwords do not match",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            } else {
                                Toast.makeText(
                                    this@SignupActivity,
                                    "Invalid email",
                                    Toast.LENGTH_SHORT
                                )
                                    .show()


                            }}
            } else {
                Toast.makeText(this@SignupActivity, "Invalid phone number", Toast.LENGTH_SHORT)
                    .show()
            }
        } else {
            Toast.makeText(this@SignupActivity, "All fields are required", Toast.LENGTH_SHORT)
                .show()
        }
    }

    val SignIn: TextView = findViewById<TextView>(R.id.Signin_)
    SignIn.setOnClickListener{
        startActivity(Intent(this, LoginActivity::class.java))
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
    val adapter = ArrayAdapter(this@SignupActivity, android.R.layout.simple_spinner_item, items)
    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
    binding.wilaya.prompt="select your Wilaya"
    binding.wilaya.adapter = adapter



}

    fun isEmailValid(email: String): Boolean {
        val emailRegex = Regex("^[A-Z0-9a-z._-]+@{1}[A-Za-z0-9.-]+\\.[A-Za-z]{2,64}$")
        return email.matches(emailRegex)
    }
    fun isPhoneNumberValid(phoneNumber: String): Boolean {
        val phoneRegex = Regex("^\\+213[5-7][0-9]{8}$")
        return phoneRegex.matches(phoneNumber)
    }
    private fun signInWithPhoneAuthCredential(credential: PhoneAuthCredential) {
        firebaseAuth.signInWithCredential(credential)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    val user = task.result?.user
                    Toast.makeText(this, "Verification successful", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, HomeActivity::class.java))

                } else {
                    // Phone number verification failed
                    Toast.makeText(this, "Verification failed", Toast.LENGTH_SHORT).show()
                }
            }
    }
    public fun AddMoreUserInfo(username:String ,phoneNumber: String,
                                email: String,wilaya:String,birthdayDate:String,password:String,
                                bio:String,followers:Int,picture:String){
        val createUser = DatarRepository(this@SignupActivity)
        val user=firebaseAuth.currentUser
        createUser.CreatUser(user!!,username,phoneNumber,email,wilaya,birthdayDate,password,bio,followers,picture)

    }

    fun checkForPhoneNumber(number: String?): Boolean {
        val ref = FirebaseDatabase.getInstance().reference.child("users")
        var B =false
        ref.orderByChild("phone").equalTo(number)
            .addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(@NonNull dataSnapshot: DataSnapshot) {
                    if (dataSnapshot.exists())
                        B=true
                    else
                        B=false
                }
                override fun onCancelled(@NonNull databaseError: DatabaseError) {}
            })
        return B
    }

    private fun isPhoneConfirmed(): Boolean {
        val sharedPref = getSharedPreferences("user_preferences", Context.MODE_PRIVATE)
        return sharedPref.getBoolean("phone_confirmed", false)
    }
}
