package com.app.bookride.ui.home

import android.animation.ValueAnimator
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.app.bookride.databinding.FragmentHomeBinding
import com.google.android.gms.maps.*
import com.google.android.gms.maps.model.*
import dagger.hilt.android.AndroidEntryPoint
import com.app.bookride.R
import com.app.bookride.model.searchPlacesResponse.LocationModel

@AndroidEntryPoint
class HomeFragment : Fragment(), OnMapReadyCallback {

    private lateinit var binding: FragmentHomeBinding
    private val viewModel by viewModels<HomeViewModel>()

    private lateinit var googleMap: GoogleMap

    private var startLatLng: LatLng? = null
    private var endLatLng: LatLng? = null

    private var isSelectingStart = true
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)

        setupMap()
        setupUI()

        return binding.root
    }

    // ---------------- MAP ----------------
    private fun setupMap() {
        val mapFragment =
            childFragmentManager.findFragmentById(R.id.map) as SupportMapFragment

        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
    }


    // ---------------- UI ----------------
    private fun setupUI() {

        adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_list_item_1,
            mutableListOf()
        )

        binding.listSuggestions.adapter = adapter

        binding.listSuggestions.visibility = View.GONE

        binding.etStart.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) isSelectingStart = true
        }

        binding.etDestination.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) isSelectingStart = false
        }

        // SEARCH START
        binding.etStart.addTextChangedListener {
            val result = viewModel.search(it.toString())
            showSuggestions(result)
        }

        // SEARCH DESTINATION
        binding.etDestination.addTextChangedListener {
            val result = viewModel.search(it.toString())
            showSuggestions(result)
        }

        // CLICK ITEM
        binding.listSuggestions.setOnItemClickListener { _, _, position, _ ->

            val selectedText = adapter.getItem(position) ?: return@setOnItemClickListener
            val selected = viewModel.search(selectedText).first()

            val latLng = LatLng(selected.lat, selected.lng)

            if (isSelectingStart) {
                startLatLng = latLng
                binding.etStart.setText(selected.name)
            } else {
                endLatLng = latLng
                binding.etDestination.setText(selected.name)
            }

            googleMap.addMarker(
                MarkerOptions().position(latLng).title(selected.name)
            )

            googleMap.animateCamera(
                CameraUpdateFactory.newLatLngZoom(latLng, 12f)
            )

            binding.listSuggestions.visibility = View.GONE
        }

        // ROUTE BUTTON
        binding.btnRoute.setOnClickListener {

            if (startLatLng == null || endLatLng == null) {
                Toast.makeText(requireContext(), "Select both locations", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            drawRoute()
            animateMarker()
        }
    }

    // SEARCH UI
    private fun showSuggestions(list: List<LocationModel>) {
        adapter.clear()
        adapter.addAll(list.map { it.name })
        adapter.notifyDataSetChanged()

        binding.listSuggestions.visibility =
            if (list.isEmpty()) View.GONE else View.VISIBLE
    }

    //  ROUTE
    private fun drawRoute() {

        googleMap.clear()

        val start = startLatLng!!
        val end = endLatLng!!

        googleMap.addMarker(MarkerOptions().position(start).title("Start"))
        googleMap.addMarker(MarkerOptions().position(end).title("End"))

        googleMap.addPolyline(
            PolylineOptions()
                .add(start, end)
                .width(10f)
                .color(android.graphics.Color.BLUE)
        )

        googleMap.animateCamera(
            CameraUpdateFactory.newLatLngZoom(start, 12f)
        )
    }

    // ANIMATION
    private fun animateMarker() {

        val start = startLatLng!!
        val end = endLatLng!!

        val marker = googleMap.addMarker(
            MarkerOptions()
                .position(start)
                .title("Car")
                 .icon(BitmapDescriptorFactory.fromResource(R.drawable.ic_car))
        )

        val animator = ValueAnimator.ofFloat(0f, 1f)
        animator.duration = 5000

        animator.interpolator = android.view.animation.LinearInterpolator()

        animator.addUpdateListener { animation ->

            val v = animation.animatedFraction

            val lat = start.latitude + (end.latitude - start.latitude) * v
            val lng = start.longitude + (end.longitude - start.longitude) * v

            val newPos = LatLng(lat, lng)

            marker?.position = newPos

            //    CAR FOLLOWS
            googleMap.animateCamera(
                CameraUpdateFactory.newLatLngZoom(newPos, googleMap.cameraPosition.zoom)
            )
        }

        animator.start()
    }
}