package com.example.myapplication

import android.os.Bundle



import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.textfield.TextInputEditText
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

class LinearLayoutFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_linear_layout, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val nameInput = view.findViewById<TextInputEditText>(R.id.edit_name)
        val emailInput = view.findViewById<TextInputEditText>(R.id.edit_email)
        val phoneInput = view.findViewById<TextInputEditText>(R.id.edit_phone)
        val submitButton = view.findViewById<Button>(R.id.btn_submit)

        submitButton.setOnClickListener {
            val name = nameInput.text.toString()
            val email = emailInput.text.toString()
            val phone = phoneInput.text.toString()

            if (name.isNotEmpty() && email.isNotEmpty() && phone.isNotEmpty()) {
                Toast.makeText(
                    requireContext(),
                    "Form submitted successfully!",
                    Toast.LENGTH_SHORT
                ).show()

                // Clear fields after submission
                nameInput.text?.clear()
                emailInput.text?.clear()
                phoneInput.text?.clear()
            } else {
                Toast.makeText(
                    requireContext(),
                    "Please fill all fields.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}