package cl.duoc.appcorpaliv.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.appcorpaliv.data.local.AccesibilidadDataStore
import cl.duoc.appcorpaliv.model.AccesibilidadUiState
import cl.duoc.appcorpaliv.model.ModoTema
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AccesibilidadViewModel(application: Application) : AndroidViewModel(application) {

    private val accesibilidadDataStore = AccesibilidadDataStore(context = application)

    private val _estado = MutableStateFlow(AccesibilidadUiState())
    val estado: StateFlow<AccesibilidadUiState> = _estado

    init {
        cargarPreferencias()
    }

    fun cargarPreferencias() {
        viewModelScope.launch {
            _estado.value = AccesibilidadUiState(
                tamanoTexto = accesibilidadDataStore.obtenerTamanoTexto().first() ?: 1f,
                modoTema = accesibilidadDataStore.obtenerModoTema().first(),
                cargado = true
            )
        }
    }

    fun onTamanoTextoChange(valor: Float) {
        _estado.update { it.copy(tamanoTexto = valor) }
    }

    fun onModoTemaChange(modoTema: ModoTema) {
        _estado.update { it.copy(modoTema = modoTema) }
    }

    fun guardarPreferencias() {
        viewModelScope.launch {
            accesibilidadDataStore.guardarTamanoTexto(_estado.value.tamanoTexto)
            accesibilidadDataStore.guardarModoTema(_estado.value.modoTema)

            _estado.update { it.copy(mostrarMensaje = true) }

            delay(2000)

            _estado.update { it.copy(mostrarMensaje = false) }
        }
    }
}
