package com.example.tieniiltempo

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.tieniiltempo.databinding.ActivityUserBinding
import com.example.tieniiltempo.notifications.NotificationChannels
import com.example.tieniiltempo.view.adapters.UserPageAdapter
import com.google.android.material.tabs.TabLayoutMediator
import com.google.firebase.auth.FirebaseAuth

class UserActivity : AppCompatActivity() {

    private lateinit var binding : ActivityUserBinding
    private lateinit var auth : FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityUserBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()

        val tabLayout = binding.tabLayout
        val viewPager = binding.viewPager

        binding.viewPager.adapter = UserPageAdapter(this)

        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = when(position) {
                0 -> "Activity"
                1 -> "Chat"
                2 -> "Statistics"
                else -> {
                    "Activity"
                }
            }
        }.attach()


    }

}