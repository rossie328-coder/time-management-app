package com.example.tieniiltempo.view.fragments.caregiver

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.platform.ComposeView
import com.example.tieniiltempo.R
import com.example.tieniiltempo.model.repository.UserRepository
import com.example.tieniiltempo.ui.AppColor
import com.example.tieniiltempo.ui.AppShapes
import com.example.tieniiltempo.ui.AppTypography
import com.example.tieniiltempo.view.views.caregiver.CaregiverAddUser
import com.google.firebase.auth.FirebaseAuth
import com.example.tieniiltempo.viewModel.caregiver.AddUserViewModel


// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [AddUser.newInstance] factory method to
 * create an instance of this fragment.
 */
class AddUser : Fragment() {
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
            setContent {
                MaterialTheme(
                    colorScheme = AppColor,
                    shapes = AppShapes,
                    typography = AppTypography
                ) {
                    // invoking repository function in order to get the list of items
                    val auth = FirebaseAuth.getInstance()
                    val repo = UserRepository(auth)
                    val viewModel = AddUserViewModel()

                    CaregiverAddUser(viewModel.getAvailableUsers())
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
         * @return A new instance of fragment AddUser.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            AddUser().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}