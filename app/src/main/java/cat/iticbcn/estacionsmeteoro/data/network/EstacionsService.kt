package cat.iticbcn.estacionsmeteoro.data.network

import cat.iticbcn.estacionsmeteoro.core.RetrofitHelper
import cat.iticbcn.estacionsmeteoro.data.model.Estacio
import cat.iticbcn.estacionsmeteoro.data.model.EstacioRequest
import cat.iticbcn.estacionsmeteoro.data.model.Registre
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class EstacionsService {

    private val api = RetrofitHelper.getRetrofit().create(ApiService::class.java)


    suspend fun registerEstacio(
        id: Int,
        nom: String,
        ubicacio: String,
        latitud: Double,
        longitud: Double
    ): Registre? {
        return withContext(Dispatchers.IO) {
            val response =
                api.registerEstacions(EstacioRequest(id, nom, ubicacio, latitud, longitud))
            response.body()
        }
    }


    suspend fun getEstacions(id:Int): List<Estacio> {
        return withContext(Dispatchers.IO) {
            val response = api.getEstacions(id)
            response.body() ?: emptyList()
        }
    }

    suspend fun getAvuiEstacio(id: Int): List <Estacio>{
        return withContext(Dispatchers.IO){
            val response = api.getAvuiEstacio(id)
            response.body() ?:emptyList()
        }
    }
}