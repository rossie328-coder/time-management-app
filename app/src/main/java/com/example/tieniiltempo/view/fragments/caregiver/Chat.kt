package com.example.tieniiltempo.view.fragments.caregiver

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ComposeView
import com.example.tieniiltempo.ui.AppColor
import com.example.tieniiltempo.ui.AppShapes
import com.example.tieniiltempo.ui.AppTypography
import com.example.tieniiltempo.view.views.caregiver.CaregiverChatNavigation
import com.example.tieniiltempo.viewModel.caregiver.ChatViewModel

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [Chat.newInstance] factory method to
 * create an instance of this fragment.
 */
class Chat : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return ComposeView(requireContext()).apply {
            val chatViewModel = ChatViewModel()
            setContent {
                var list by remember { mutableStateOf<List<String?>>(emptyList()) }
                LaunchedEffect(Unit) {
                    list = chatViewModel.getCaregiverContacts()
                }
                MaterialTheme(
                    colorScheme = AppColor,
                    shapes = AppShapes,
                    typography = AppTypography
                ) {

                    val messages by chatViewModel.newMessages.collectAsState()

                    Log.d("MESSAGES", messages.toString())

                    CaregiverChatNavigation(list, messages)
                }
            }
        }
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment Chat.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            Chat().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}