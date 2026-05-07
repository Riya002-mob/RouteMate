package com.app.bookride.ui.home

import androidx.lifecycle.ViewModel
import com.app.bookride.model.searchPlacesResponse.LocationModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor() : ViewModel() {

    private val locations = listOf(

        //  NCR Region
        LocationModel("Delhi", 28.7041, 77.1025),
        LocationModel("New Delhi Railway Station", 28.6429, 77.2195),
        LocationModel("Connaught Place", 28.6315, 77.2167),
        LocationModel("India Gate", 28.6129, 77.2295),
        LocationModel("Gurgaon", 28.4595, 77.0266),
        LocationModel("Cyber City Gurgaon", 28.4949, 77.0880),
        LocationModel("Noida", 28.5355, 77.3910),
        LocationModel("Sector 18 Noida", 28.5689, 77.3260),
        LocationModel("Faridabad", 28.4089, 77.3178),

        //  Uttar Pradesh
        LocationModel("Lucknow", 26.8467, 80.9462),
        LocationModel("Kanpur", 26.4499, 80.3319),
        LocationModel("Agra", 27.1767, 78.0081),
        LocationModel("Varanasi", 25.3176, 82.9739),

        //  Maharashtra
        LocationModel("Mumbai", 19.0760, 72.8777),
        LocationModel("Pune", 18.5204, 73.8567),
        LocationModel("Nagpur", 21.1458, 79.0882),

        //  South India
        LocationModel("Bangalore", 12.9716, 77.5946),
        LocationModel("Chennai", 13.0827, 80.2707),
        LocationModel("Hyderabad", 17.3850, 78.4867),

        //  East India
        LocationModel("Kolkata", 22.5726, 88.3639),

        //  Tourist Places
        LocationModel("Jaipur", 26.9124, 75.7873),
        LocationModel("Goa", 15.2993, 74.1240),
        LocationModel("Manali", 32.2396, 77.1887),
        LocationModel("Shimla", 31.1048, 77.1734),
        LocationModel("Dehradun", 30.3165, 78.0322)
    )

    fun search(query: String): List<LocationModel> {
        if (query.isEmpty()) return emptyList()

        return locations.filter {
            it.name.contains(query, ignoreCase = true)
        }
    }
}