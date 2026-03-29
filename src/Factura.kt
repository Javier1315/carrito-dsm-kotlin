class Factura {

    fun generar(items: List<ItemCarrito>, total: Double): String {

        if (items.isEmpty()) {
            return "El carrito esta vacio"
        }

        val builder = StringBuilder()

        builder.appendLine("\nFACTURA")
        builder.appendLine("ID | Nombre                     | Cant | Precio | Subtotal")
        builder.appendLine("------------------------------------------------------------------")

        items.forEach {
            val nombre = it.producto.nombre.padEnd(25)
            val cantidad = it.obtenerCantidad().toString().padEnd(4)
            val precio = "$${"%.2f".format(it.producto.precio)}".padEnd(8)
            val subtotal = "$${"%.2f".format(it.subtotal())}"

            builder.appendLine("${it.producto.id.toString().padEnd(3)}| $nombre | $cantidad | $precio | $subtotal")
        }

        builder.appendLine("------------------------------------------------------------------")
        builder.appendLine("TOTAL: $${"%.2f".format(total)}")

        return builder.toString()
    }
}