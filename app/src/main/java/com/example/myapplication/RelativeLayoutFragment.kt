package com.example.myapplication

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.drawable.Drawable
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment

class RelativeLayoutFragment : Fragment() {

    private lateinit var coverImage: ImageView
    private val PREFS_NAME = "app_prefs"
    private val IMAGE_URI_KEY = "cover_image_uri"

    // Launcher for picking image
    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val uri = result.data?.data
            if (uri != null) {
                // Persist permission
                try {
                    requireContext().contentResolver.takePersistableUriPermission(
                        uri,
                        Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                    )
                } catch (e: SecurityException) {
                    e.printStackTrace()
                }

                // Save URI
                saveImageUri(uri)

                // Display immediately
                loadImageFromUri(uri)
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_relative_layout, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        coverImage = view.findViewById(R.id.cover_image)
        val editButton = view.findViewById<Button>(R.id.btn_edit_profile)

        // Load saved image if available
        val savedUriString = requireContext()
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(IMAGE_URI_KEY, null)

        if (savedUriString != null) {
            loadImageFromUri(Uri.parse(savedUriString))
        }

        editButton.setOnClickListener {
            Toast.makeText(requireContext(), "Edit Profile clicked", Toast.LENGTH_SHORT).show()
            openImagePicker()
        }
    }

    private fun openImagePicker() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            type = "image/*"
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION)
            addFlags(Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
            addFlags(Intent.FLAG_GRANT_PREFIX_URI_PERMISSION)
        }
        pickImageLauncher.launch(intent)
    }

    private fun saveImageUri(uri: Uri) {
        val prefs = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(IMAGE_URI_KEY, uri.toString()).apply()
    }

    private fun loadImageFromUri(uri: Uri) {
        try {
            val inputStream = requireContext().contentResolver.openInputStream(uri)
            if (inputStream != null) {
                val drawable: Drawable? = Drawable.createFromStream(inputStream, uri.toString())
                coverImage.setImageDrawable(drawable)
                inputStream.close()
            } else {
                coverImage.setImageResource(R.drawable.cover_image) // fallback
            }
        } catch (e: Exception) {
            e.printStackTrace()
            coverImage.setImageResource(R.drawable.cover_image) // fallback
        }
    }
}
