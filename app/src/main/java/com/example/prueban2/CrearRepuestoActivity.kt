package com.example.prueban2

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

class CrearRepuestoActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            CrearRepuestoForm(
                onRepuestoCreado = { repuesto ->
                    Log.d("TAG_", "Repuesto creado exitosamente: ${repuesto.descripcion}")
                    val intent = Intent()
                    intent.putExtra("repuestoKey", repuesto)
                    setResult(RESULT_OK, intent)
                    finish()
                }
            )
        }
    }
}

@Composable
fun CrearRepuestoForm(onRepuestoCreado: (Repuesto) -> Unit) {

    var id by remember { mutableStateOf("") }
    var serie by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var stock by remember { mutableStateOf("") }

    Column(Modifier.padding(24.dp)) {

        // Logs para cambios en los campos
        LaunchedEffect(id) {
            if (id.isNotEmpty()) {
                Log.d("TAG_", "ID cambiado a: $id")
            }
        }

        LaunchedEffect(serie) {
            if (serie.isNotEmpty()) {
                Log.d("TAG_", "Serie cambiada a: $serie")
            }
        }

        LaunchedEffect(descripcion) {
            if (descripcion.isNotEmpty()) {
                Log.d("TAG_", "Descripción cambiada a: $descripcion")
            }
        }

        LaunchedEffect(stock) {
            if (stock.isNotEmpty()) {
                Log.d("TAG_", "Stock cambiado a: $stock")
            }
        }

        OutlinedTextField(
            value = id,
            onValueChange = { id = it },
            label = { Text(stringResource(id = R.string.lbl_id)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = serie,
            onValueChange = { serie = it },
            label = { Text(stringResource(id = R.string.lbl_serie)) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = descripcion,
            onValueChange = { descripcion = it },
            label = { Text(stringResource(id = R.string.lbl_descripcion)) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = stock,
            onValueChange = { stock = it },
            label = { Text(stringResource(id = R.string.lbl_stock)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                Log.d("TAG_", "Botón 'Ingresar/Modificar' presionado")
                Log.d("TAG_", "Datos capturados - ID: $id, Serie: $serie, Descripción: $descripcion, Stock: $stock")

                if (id.isNotEmpty() && serie.isNotEmpty() && descripcion.isNotEmpty() && stock.isNotEmpty()) {
                    try {
                        val repuesto = Repuesto(
                            id = id.toInt(),
                            serie = serie,
                            descripcion = descripcion,
                            stock = stock.toInt()
                        )
                        Log.d("TAG_", "Creando objeto Repuesto: $repuesto")
                        onRepuestoCreado(repuesto)
                    } catch (e: NumberFormatException) {
                        Log.e("TAG_", "Error al convertir números: ${e.message}")
                    }
                } else {
                    Log.w("TAG_", "Faltan campos por completar")
                }
            }
        ) {
            Text(text = stringResource(id = R.string.btn_ingresar_modificar))
        }
    }
}