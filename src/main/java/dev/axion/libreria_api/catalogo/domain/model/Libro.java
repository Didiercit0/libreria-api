package dev.axion.libreria_api.catalogo.domain.model;

import java.math.BigDecimal;

public class Libro {
    private Long id;
    private String titulo;
    private String autor;
    private String isbn;
    private BigDecimal precio;
    private String categoria;
    private boolean disponible;

    public Libro(Long id, String titulo, String autor, String isbn, BigDecimal precio, String categoria, boolean disponible) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.precio = precio;
        this.categoria = categoria;
        this.disponible = disponible;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
    public String getCategoria() { return categoria; } // <-- Nuevo
    public void setCategoria(String categoria) { this.categoria = categoria; } // <-- Nuevo
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}