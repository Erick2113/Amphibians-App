//hecho por erick

package com.example.amphibians.data

import com.example.amphibians.Amphibian

interface AmphibiansRepository {
    // obtiene los datos
    suspend fun getAmphibiansList(): List<Amphibian>
}
