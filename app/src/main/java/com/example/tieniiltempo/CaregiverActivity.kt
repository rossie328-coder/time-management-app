package com.example.tieniiltempo

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.tieniiltempo.databinding.ActivityCaregiverBinding
import com.example.tieniiltempo.view.adapters.PageAdapter
import com.google.android.material.tabs.TabLayoutMediator
import com.google.firebase.auth.FirebaseAuth

class CaregiverActivity : AppCompatActivity() {
    private lateinit var binding : ActivityCaregiverBinding
    private lateinit var auth : FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCaregiverBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()

        val tabLayout = binding.tabLayout
        val viewPager = binding.viewPager

        binding.viewPager.adapter = PageAdapter(this)

        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = when(position) {
                0 -> "Activity"
                1 -> "Chat"
                2 -> "Add User"
                else -> {
                    "Activity"
                }
            }
        }.attach()


    }

}