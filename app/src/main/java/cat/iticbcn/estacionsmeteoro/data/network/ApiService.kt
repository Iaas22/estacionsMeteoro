package cat.iticbcn.estacionsmeteoro.data.network

import cat.iticbcn.estacionsmeteoro.data.model.Estacio
import cat.iticbcn.estacionsmeteoro.data.model.EstacioRequest
import cat.iticbcn.estacionsmeteoro.data.model.Registre
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    @POST("/estacions/detall")
    suspend fun registerEstacions(@Body request: EstacioRequest): Response<Registre>

    @GET("/estacions/")
    suspend fun getEstacions(
        @Path("id") id: Int
    ): Response<List<Estacio>>

   @GET("/estacions/{id}/registres/avui")
   suspend fun getAvuiEstacio (
       @Path("id") id: Int
   ): Response<List<Estacio>>


   }

