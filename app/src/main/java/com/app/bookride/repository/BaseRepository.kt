package com.app.bookride.repository


import com.app.bookride.utils.Resource
import org.json.JSONObject
import retrofit2.HttpException

open class BaseRepository {

    suspend fun <T> safeApiCall(apiCall: suspend () -> T): Resource<T> {
        return try {
            val result = apiCall()
            Resource.success(result)
        } catch (e: HttpException) {
            val errorBody = e.response()?.errorBody()?.string()
            val errorMessage = try {
                val json = JSONObject(errorBody ?: "")
                json.optString("responseMessage", e.message())
            } catch (ex: Exception) {
                e.message()
            }
            Resource.error(errorMessage ?: "Something went wrong!", null)
        } catch (e: Exception) {
            Resource.error(e.localizedMessage ?: "Unexpected error", null)
        }
    }
}
