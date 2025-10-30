package com.example.tieniiltempo

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.util.Patterns
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.tieniiltempo.databinding.ActivityLoginBinding
import com.google.firebase.auth.FirebaseAuth
import com.example.tieniiltempo.model.repository.UserRepository
import androidx.lifecycle.lifecycleScope
import com.example.tieniiltempo.model.repository.NotificationRepository
import com.example.tieniiltempo.notifications.NotificationChannels
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {
    private lateinit var notificationRepo: NotificationRepository
    private lateinit var binding : ActivityLoginBinding
    private lateinit var auth : FirebaseAuth
    private lateinit var repo: UserRepository
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()

        binding.loginButton.setOnClickListener {
            login()
        }

        repo = UserRepository(auth)

        binding.signupButton.setOnClickListener {
            // Toast.makeText(applicationContext, "Click su Signup.", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, SignupActivity::class.java))
        }

        val notificationChannels = NotificationChannels()
        notificationChannels.createNotificationChannels(this)
        notificationRepo = NotificationRepository(this)

        requestNotificationPermission()

    }

    private fun login() {
        val email = binding.email
        val password = binding.password

        if(email.text.toString().isEmpty()) {
            email.error = "Please enter email"
        }

        if(password.text.toString().isEmpty()) {
            password.error = "Please enter password"
        }

        if(!Patterns.EMAIL_ADDRESS.matcher(email.text.toString()).matches()) {
            email.error = "Please enter valid email"
        }

        auth.signInWithEmailAndPassword(email.text.toString(), password.text.toString())
            .addOnCompleteListener { task ->
                if(task.isSuccessful) {
                    Toast.makeText(applicationContext, "Log-in completed!", Toast.LENGTH_SHORT).show()
                    // check for the type of user in the DB ('users' collection)

                    Log.d("EMAIL", email.text.toString())

                    var role = ""
                    lifecycleScope.launch {
                        role += repo.checkRole(email.text.toString())

                        if(role == "caregiver") {
                            startActivity(Intent(this@LoginActivity, CaregiverActivity::class.java))
                        } else if(role == "user") {
                            startActivity(Intent(this@LoginActivity, UserActivity::class.java))
                        }
                    }

                    Log.d("ROLE", role)

                } else {
                    Toast.makeText(applicationContext, "Log-in failed. Try again!", Toast.LENGTH_SHORT).show()
                }
            }
    }

    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    1001
                )
            }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (requestCode == 1001) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Log.d("Permissions", "Permission conceded")
                startNotificationListeners()
            } else {
                Log.d("Permissions", "Permission denied")
            }
        }
    }

    private fun startNotificationListeners() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
            == PackageManager.PERMISSION_GRANTED
        ) {
            notificationRepo.checkActivities()
            notificationRepo.checkCaregiverMessages()
            notificationRepo.checkUserMessages()
        }
    }


}