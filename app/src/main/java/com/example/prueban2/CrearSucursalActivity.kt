package com.example.prueban2

import Sucursal
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

class CrearSucursalActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d("TAG_", "Actividad CrearSucursalActivity iniciada")

        setContent {
            CrearSucursalForm(
                onSucursalCreada = { sucursal ->
                    Log.d("TAG_", "Sucursal creada exitosamente: ${sucursal.nombre}")
                    val intent = Intent()
                    intent.putExtra("sucursalKey", sucursal)
                    setResult(RESULT_OK, intent)
                    finish()
                }
            )
        }
    }
}

@Composable
fun CrearSucursalForm(onSucursalCreada: (Sucursal) -> Unit) {

    var id by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }

    // Logs para cambios en los campos
    LaunchedEffect(id) {
        if (id.isNotEmpty()) {
            Log.d("TAG_", "ID sucursal cambiado a: $id")
        }
    }

    LaunchedEffect(nombre) {
        if (nombre.isNotEmpty()) {
            Log.d("TAG_", "Nombre cambiado a: $nombre")
        }
    }

    LaunchedEffect(direccion) {
        if (direccion.isNotEmpty()) {
            Log.d("TAG_", "Dirección cambiada a: $direccion")
        }
    }

    Column(Modifier.padding(24.dp)) {

        Spacer(Modifier.height(16.dp))

        TextField(
            value = id,
            onValueChange = { id = it },
            label = { Text("ID sucursal") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        TextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        TextField(
            value = direccion,
            onValueChange = { direccion = it },
            label = { Text("Dirección") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                Log.d("TAG_", "Botón 'Guardar' presionado en CrearSucursal")
                Log.d("TAG_", "Datos capturados - ID: $id, Nombre: $nombre, Dirección: $direccion")

                if (id.isNotEmpty() && nombre.isNotEmpty() && direccion.isNotEmpty()) {
                    try {
                        val sucursal = Sucursal(
                            id = id.toInt(),
                            nombre = nombre,
                            direccion = direccion
                        )
                        Log.d("TAG_", "Creando objeto Sucursal: $sucursal")
                        onSucursalCreada(sucursal)
                    } catch (e: NumberFormatException) {
                        Log.e("TAG_", "Error al convertir ID a número: ${e.message}")
                    }
                } else {
                    Log.w("TAG_", "Faltan campos por completar")
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = stringResource(id = R.string.btn_ingresar_modificar))
        }
    }
}