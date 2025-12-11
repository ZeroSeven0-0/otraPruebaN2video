package com.example.prueban2

import Sucursal
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

class BuscarStockActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d("TAG_", "Actividad BuscarStockActivity iniciada")

        setContent {
            val vm: MainViewModel = viewModel()
            BuscarStockForm(vm)
        }
    }
}

@Composable
fun BuscarStockForm(vm: MainViewModel) {

    var serie by remember { mutableStateOf("") }
    var resultados by remember { mutableStateOf(listOf<Pair<Sucursal, Int>>()) }

    // Log para cambios en el campo de búsqueda
    LaunchedEffect(serie) {
        if (serie.isNotEmpty()) {
            Log.d("BuscarStock", "Texto de búsqueda cambiado a: $serie")
        }
    }

    // Log cuando cambian los resultados
    LaunchedEffect(resultados) {
        if (resultados.isNotEmpty()) {
            Log.d("BuscarStock", "Resultados actualizados: ${resultados.size} resultados encontrados")
            resultados.forEachIndexed { index, (sucursal, stock) ->
                Log.d("BuscarStock", "Resultado $index: Sucursal=${sucursal.nombre}, Stock=$stock")
            }
        } else if (serie.isNotEmpty()) {
            Log.d("BuscarStock", "No se encontraron resultados para: $serie")
        }
    }

    Column(Modifier.padding(24.dp)) {

        TextField(
            value = serie,
            onValueChange = { serie = it },
            label = { Text("Serie o nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                Log.d("Boton", "Botón 'Buscar' presionado en BuscarStock")
                Log.d("BuscarStock", "Iniciando búsqueda para: '$serie'")

                if (serie.isNotEmpty()) {
                    Log.d("BuscarStock", "Ejecutando búsqueda en ViewModel")
                    val resultadosBusqueda = vm.buscarStockGlobal(serie)

                    // Log del resultado de la búsqueda
                    if (resultadosBusqueda.isNotEmpty()) {
                        Log.d("BuscarStock", "Búsqueda completada. Encontrados ${resultadosBusqueda.size} resultados")
                    } else {
                        Log.d("BuscarStock", "Búsqueda completada. No se encontraron resultados")
                    }

                    resultados = resultadosBusqueda
                } else {
                    Log.w("BuscarStock", "Campo de búsqueda vacío. No se puede realizar búsqueda.")
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Buscar")
        }

        Spacer(Modifier.height(20.dp))

        // Log cuando se muestran los resultados en la UI
        if (resultados.isNotEmpty()) {
            LaunchedEffect(Unit) {
                Log.d("BuscarStock", "Mostrando ${resultados.size} resultados en pantalla")
            }

            resultados.forEach { (suc, stock) ->
                Text("Sucursal: ${suc.nombre}  |  Stock: $stock")
                Spacer(Modifier.height(10.dp))
            }
        } else if (serie.isNotEmpty()) {
            Log.d("BuscarStock", "Mostrando mensaje: No hay resultados")
            Text("No se encontraron resultados para '$serie'")
        }
    }
}