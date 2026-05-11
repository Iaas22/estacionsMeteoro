package cat.iticbcn.estacionsmeteoro.data.repository

import android.R.attr.id
import cat.iticbcn.estacionsmeteoro.data.model.Registre
import cat.iticbcn.estacionsmeteoro.data.network.EstacionsService

class AuthRepository {
    private val service = EstacionsService()

    suspend fun registerEstacions(nom:String, ubicacio: String,latitud: Double, longitud: Double): Registre? {
        return service.registerEstacio(id, nom, ubicacio, latitud, longitud)
    }
}


