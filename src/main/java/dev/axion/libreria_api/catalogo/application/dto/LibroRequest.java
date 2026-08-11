package dev.axion.libreria_api.catalogo.application.dto;
import java.math.BigDecimal;

public record LibroRequest(
        String titulo,
        String autor,
        String isbn,
        BigDecimal precio,
        String categoria
) {}