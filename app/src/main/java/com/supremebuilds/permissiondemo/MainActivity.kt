package com.supremebuilds.permissiondemo


import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    // Launcher to request permission
    private val requestCameraPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            if (isGranted) {
                Log.d("PERMISSION", "Camera Permission GRANTED")
            } else {
                Log.d("PERMISSION", "Camera Permission DENIED")
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        checkCameraPermission()
    }

    private fun checkCameraPermission() {
        when {
            // Already granted
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED -> {
                Log.d("PERMISSION", "Already GRANTED")
            }

            // Should show rationale (optional)
            shouldShowRequestPermissionRationale(Manifest.permission.CAMERA) -> {
                Log.d("PERMISSION", "Show rationale here if needed")
                requestCameraPermission.launch(Manifest.permission.CAMERA)
            }

            // First time request
            else -> {
                requestCameraPermission.launch(Manifest.permission.CAMERA)
            }
        }
    }
}
