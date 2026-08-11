package dev.axion.libreria_api.reportes.domain.port.out;

import dev.axion.libreria_api.reportes.domain.model.ReporteVentas;

public interface DocumentoGeneratorPort {
    byte[] generarPdfVentas(ReporteVentas reporte);
}