package cat.iticbcn.estacionsmeteoro.domain.usecases

import cat.iticbcn.estacionsmeteoro.data.model.Estacio
import cat.iticbcn.estacionsmeteoro.data.repository.EstacionsRepostory

class GetEstacionsUseCase {
    private val repository = EstacionsRepostory()

    suspend operator fun invoke(id: Int): List<Estacio> {
        return repository.getEstacions(id)

    }

    suspend fun get (id: Int): List <Estacio>{
        return repository.getEstacionsAvui(id)
    }
}