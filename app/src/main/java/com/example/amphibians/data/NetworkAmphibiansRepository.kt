//hecho por erick


package com.example.amphibians.data

import com.example.amphibians.Amphibian
import com.example.amphibians.network.AmphibiansApiService

class NetworkAmphibiansRepository(
    private val amphibiansApiService: AmphibiansApiService
) : AmphibiansRepository {

    // Implementa el contrato llamando directamente al servicio de red
    override suspend fun getAmphibiansList(): List<Amphibian> {
        return amphibiansApiService.getAmphibians()
    }
}
