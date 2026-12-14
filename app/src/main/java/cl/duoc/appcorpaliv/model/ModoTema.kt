package cl.duoc.appcorpaliv.model

enum class ModoTema(val texto: String) {
    SISTEMA("Sistema"),
    CLARO("Claro"),
    OSCURO("Oscuro");

    // SISTEMA sigue la configuración del teléfono
    fun esOscuro(sistemaOscuro: Boolean): Boolean = when (this) {
        SISTEMA -> sistemaOscuro
        CLARO -> false
        OSCURO -> true
    }

    companion object {
        // si no hay nada guardado, o el valor no existe, se usa SISTEMA
        fun desdeNombre(nombre: String?): ModoTema = entries.find { it.name == nombre } ?: SISTEMA
    }
}
