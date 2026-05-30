
//hecho por erick

package com.example.amphibians.network

import com.example.amphibians.Amphibian
import retrofit2.http.GET

interface AmphibiansApiService {
    /**
     * Hace una petición GET al endpoint "amphibians"
     * Devuelve una lista con todos los objetos Amphibian del JSON.
     */
    @GET("amphibians")
    suspend fun getAmphibians(): List<Amphibian>
}
