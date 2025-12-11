package com.example.prueban2

import Sucursal
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel


class MainViewModel : ViewModel() {

    // Listas globales
    private val _repuestos = mutableStateListOf<Repuesto>()
    val repuestos: List<Repuesto> get() = _repuestos

    private val _sucursales = mutableStateListOf<Sucursal>()
    val sucursales: List<Sucursal> get() = _sucursales

    fun crearRepuesto(repuesto: Repuesto) {
        _repuestos.add(repuesto)
    }

    fun crearSucursal(sucursal: Sucursal) {
        _sucursales.add(sucursal)
    }

    fun ingresarProductoASucursal(idSucursal: Int, repuesto: Repuesto) {
        val suc = _sucursales.find { it.id == idSucursal }
        suc?.agregarRepuesto(repuesto)
    }

    fun modificarStock(idSucursal: Int, serie: String, nuevoStock: Int): Boolean {
        val suc = _sucursales.find { it.id == idSucursal }
        return suc?.modificarStock(serie, nuevoStock) ?: false
    }

    fun eliminarProducto(idSucursal: Int, serie: String): Boolean {
        val suc = _sucursales.find { it.id == idSucursal }
        return suc?.eliminarRepuesto(serie) ?: false
    }

    // Buscar stock del repuesto en todas las sucursales
    fun buscarStockGlobal(serie: String): List<Pair<Sucursal, Int>> {
        val resultados = mutableListOf<Pair<Sucursal, Int>>()

        for (s in _sucursales) {
            val r = s.buscarRepuesto(serie)
            if (r != null) {
                resultados.add(Pair(s, r.stock))
            }
        }
        return resultados
    }
}
