//package com.app.bookride.network
//
//import com.app.bookride.model.searchPlacesResponse.GooglePlaceResponse
//import retrofit2.http.GET
//import retrofit2.http.Query
//
//interface ApiService {
//
//    @GET("place/autocomplete/json")
//    suspend fun searchPlacesApi(
//        @Query("input") input: String,
//        @Query("key") apiKey: String
//    ): GooglePlaceResponse
//}