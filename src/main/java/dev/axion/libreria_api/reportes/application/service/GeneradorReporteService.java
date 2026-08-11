package dev.axion.libreria_api.reportes.application.service;

import dev.axion.libreria_api.reportes.application.port.in.GenerarReporteUseCase;
import dev.axion.libreria_api.reportes.domain.model.ReporteVentas;
import dev.axion.libreria_api.reportes.domain.port.out.DocumentoGeneratorPort;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class GeneradorReporteService implements GenerarReporteUseCase {

    private final DocumentoGeneratorPort documentoGenerator;
    public GeneradorReporteService(DocumentoGeneratorPort documentoGenerator) {
        this.documentoGenerator = documentoGenerator;
    }

    @Override
    public byte[] generarReporteVentasDiario() {
        List<ReporteVentas.VentaResumen> transacciones = List.of(
                new ReporteVentas.VentaResumen("TKT-001", "10:30 AM", new BigDecimal("450.50")),
                new ReporteVentas.VentaResumen("TKT-002", "12:15 PM", new BigDecimal("299.00"))
        );

        ReporteVentas reporte = new ReporteVentas(
                LocalDate.now(),
                new BigDecimal("749.50"),
                2,
                transacciones
        );

        return documentoGenerator.generarPdfVentas(reporte);
    }
}