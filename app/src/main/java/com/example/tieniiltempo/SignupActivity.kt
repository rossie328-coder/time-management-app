package com.example.tieniiltempo

import com.example.tieniiltempo.model.repository.UserRepository
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.tieniiltempo.databinding.ActivitySignupBinding
import com.example.tieniiltempo.view.views.caregiver.CaregiverActivity
import com.google.firebase.auth.FirebaseAuth


class SignupActivity : AppCompatActivity() {
    private lateinit var binding : ActivitySignupBinding
    private lateinit var auth : FirebaseAuth
    // private lateinit var repo : UserRepositoryInterface
    private lateinit var repo : UserRepository
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()

        repo = UserRepository(auth)

        binding.button.setOnClickListener { createUser() }

    }

    private fun createUser() {
        val email = binding.email
        val password = binding.password
        val radioGroup = binding.roleChoosingId
        val selectedId = radioGroup.checkedRadioButtonId
        val role = findViewById<RadioButton>(selectedId).text.toString()

        if(email.text.toString().isEmpty()) {
            email.error = "Please enter email"
        }

        if(password.text.toString().isEmpty()) {
            password.error = "Please enter password"
        }

        if(!Patterns.EMAIL_ADDRESS.matcher(email.text.toString()).matches()) {
            email.error = "Please enter valid email"
        }

        auth.createUserWithEmailAndPassword(email.text.toString(), password.text.toString())
            .addOnCompleteListener { task ->
                if(task.isSuccessful) {
                    Toast.makeText(applicationContext, "Sign-up completed!", Toast.LENGTH_SHORT).show()
                    // inserting of the user email into the 'user' collection
                    repo.insertUser(email.text.toString(), role)
                    if(role == "user") {
                        startActivity(Intent(this, UserActivity::class.java))
                    } else if(role == "caregiver") {
                        startActivity(Intent(this, CaregiverActivity::class.java))
                    }
                    // startActivity(Intent(this, SettingActivity::class.java))
                } else {
                    Toast.makeText(applicationContext, "Sign-up failed. Try again!", Toast.LENGTH_SHORT).show()
                }
            }
    }

}