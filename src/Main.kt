fun main() {

    val productos = mutableListOf(
        Producto(1, "Don Quijote de la Mancha", 20.0, 10),
        Producto(2, "Historia de dos ciudades", 15.0, 8),
        Producto(3, "El Principito", 12.0, 15),
        Producto(4, "Harry Potter y la piedra filosofal", 25.0, 12),
        Producto(5, "El Hobbit", 18.0, 10),
        Producto(6, "Sueño en el pabellón rojo", 22.0, 5),
        Producto(7, "El león, la bruja y el ropero", 14.0, 9),
        Producto(8, "Ella", 13.0, 6),
        Producto(9, "El código Da Vinci", 20.0, 11),
        Producto(10, "Piensa y hazte rico", 16.0, 7),
        Producto(11, "El alquimista", 17.0, 14),
        Producto(12, "El guardián entre el centeno", 15.0, 10),
        Producto(13, "El señor de los anillos", 30.0, 6),
        Producto(14, "Cien años de soledad", 19.0, 8),
        Producto(15, "Lolita", 14.0, 5),
        Producto(16, "Heidi", 13.0, 9),
        Producto(17, "Ana de las tejas verdes", 12.0, 7),
        Producto(18, "El nombre de la rosa", 18.0, 6),
        Producto(19, "El diario de Ana Frank", 15.0, 10),
        Producto(20, "Los juegos del hambre", 22.0, 13),
        Producto(21, "Crepúsculo", 21.0, 12),
        Producto(22, "Lo que el viento se llevó", 24.0, 5),
        Producto(23, "Los pilares de la Tierra", 26.0, 6),
        Producto(24, "Divergente", 20.0, 8),
        Producto(25, "1984", 14.0, 11),
        Producto(26, "Orgullo y prejuicio", 13.0, 10),
        Producto(27, "Crimen y castigo", 16.0, 7),
        Producto(28, "Los miserables", 21.0, 6),
        Producto(29, "El retrato de Dorian Gray", 14.0, 9),
        Producto(30, "Drácula", 15.0, 8)
    )

    val carrito = Carrito()
    val repo = CarritoRepository()
    val factura = Factura()


    repo.cargar(carrito, productos)

    carrito.obtenerItems().forEach {
        it.producto.reducirStock(it.obtenerCantidad())
    }

    fun mostrarMenu() {
        println("""
=============== LIBRERÍA ===============
ver        Mostrar todos los libros
agregar    Añadir producto al carrito
eliminar   Quitar producto del carrito
carrito    Ver contenido del carrito
factura    Generar factura
vaciar     Vaciar carrito
salir      Guardar y salir
========================================
""".trimIndent())
    }

    fun leerEntero(msg: String): Int? {
        print(msg)
        return readlnOrNull()?.toIntOrNull()
    }

    fun mostrarProductos() {

        println("\n================ LIBROS ================\n")

        println("ID  | Nombre                     | Precio   | Stock")
        println("---------------------------------------------------------")

        productos.forEach {

            val id = it.id.toString().padEnd(3)

            val nombre = it.nombre
                .take(28)
                .padEnd(28)

            val precio = "$${"%.2f".format(it.precio)}".padEnd(9)

            val stock = it.obtenerStock().toString().padEnd(5)

            println("$id | $nombre | $precio | $stock")
        }

        println("\n========================================\n")
    }

    fun mostrarProducto(p: Producto) {
        println("\nProducto seleccionado:")
        println("${p.id} - ${p.nombre}")
        println("Precio: $${p.precio}")
        println("Stock: ${p.obtenerStock()}")
    }

    fun mostrarCarrito() {
        val items = carrito.obtenerItems()

        if (items.isEmpty()) {
            println("Carrito vacío")
            return
        }

        println("\nID | Nombre                            | Cant | Subtotal")
        println("------------------------------------------------------------")

        items.forEach {
            val nombre = it.producto.nombre.padEnd(25)
            val cantidad = it.obtenerCantidad().toString().padEnd(4)
            val subtotal = "$${"%.2f".format(it.subtotal())}"

            println("${it.producto.id.toString().padEnd(3)}| $nombre | $cantidad | $subtotal")
        }

        println("TOTAL: $${"%.2f".format(carrito.total())}")
    }

    fun manejarResultado(r: ResultadoOperacion) {
        when (r) {
            is ResultadoOperacion.Exito -> println("Operacion exitosa")
            is ResultadoOperacion.SinStock -> println("Cantidad insuficiente")
            is ResultadoOperacion.CantidadInvalida -> println("Cantidad invalida")
            is ResultadoOperacion.ProductoNoEncontrado -> println("Producto no encontrado")
        }
    }

    while (true) {

        mostrarMenu()

        when (readlnOrNull()?.trim()?.lowercase()) {

            "ver" -> mostrarProductos()

            "agregar" -> {
                val id = leerEntero("Ingrese ID: ") ?: continue
                val producto = productos.find { it.id == id } ?: run {
                    println("Producto no encontrado")
                    continue
                }


                mostrarProducto(producto)

                val cantidad = leerEntero("Cantidad: ") ?: continue
                manejarResultado(carrito.agregar(producto, cantidad))
            }

            "eliminar" -> {
                val id = leerEntero("Ingrese ID: ") ?: continue
                manejarResultado(carrito.eliminar(id))
            }

            "carrito" -> mostrarCarrito()

            "factura" -> {

                val items = carrito.obtenerItems()

                if (items.isEmpty()) {
                    println("Carrito vacio")
                    continue
                }

                println(factura.generar(items, carrito.total()))

                carrito.limpiarTrasFactura()

                print("¿Desea continuar? (si/no): ")
                val resp = readlnOrNull()?.lowercase()

                if (resp != "si") {
                    repo.guardar(carrito)
                    println("Fin de la operacion")
                    break
                }
            }

            "vaciar" -> {
                carrito.vaciar()
                println("Carrito vaciado")
            }

            "salir" -> {
                repo.guardar(carrito)
                println("Fin del programa.")
                break
            }

            else -> println("Comando no encontrado")
        }
    }
}