package dev.axion.libreria_api.reportes.infrastructure.adapter.out.document;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import dev.axion.libreria_api.reportes.domain.model.ReporteVentas;
import dev.axion.libreria_api.reportes.domain.port.out.DocumentoGeneratorPort;
import org.springframework.stereotype.Component;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import java.io.ByteArrayOutputStream;

@Component
public class ThymeleafPdfAdapter implements DocumentoGeneratorPort {

    private final TemplateEngine templateEngine;

    public ThymeleafPdfAdapter(TemplateEngine templateEngine) {
        this.templateEngine = templateEngine;
    }

    @Override
    public byte[] generarPdfVentas(ReporteVentas reporte) {
        Context context = new Context();
        context.setVariable("fecha", reporte.getFechaReporte());
        context.setVariable("ingresos", reporte.getIngresosTotales());
        context.setVariable("libros", reporte.getTotalLibrosVendidos());
        context.setVariable("transacciones", reporte.getTransacciones());
        String htmlRenderizado = templateEngine.process("reporte-ventas", context);
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.useFastMode();
            builder.withHtmlContent(htmlRenderizado, null);
            builder.toStream(outputStream);
            builder.run();
            return outputStream.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Error al generar el documento PDF", e);
        }
    }
}