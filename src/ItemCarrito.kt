data class ItemCarrito(
    val producto: Producto,
    private var cantidad: Int
) {

    fun obtenerCantidad(): Int = cantidad

    fun aumentarCantidad(cant: Int) {
        if (cant > 0) cantidad += cant
    }

    fun subtotal(): Double {
        return producto.precio * cantidad
    }
}