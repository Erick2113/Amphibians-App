// hecho por erick

package com.example.amphibians.data

import com.example.amphibians.network.AmphibiansApiService

interface AppContainer {
    val amphibiansRepository: AmphibiansRepository
}
