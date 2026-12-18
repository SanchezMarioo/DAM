package com.example.mascota_virtual.datos

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.mascota_virtual.utils.ENERGIA_INCIAL
import com.example.mascota_virtual.utils.FELICIDAD_INCIAL
import com.example.mascota_virtual.utils.HAMBRE_INCIAL
import com.example.mascota_virtual.viewModel.MascotaUIState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "mascota"
)

class MascotaDataStore(context: Context) {
    private val dataStore = context.applicationContext.dataStore
    private val CLAVE_HAMBRE = intPreferencesKey("hambre")
    private val CLAVE_FELICIDAD = intPreferencesKey("felicidad")
    private val CLAVE_ENERGIA = intPreferencesKey("energia")
    private val CLAVE_NOMBRE = stringPreferencesKey("nombre")
    val mascotaDatos: Flow<MascotaUIState> = dataStore.data.map {datos ->
        MascotaUIState(
            hambre = datos[CLAVE_HAMBRE] ?: HAMBRE_INCIAL,
            felicidad = datos[CLAVE_FELICIDAD] ?: FELICIDAD_INCIAL,
            energia = datos[CLAVE_ENERGIA] ?: ENERGIA_INCIAL
        )
    }
    suspend fun alimentar(){

        dataStore.edit { prefs ->
            val hambreActual = prefs[CLAVE_HAMBRE] ?: HAMBRE_INCIAL
            val felicidadActual = prefs[CLAVE_FELICIDAD] ?: FELICIDAD_INCIAL
            prefs[CLAVE_HAMBRE] = (hambreActual - 25).coerceIn(0, 100)
            prefs[CLAVE_FELICIDAD] = (felicidadActual - 10).coerceIn(0, 100) // o +10 si quieres que suba
        }
    }
    suspend fun jugar(){

        dataStore.edit { prefs ->
            val hambreActual = prefs[CLAVE_HAMBRE] ?: HAMBRE_INCIAL
            val felicidadActual = prefs[CLAVE_FELICIDAD] ?: FELICIDAD_INCIAL
            val energiaActual = prefs[CLAVE_ENERGIA] ?: ENERGIA_INCIAL
            prefs[CLAVE_HAMBRE] = (hambreActual + 10).coerceIn(0, 100)
            prefs[CLAVE_FELICIDAD] = (felicidadActual + 15).coerceIn(0, 100)
            prefs[CLAVE_ENERGIA] = (energiaActual - 20).coerceIn(0, 100)
        }
    }
    suspend fun dormir(){
        dataStore.edit { prefs ->
            val hambreActual = prefs[CLAVE_HAMBRE] ?: HAMBRE_INCIAL
            val felicidadActual = prefs[CLAVE_FELICIDAD] ?: FELICIDAD_INCIAL
            val energiaActual = prefs[CLAVE_ENERGIA] ?: ENERGIA_INCIAL
            prefs[CLAVE_HAMBRE] = (hambreActual + 10).coerceIn(0, 100)
            prefs[CLAVE_FELICIDAD] = (felicidadActual - 20).coerceIn(0, 100)
            prefs[CLAVE_ENERGIA] = (energiaActual + 30).coerceIn(0, 100)
        }
    }
    suspend fun cambiarNombre(nombre : String){
        dataStore.edit { prefers->
            prefers[CLAVE_NOMBRE] = nombre
        }
    }

}