package com.example.tieniiltempo.view.adapters

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.tieniiltempo.view.fragments.user.UserActivity
import com.example.tieniiltempo.view.fragments.user.UserStatistics

class UserPageAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int {
        return 3;
    }

    override fun createFragment(position: Int): Fragment {
        when(position) {
            0 -> {
                return UserActivity()
            }
            1 -> {
                return UserChat()
            }
            2 -> {
                return UserStatistics()
            }
            else -> {
                return UserActivity()
            }
        }
    }

}