package cat.iticbcn.estacionsmeteoro.data.repository

import cat.iticbcn.estacionsmeteoro.data.model.Estacio
import cat.iticbcn.estacionsmeteoro.data.network.EstacionsService

class EstacionsRepostory {

    private val service = EstacionsService()

    suspend fun getEstacions(id: Int): List<Estacio> {
        return service.getEstacions(id)
    }
    suspend fun getEstacionsAvui(id: Int):List<Estacio>{
        return service.getAvuiEstacio(id)
    }

}