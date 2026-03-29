sealed class ResultadoOperacion {
    object Exito : ResultadoOperacion()
    object SinStock : ResultadoOperacion()
    object CantidadInvalida : ResultadoOperacion()
    object ProductoNoEncontrado : ResultadoOperacion()
}