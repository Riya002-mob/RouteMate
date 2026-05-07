package com.app.bookride.ui.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.bookride.repository.DataStoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.app.bookride.utils.*

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val dataStoreRepository: DataStoreRepository
) : ViewModel() {

    // ✅ KEEP THIS (required for your location feature)
    fun saveLocation(
        latitude: String,
        longitude: String,
        country: String,
        state: String,
        city: String,
        zipCode: String,
        address: String
    ) {
        viewModelScope.launch {
            dataStoreRepository.putString(LATITUDE, latitude)
            dataStoreRepository.putString(LONGITUDE, longitude)
            dataStoreRepository.putString(COUNTRY, country)
            dataStoreRepository.putString(STATE, state)
            dataStoreRepository.putString(CITY, city)
            dataStoreRepository.putString(ZIP_CODE, zipCode)
            dataStoreRepository.putString(ADDRESS, address)
        }
    }
}