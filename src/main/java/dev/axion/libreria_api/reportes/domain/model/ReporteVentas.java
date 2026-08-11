package dev.axion.libreria_api.reportes.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class ReporteVentas {
    private LocalDate fechaReporte;
    private BigDecimal ingresosTotales;
    private int totalLibrosVendidos;
    private List<VentaResumen> transacciones;

    public ReporteVentas(LocalDate fechaReporte, BigDecimal ingresosTotales, int totalLibrosVendidos, List<VentaResumen> transacciones) {
        this.fechaReporte = fechaReporte;
        this.ingresosTotales = ingresosTotales;
        this.totalLibrosVendidos = totalLibrosVendidos;
        this.transacciones = transacciones;
    }

    public LocalDate getFechaReporte() { return fechaReporte; }
    public BigDecimal getIngresosTotales() { return ingresosTotales; }
    public int getTotalLibrosVendidos() { return totalLibrosVendidos; }
    public List<VentaResumen> getTransacciones() { return transacciones; }

    public static class VentaResumen {
        private String idTicket;
        private String fecha;
        private BigDecimal total;

        public VentaResumen(String idTicket, String fecha, BigDecimal total) {
            this.idTicket = idTicket;
            this.fecha = fecha;
            this.total = total;
        }

        public String getIdTicket() { return idTicket; }
        public String getFecha() { return fecha; }
        public BigDecimal getTotal() { return total; }
    }
}