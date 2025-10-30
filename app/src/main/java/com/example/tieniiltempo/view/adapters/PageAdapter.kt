package com.example.tieniiltempo.view.adapters

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.tieniiltempo.view.fragments.caregiver.Activity
import com.example.tieniiltempo.view.fragments.caregiver.AddUser
import com.example.tieniiltempo.view.fragments.caregiver.Chat

class PageAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int {
        return 3;
    }

    override fun createFragment(position: Int): Fragment {
        when(position) {
            0 -> {
                return Activity()
            }
            1 -> {
                return Chat()
            }
            2 -> {
                return AddUser()
            }
            else -> {
                return Activity()
            }
        }
    }

}