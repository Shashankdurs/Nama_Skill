package com.example.a77urs

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.fragment.app.FragmentActivity
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.Marker
import com.google.android.gms.maps.model.MarkerOptions

class MapActivity : FragmentActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap
    private var selectedMarker: Marker? = null
    private lateinit var btnSelectLocation: Button
    private lateinit var locationText: TextView
    private var selectedLocation: LatLng? = null
    private var selectedName: String? = null

    private val LOCATION_PERMISSION_REQUEST_CODE = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_map)

        btnSelectLocation = findViewById(R.id.btnSelectLocation)
        locationText = findViewById(R.id.locationText)

        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)

        btnSelectLocation.setOnClickListener {
            selectedLocation?.let {
                val resultIntent = Intent()
                resultIntent.putExtra("lat", it.latitude)
                resultIntent.putExtra("lng", it.longitude)
                resultIntent.putExtra("name", selectedName ?: "Custom Location (${"%.3f".format(it.latitude)}, ${"%.3f".format(it.longitude)})")
                setResult(RESULT_OK, resultIntent)
                finish()
            }
        }
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap

        val defaultLocation = LatLng(12.9716, 77.5946)
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(defaultLocation, 12f))

        checkLocationPermission()
        addSkillCenterMarkers()

        // Handle clicking on existing markers
        mMap.setOnMarkerClickListener { marker ->
            // If it's the custom marker, don't do special logic
            if (marker == selectedMarker) {
                marker.showInfoWindow()
                return@setOnMarkerClickListener false
            }

            selectedLocation = marker.position
            selectedName = marker.title
            locationText.text = "Selected Skill Center: ${marker.title}"
            btnSelectLocation.visibility = View.VISIBLE
            
            marker.showInfoWindow()
            true
        }

        // Handle clicking on the map for custom locations
        mMap.setOnMapClickListener { latLng ->
            selectedMarker?.remove()
            selectedMarker = mMap.addMarker(
                MarkerOptions()
                    .position(latLng)
                    .title("Selected Custom Location")
            )
            selectedLocation = latLng
            selectedName = null
            locationText.text = "Selected: Custom Spot"
            btnSelectLocation.visibility = View.VISIBLE
        }
    }

    private fun addSkillCenterMarkers() {
        val centers = listOf(
            Triple(LatLng(12.9716, 77.5946), "Namma Skill Center - HQ", "Courses: Mobile Repair, Electrician"),
            Triple(LatLng(12.9352, 77.5359), "Skill Center - West", "Courses: Sewing, Fashion Design"),
            Triple(LatLng(12.9900, 77.6500), "Skill Center - East", "Courses: Coding, Data Entry"),
            Triple(LatLng(12.9100, 77.6000), "Skill Center - South", "Courses: Carpentry, Plumbing"),
            Triple(LatLng(13.0200, 77.5800), "Skill Center - North", "Courses: Beautician, Cooking")
        )

        for (center in centers) {
            mMap.addMarker(
                MarkerOptions()
                    .position(center.first)
                    .title(center.second)
                    .snippet(center.third)
            )
        }
    }

    private fun checkLocationPermission() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), LOCATION_PERMISSION_REQUEST_CODE)
        } else {
            mMap.isMyLocationEnabled = true
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE && grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                mMap.isMyLocationEnabled = true
            }
        }
    }
}