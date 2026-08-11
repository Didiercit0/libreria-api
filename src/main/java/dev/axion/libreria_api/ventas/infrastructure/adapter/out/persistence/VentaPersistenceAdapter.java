package dev.axion.libreria_api.ventas.infrastructure.adapter.out.persistence;
import dev.axion.libreria_api.ventas.domain.model.DetalleVenta;
import dev.axion.libreria_api.ventas.domain.model.Venta;
import dev.axion.libreria_api.ventas.domain.port.out.VentaRepositoryPort;
import dev.axion.libreria_api.ventas.infrastructure.adapter.out.persistence.entity.DetalleVentaEntity;
import dev.axion.libreria_api.ventas.infrastructure.adapter.out.persistence.entity.VentaEntity;
import dev.axion.libreria_api.ventas.infrastructure.adapter.out.persistence.repository.SpringDataVentaRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class VentaPersistenceAdapter implements VentaRepositoryPort {

    private final SpringDataVentaRepository repository;

    public VentaPersistenceAdapter(SpringDataVentaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Venta guardar(Venta venta) {
        VentaEntity ventaEntity = new VentaEntity();
        ventaEntity.setUsuarioId(venta.getUsuarioId());
        ventaEntity.setFechaHora(venta.getFechaHora());
        ventaEntity.setSubtotalGeneral(venta.getSubtotalGeneral());
        ventaEntity.setImpuestos(venta.getImpuestos());
        ventaEntity.setTotal(venta.getTotal());
        ventaEntity.setEstado(venta.getEstado());

        for (DetalleVenta detalle : venta.getDetalles()) {
            DetalleVentaEntity detalleEntity = new DetalleVentaEntity();
            detalleEntity.setIsbn(detalle.getIsbn());
            detalleEntity.setCantidad(detalle.getCantidad());
            detalleEntity.setPrecioUnitario(detalle.getPrecioUnitario());
            detalleEntity.setSubtotal(detalle.getSubtotal());
            ventaEntity.addDetalle(detalleEntity);
        }

        VentaEntity savedEntity = repository.save(ventaEntity);
        venta.setId(savedEntity.getId());
        return venta;
    }
}