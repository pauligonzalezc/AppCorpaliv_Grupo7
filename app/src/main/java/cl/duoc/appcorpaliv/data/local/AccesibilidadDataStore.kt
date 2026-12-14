package cl.duoc.appcorpaliv.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import cl.duoc.appcorpaliv.model.ModoTema
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "preferencias_accesibilidad")

class AccesibilidadDataStore(private val context: Context) {

    private val TAMANO_TEXTO = floatPreferencesKey("tamano_texto")
    private val MODO_TEMA = stringPreferencesKey("modo_tema")

    suspend fun guardarTamanoTexto(tamanoTexto: Float) {
        context.dataStore.edit { preferencias ->
            preferencias[TAMANO_TEXTO] = tamanoTexto
        }
    }

    fun obtenerTamanoTexto(): Flow<Float?> {
        return context.dataStore.data.map { preferencias ->
            preferencias[TAMANO_TEXTO]
        }
    }

    suspend fun guardarModoTema(modoTema: ModoTema) {
        context.dataStore.edit { preferencias ->
            preferencias[MODO_TEMA] = modoTema.name
        }
    }

    fun obtenerModoTema(): Flow<ModoTema> {
        return context.dataStore.data.map { preferencias ->
            ModoTema.desdeNombre(preferencias[MODO_TEMA])
        }
    }
}
