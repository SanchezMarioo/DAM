package com.example.hucha.datos

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.hucha.utils.CANTIDADES_OBJETIVO
import com.example.hucha.utils.INGRESOS_INICIALES
import com.example.hucha.utils.SALDO_INICIAL
import com.example.hucha.utils.ingresos
import com.example.hucha.viewmodel.CANTIDADES_INGRESO
import com.example.hucha.viewmodel.HuchaUiState
import com.example.hucha.viewmodel.OBJETIVOS_DISPONIBLES
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "hucha"
)
class HuchaDataStore(context: Context){

    private val dataStore =
        context.applicationContext.dataStore
    private val CLAVE_SALDO =
        intPreferencesKey("saldo")
    private val CLAVE_OBJETIVO =
        intPreferencesKey("objetivo")
    private val CLAVE_INGRESO =
        intPreferencesKey("ingreso")
    val datos : Flow<HuchaUiState> = dataStore.data.map { preferences ->
        HuchaUiState(
            saldo = preferences[CLAVE_SALDO] ?: 0,
            objetivo = preferences[CLAVE_OBJETIVO] ?: 0,
            ingresos = preferences[CLAVE_INGRESO] ?: 0

        )
    }
    suspend fun ingresar(cantidad : Int){
        if(cantidad !in CANTIDADES_INGRESO){
            return
        }
        dataStore.edit { edit ->
            val saldoActual = edit[CLAVE_SALDO] ?: SALDO_INICIAL
            val ingresosActuales = edit[CLAVE_INGRESO] ?: INGRESOS_INICIALES
            edit[CLAVE_SALDO] = (saldoActual + cantidad)
            edit[CLAVE_INGRESO] = ingresosActuales + 1
        }
    }
    suspend fun retirar(){
        dataStore.edit { preferencias ->
            val saldoActual = preferencias[CLAVE_SALDO] ?: SALDO_INICIAL
            if(saldoActual >= 5){
                preferencias[CLAVE_SALDO] = saldoActual - 5
            }
        }
    }
    suspend fun cambiarObjetivo(objetivo : Double){
        if (objetivo in CANTIDADES_OBJETIVO){
            dataStore.edit { preferencias ->
                preferencias[CLAVE_OBJETIVO] = objetivo.toInt()
            }
        }
    }
    suspend fun vaciarHucha(){
        dataStore.edit { preferencias ->
            preferencias[CLAVE_SALDO] = SALDO_INICIAL
            preferencias[CLAVE_INGRESO] = INGRESOS_INICIALES
        }
    }

}
