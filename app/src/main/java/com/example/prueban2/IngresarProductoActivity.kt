package com.example.prueban2

import Sucursal
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

class IngresarProductoActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val vm: MainViewModel = viewModel()

            IngresarProductoForm(vm)
        }
    }
}

@Composable
fun IngresarProductoForm(vm: MainViewModel) {

    var sucursalSeleccionada by remember { mutableStateOf<Sucursal?>(null) }
    var repuestoSeleccionado by remember { mutableStateOf<Repuesto?>(null) }
    var nuevoStock by remember { mutableStateOf("") }

    Column(Modifier.padding(24.dp)) {

        Text("Seleccionar Sucursal")
        DropdownMenuSucursal(
            sucursales = vm.sucursales,
            onSelect = { sucursalSeleccionada = it }
        )

        Spacer(Modifier.height(20.dp))

        Text("Seleccionar Repuesto")
        DropdownMenuRepuesto(
            repuestos = vm.repuestos,
            onSelect = { repuestoSeleccionado = it }
        )

        Spacer(Modifier.height(20.dp))

        TextField(
            value = nuevoStock,
            onValueChange = { nuevoStock = it },
            label = { Text("Nuevo stock") }
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                if (sucursalSeleccionada != null && repuestoSeleccionado != null) {
                    val r = repuestoSeleccionado!!
                    val copia = r.copy(stock = nuevoStock.toInt())
                    vm.ingresarProductoASucursal(sucursalSeleccionada!!.id, copia)
                }
            }
        ) { Text("Agregar") }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = {
                if (sucursalSeleccionada != null && repuestoSeleccionado != null) {
                    vm.modificarStock(
                        sucursalSeleccionada!!.id,
                        repuestoSeleccionado!!.serie,
                        nuevoStock.toInt()
                    )
                }
            }
        ) { Text("Modificar") }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = {
                if (sucursalSeleccionada != null && repuestoSeleccionado != null) {
                    vm.eliminarProducto(
                        sucursalSeleccionada!!.id,
                        repuestoSeleccionado!!.serie
                    )
                }
            }
        ) { Text("Eliminar") }
    }
}

@Composable
fun DropdownMenuSucursal(sucursales: List<Sucursal>, onSelect: (Sucursal) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    var seleccionado by remember { mutableStateOf("Seleccione sucursal") }

    Box {
        Button(onClick = { expanded = true }) {
            Text(seleccionado)
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            sucursales.forEach { suc ->
                DropdownMenuItem(
                    text = { Text(suc.nombre) },
                    onClick = {
                        seleccionado = suc.nombre
                        expanded = false
                        onSelect(suc)
                    }
                )
            }
        }
    }
}

@Composable
fun DropdownMenuRepuesto(repuestos: List<Repuesto>, onSelect: (Repuesto) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    var seleccionado by remember { mutableStateOf("Seleccione repuesto") }

    Box {
        Button(onClick = { expanded = true }) {
            Text(seleccionado)
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            repuestos.forEach { rep ->
                DropdownMenuItem(
                    text = { Text(rep.serie) },
                    onClick = {
                        seleccionado = rep.serie
                        expanded = false
                        onSelect(rep)
                    }
                )
            }
        }
    }
}
