package com.example.hardwareandsensors

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.ActivityResultCaller
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.appcompat.app.AlertDialog
import java.io.File
import java.io.FileOutputStream

class ImagePicker(private val activity: Activity, private val imageView: ImageView) {

    private val CAMERA_PERMISSION_CODE = 101

    private var cameraLauncher = (activity as ActivityResultCaller).registerForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap: Bitmap? ->
        bitmap?.let {
            // Display in ImageView
            imageView.setImageBitmap(it)
            // Save permanently
            saveBitmap(it)
        }
    }

    private var galleryLauncher = (activity as ActivityResultCaller).registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            imageView.setImageURI(it)
            // Optionally, copy image to internal storage if needed
        }
    }

    /**
     * Show a dialog to choose Camera or Gallery
     */
    fun showImageSourceDialog() {
        val options = arrayOf("Take Photo", "Upload from Gallery")
        AlertDialog.Builder(activity)
            .setTitle("Select Image")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> requestCameraPermission()
                    1 -> openGallery()
                }
            }
            .show()
    }

    /**
     * Request Camera permission dynamically
     */
    private fun requestCameraPermission() {
        if (ContextCompat.checkSelfPermission(activity, Manifest.permission.CAMERA)
            != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                activity,
                arrayOf(Manifest.permission.CAMERA),
                CAMERA_PERMISSION_CODE
            )
        } else {
            openCamera()
        }
    }

    private fun openCamera() {
        cameraLauncher.launch(null)
    }

    private fun openGallery() {
        galleryLauncher.launch("image/*")
    }

    /**
     * Save bitmap to internal storage (private to app)
     */
    private fun saveBitmap(bitmap: Bitmap) {

        val fileName = "photo_${System.currentTimeMillis()}.jpg"
        val file = File(activity.filesDir, fileName)
        FileOutputStream(file).use { out ->
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, out)
        }
        Toast.makeText(activity, "Saved to internal storage: $fileName", Toast.LENGTH_SHORT).show()

    }

    /**
     * Handle permission result from Activity
     * Call this from onRequestPermissionsResult of the activity
     */
    fun handlePermissionResult(requestCode: Int, grantResults: IntArray) {
        if (requestCode == CAMERA_PERMISSION_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCamera()
            } else {
                Toast.makeText(activity, "Camera permission denied", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
