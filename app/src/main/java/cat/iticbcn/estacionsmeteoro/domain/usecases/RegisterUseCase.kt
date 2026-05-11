package cat.iticbcn.estacionsmeteoro.domain.usecases

import cat.iticbcn.estacionsmeteoro.data.model.Registre
import cat.iticbcn.estacionsmeteoro.data.repository.AuthRepository

class RegisterUseCase {

    private val repository = AuthRepository()

    suspend operator fun invoke(nom: String, ubicacio: String, latitud: Double,longitud: Double): Registre? {
        return repository.registerEstacions(nom, ubicacio, latitud, longitud)
    }
}