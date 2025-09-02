package com.example.myapplication

import android.os.Bundle
import androidx.fragment.app.Fragment



import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast

class ConstraintLayoutFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_constraint_layout, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val buyButton = view.findViewById<Button>(R.id.btn_buy_now)

        buyButton.setOnClickListener {
            Toast.makeText(
                requireContext(),
                "Product added to cart!",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}