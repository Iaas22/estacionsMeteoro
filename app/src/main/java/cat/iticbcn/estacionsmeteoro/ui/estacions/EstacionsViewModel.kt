package cat.iticbcn.estacionsmeteoro.ui.estacions

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cat.iticbcn.estacionsmeteoro.data.model.Estacio
import cat.iticbcn.estacionsmeteoro.domain.usecases.GetEstacionsUseCase
import kotlinx.coroutines.launch

class EstacionsViewModel :ViewModel(){
    private val getEstacionsUseCase = GetEstacionsUseCase()
    val isLoading = MutableLiveData<Boolean>()
    val reserves = MutableLiveData<List<Estacio>>()


    fun loadReserves(id: Int) {
            viewModelScope.launch {
                try {
                    isLoading.postValue(true)
                    val result = getEstacionsUseCase(id)
                    reserves.postValue(result)
                } catch (e: Exception) {
                    reserves.postValue(emptyList())
                } finally {
                    isLoading.postValue(false)
                }
            }
        }
}