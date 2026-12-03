package com.example.karflex

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.material.appbar.MaterialToolbar

class LocationActivity : AppCompatActivity(), OnMapReadyCallback {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_location)

        findViewById<View>(R.id.root).applySystemBarsPadding(top = true, bottom = true)

        findViewById<MaterialToolbar>(R.id.toolbar).apply {
            title = getString(R.string.title_store_location)
            setNavigationOnClickListener { finish() }
        }

        val mapFragment =
            supportFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    // Called when the map is ready to use -6.201733, 106.781592
    override fun onMapReady(googleMap: GoogleMap) {
        val karFlex = LatLng(-6.201733, 106.781592)

        googleMap.addMarker(
            MarkerOptions()
                .position(karFlex)
                .title("KarFlex")
        )

        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(karFlex, 15f))
    }
}