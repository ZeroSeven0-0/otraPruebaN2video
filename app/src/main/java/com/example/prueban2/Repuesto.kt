package com.example.prueban2
import java.io.Serializable
data class Repuesto (
    val id: Int,
    val serie: String,
    val descripcion: String,
    var stock: Int
): Serializable{

}