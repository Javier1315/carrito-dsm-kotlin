data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Double,
    private var stock: Int
) {

    fun obtenerStock(): Int = stock

    fun hayStock(cantidad: Int): Boolean {
        return cantidad > 0 && stock >= cantidad
    }

    fun reducirStock(cantidad: Int): Boolean {
        if (!hayStock(cantidad)) return false
        stock -= cantidad
        return true
    }

    fun aumentarStock(cantidad: Int) {
        if (cantidad > 0) stock += cantidad
    }
}