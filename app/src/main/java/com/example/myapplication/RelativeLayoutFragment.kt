package com.example.myapplication


import android.os.Bundle

import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

class RelativeLayoutFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_relative_layout, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val editButton = view.findViewById<Button>(R.id.btn_edit_profile)

        editButton.setOnClickListener {
            Toast.makeText(
                requireContext(),
                "Edit Profile clicked",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}