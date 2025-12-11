import com.example.prueban2.Repuesto
import java.io.Serializable
class Sucursal(
    val id: Int,
    val nombre: String,
    val direccion: String

): Serializable{
    // Lista privada
    private val repuestos = mutableListOf<Repuesto>()

    // Agregar un repuesto a la sucursal
    fun agregarRepuesto(repuesto: Repuesto) {
        repuestos.add(repuesto)
    }

    // Modificar stock de un repuesto
    fun modificarStock(serie: String, nuevoStock: Int): Boolean {
        val rep = repuestos.find { it.serie == serie }
        rep?.stock = nuevoStock
        return rep != null
    }

    // Eliminar un repuesto
    fun eliminarRepuesto(serie: String): Boolean {
        return repuestos.removeIf { it.serie == serie }
    }

    // Obtener todos los repuestos
    fun obtenerRepuestos(): List<Repuesto> {
        return repuestos.toList()
    }

    // Buscar un repuesto dentro de la sucursal
    fun buscarRepuesto(serie: String): Repuesto? {
        return repuestos.find { it.serie == serie }
    }
}