package dev.axion.libreria_api.ventas.application.dto;
import java.util.List;

public record VentaRequest(Long usuarioId, List<DetalleRequest> items) {}