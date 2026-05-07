//package com.app.bookride.repository
//
//import com.app.bookride.model.searchPlacesResponse.Prediction
//import com.app.bookride.network.ApiService
//
//import javax.inject.Inject
//
//
//class CentralRepository @Inject constructor(private val apiService: ApiService)
//{
//
//    suspend fun searchPlacesApi(query: String): List<Prediction> {
//        val apiKey = "AIzaSyC8eTySNjC2kHemnU4DXD3_8nS7FqrsDnY"
//
//        return apiService.searchPlacesApi(query, apiKey).predictions
//    }
//}
//
