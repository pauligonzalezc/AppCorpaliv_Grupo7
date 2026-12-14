package cl.duoc.appcorpaliv.model

data class AccesibilidadUiState(
    val tamanoTexto: Float = 1f,
    val modoTema: ModoTema = ModoTema.SISTEMA,
    val cargado: Boolean = false,
    val mostrarMensaje: Boolean = false
)
