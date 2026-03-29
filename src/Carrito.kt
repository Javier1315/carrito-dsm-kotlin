class Carrito {

    private val items = mutableListOf<ItemCarrito>()

    fun agregar(producto: Producto, cantidad: Int): ResultadoOperacion {

        if (cantidad <= 0) return ResultadoOperacion.CantidadInvalida

        if (!producto.reducirStock(cantidad)) {
            return ResultadoOperacion.SinStock
        }

        val existente = items.find { it.producto.id == producto.id }

        if (existente != null) {
            existente.aumentarCantidad(cantidad)
        } else {
            items.add(ItemCarrito(producto, cantidad))
        }

        return ResultadoOperacion.Exito
    }

    fun eliminar(id: Int): ResultadoOperacion {

        val item = items.find { it.producto.id == id }
            ?: return ResultadoOperacion.ProductoNoEncontrado

        item.producto.aumentarStock(item.obtenerCantidad())
        items.remove(item)

        return ResultadoOperacion.Exito
    }

    fun vaciar() {

        items.forEach {
            it.producto.aumentarStock(it.obtenerCantidad())
        }

        items.clear()
    }

    fun limpiarTrasFactura() {

        items.clear()
    }

    fun total(): Double {
        return items.sumOf { it.subtotal() }
    }

    fun obtenerItems(): List<ItemCarrito> = items.toList()

    fun cargarItem(producto: Producto, cantidad: Int) {
        val existente = items.find { it.producto.id == producto.id }

        if (existente != null) {
            existente.aumentarCantidad(cantidad)
        } else {
            items.add(ItemCarrito(producto, cantidad))
        }
    }
}