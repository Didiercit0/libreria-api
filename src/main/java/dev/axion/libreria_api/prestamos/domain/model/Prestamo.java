package dev.axion.libreria_api.prestamos.domain.model;

import java.time.LocalDateTime;

public class Prestamo {
    private Long id;
    private Long usuarioId;
    private String isbn;
    private TipoPrestamo tipo;
    private EstadoPrestamo estado;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaDevolucionEsperada;
    private LocalDateTime fechaDevolucionReal;

    public Prestamo(Long id, Long usuarioId, String isbn, TipoPrestamo tipo) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.isbn = isbn;
        this.tipo = tipo;
        this.estado = EstadoPrestamo.EN_CURSO;
        this.fechaInicio = LocalDateTime.now();
        this.fechaDevolucionEsperada = calcularFechaEsperada(tipo, this.fechaInicio);
    }

    public Prestamo(Long id, Long usuarioId, String isbn, TipoPrestamo tipo, EstadoPrestamo estado,
                    LocalDateTime fechaInicio, LocalDateTime fechaDevolucionEsperada, LocalDateTime fechaDevolucionReal) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.isbn = isbn;
        this.tipo = tipo;
        this.estado = estado;
        this.fechaInicio = fechaInicio;
        this.fechaDevolucionEsperada = fechaDevolucionEsperada;
        this.fechaDevolucionReal = fechaDevolucionReal;
    }

    private LocalDateTime calcularFechaEsperada(TipoPrestamo tipo, LocalDateTime inicio) {
        if (tipo == TipoPrestamo.INTERNO_SALA) {
            return inicio.withHour(20).withMinute(0).withSecond(0);
        } else {
            return inicio.plusDays(7);
        }
    }

    public void registrarDevolucion() {
        this.fechaDevolucionReal = LocalDateTime.now();
        if (this.fechaDevolucionReal.isAfter(this.fechaDevolucionEsperada)) {
            this.estado = EstadoPrestamo.RETRASADO;
        } else {
            this.estado = EstadoPrestamo.DEVUELTO;
        }
    }

    public Long getId() { return id; }
    public Long getUsuarioId() { return usuarioId; }
    public String getIsbn() { return isbn; }
    public TipoPrestamo getTipo() { return tipo; }
    public EstadoPrestamo getEstado() { return estado; }
    public LocalDateTime getFechaInicio() { return fechaInicio; }
    public LocalDateTime getFechaDevolucionEsperada() { return fechaDevolucionEsperada; }
    public LocalDateTime getFechaDevolucionReal() { return fechaDevolucionReal; }
}