import java.io.File

class CarritoRepository {

    private val file = File("carrito.txt")

    fun guardar(carrito: Carrito) {

        val contenido = carrito.obtenerItems().joinToString("\n") {
            "${it.producto.id},${it.obtenerCantidad()}"
        }

        file.writeText(contenido)
    }

    fun cargar(carrito: Carrito, productos: List<Producto>) {

        if (!file.exists()) return

        file.readLines().forEach {

            val partes = it.split(",")

            val id = partes.getOrNull(0)?.toIntOrNull()
            val cantidad = partes.getOrNull(1)?.toIntOrNull()

            if (id != null && cantidad != null) {
                val producto = productos.find { it.id == id }
                if (producto != null) {
                    carrito.cargarItem(producto, cantidad)
                }
            }
        }
    }
}