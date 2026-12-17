package com.example.mascota_virtual.datos

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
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
    private val CLAVE_NOMBRE = intPreferencesKey("nombre")
    val mascotaDatos: Flow<MascotaUIState> = dataStore.data.map {datos ->
        MascotaUIState(
            hambre = datos[CLAVE_HAMBRE] ?: HAMBRE_INCIAL,
            felicidad = datos[CLAVE_FELICIDAD] ?: FELICIDAD_INCIAL,
            energia = datos[CLAVE_ENERGIA] ?: ENERGIA_INCIAL
        )
    }
    suspend fun alimentar(){

        dataStore.edit { alimentarMascota ->
            MascotaUIState(
                hambre = alimentarMascota[CLAVE_HAMBRE]?.minus(25) ?: 0,
                felicidad = alimentarMascota[CLAVE_FELICIDAD]?.minus(10)?:0

            )
        }
    }
    suspend fun jugar(){

        dataStore.edit { jugarMascota ->
            MascotaUIState(
                hambre = (jugarMascota[CLAVE_HAMBRE]?.plus(10)) ?: 0,
                felicidad = (jugarMascota[CLAVE_FELICIDAD]?.plus(15)) ?: 0,
                energia = (jugarMascota[CLAVE_ENERGIA] ?.minus(20)?:0)
            )
        }
    }
    suspend fun dormir(){
        dataStore.edit { dormirMascota ->
            MascotaUIState(
                hambre = (dormirMascota[CLAVE_HAMBRE]?.plus(10)) ?: 0,
                felicidad = (dormirMascota[CLAVE_ENERGIA] ?.minus(20)?:0),
                energia = (dormirMascota[CLAVE_ENERGIA] ?.plus(30)?: 0)
            )
        }
    }

}