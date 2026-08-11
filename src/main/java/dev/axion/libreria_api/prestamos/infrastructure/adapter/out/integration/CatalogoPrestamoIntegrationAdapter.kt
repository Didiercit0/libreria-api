package dev.axion.libreria_api.prestamos.infrastructure.adapter.out.integration

import dev.axion.libreria_api.catalogo.application.dto.LibroResponse
import dev.axion.libreria_api.prestamos.domain.port.out.CatalogoPrestamoIntegrationPort
import org.springframework.stereotype.Component

@Component
class CatalogoPrestamoIntegrationAdapter(consultarCatalogo: ConsultarCatalogoUseCase) :
    CatalogoPrestamoIntegrationPort {
    private val consultarCatalogo: ConsultarCatalogoUseCase

    init {
        this.consultarCatalogo = consultarCatalogo
    }

    override fun existeLibroActivo(isbn: String?): Boolean {
        try {
            val libro: LibroResponse = consultarCatalogo.obtenerPorIsbn(isbn)
            return libro.disponible
        } catch (e: RuntimeException) {
            return false
        }
    }
}