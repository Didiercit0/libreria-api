package dev.axion.libreria_api.ventas.domain.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

public class Venta {
    private Long id;
    private Long usuarioId;
    private LocalDateTime fechaHora;
    private List<DetalleVenta> detalles;
    private BigDecimal subtotalGeneral;
    private BigDecimal impuestos;
    private BigDecimal total;
    private EstadoVenta estado;

    private static final BigDecimal TASA_IVA = new BigDecimal("0.16");

    public Venta(Long id, Long usuarioId, List<DetalleVenta> detalles) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.fechaHora = LocalDateTime.now();
        this.detalles = detalles;
        this.estado = EstadoVenta.COMPLETADA;
        calcularTotales();
    }

    private void calcularTotales() {
        this.subtotalGeneral = detalles.stream()
                .map(DetalleVenta::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        this.impuestos = this.subtotalGeneral.multiply(TASA_IVA).setScale(2, RoundingMode.HALF_UP);
        this.total = this.subtotalGeneral.add(this.impuestos);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUsuarioId() { return usuarioId; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public List<DetalleVenta> getDetalles() { return detalles; }
    public BigDecimal getSubtotalGeneral() { return subtotalGeneral; }
    public BigDecimal getImpuestos() { return impuestos; }
    public BigDecimal getTotal() { return total; }
    public EstadoVenta getEstado() { return estado; }
}