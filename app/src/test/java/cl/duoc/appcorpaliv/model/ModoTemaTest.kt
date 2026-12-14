package cl.duoc.appcorpaliv.model

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class ModoTemaTest : StringSpec({

    "SISTEMA sigue la configuración del teléfono" {
        ModoTema.SISTEMA.esOscuro(sistemaOscuro = true) shouldBe true
        ModoTema.SISTEMA.esOscuro(sistemaOscuro = false) shouldBe false
    }

    "CLARO y OSCURO no dependen del teléfono" {
        ModoTema.CLARO.esOscuro(sistemaOscuro = true) shouldBe false
        ModoTema.OSCURO.esOscuro(sistemaOscuro = false) shouldBe true
    }

    "desdeNombre recupera el modo guardado" {
        ModoTema.entries.forEach { ModoTema.desdeNombre(it.name) shouldBe it }
    }

    "desdeNombre usa SISTEMA si no hay valor o no es válido" {
        ModoTema.desdeNombre(null) shouldBe ModoTema.SISTEMA
        ModoTema.desdeNombre("OTRO") shouldBe ModoTema.SISTEMA
    }
})
