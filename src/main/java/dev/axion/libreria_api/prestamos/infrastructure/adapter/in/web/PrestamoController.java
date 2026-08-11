package dev.axion.libreria_api.prestamos.infrastructure.adapter.in.web;

import dev.axion.libreria_api.prestamos.application.dto.IniciarPrestamoRequest;
import dev.axion.libreria_api.prestamos.application.dto.PrestamoResponse;
import dev.axion.libreria_api.prestamos.application.port.in.ConsultarPrestamoUseCase;
import dev.axion.libreria_api.prestamos.application.port.in.FinalizarPrestamoUseCase;
import dev.axion.libreria_api.prestamos.application.port.in.IniciarPrestamoUseCase;
import dev.axion.libreria_api.prestamos.domain.model.EstadoPrestamo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/prestamos")
public class PrestamoController {

    private final IniciarPrestamoUseCase iniciarUseCase;
    private final FinalizarPrestamoUseCase finalizarUseCase;
    private final ConsultarPrestamoUseCase consultarUseCase;

    public PrestamoController(IniciarPrestamoUseCase iniciarUseCase,
                              FinalizarPrestamoUseCase finalizarUseCase,
                              ConsultarPrestamoUseCase consultarUseCase) {
        this.iniciarUseCase = iniciarUseCase;
        this.finalizarUseCase = finalizarUseCase;
        this.consultarUseCase = consultarUseCase;
    }

    @PreAuthorize("hasAnyRole('EMPLEADO', 'ADMIN')")
    @PostMapping
    public ResponseEntity<PrestamoResponse> iniciarPrestamo(@RequestBody IniciarPrestamoRequest request) {
        PrestamoResponse response = iniciarUseCase.iniciar(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PreAuthorize("hasAnyRole('EMPLEADO', 'ADMIN')")
    @PatchMapping("/{id}/devolucion")
    public ResponseEntity<PrestamoResponse> registrarDevolucion(@PathVariable Long id) {
        PrestamoResponse response = finalizarUseCase.finalizar(id);
        return ResponseEntity.ok(response);
    }


    @PreAuthorize("hasAnyRole('EMPLEADO', 'ADMIN')")
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<PrestamoResponse>> listarPorEstado(@PathVariable EstadoPrestamo estado) {
        return ResponseEntity.ok(consultarUseCase.obtenerPorEstado(estado));
    }

    @PreAuthorize("hasAnyRole('EMPLEADO', 'ADMIN')")
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<PrestamoResponse>> listarPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(consultarUseCase.obtenerPorUsuario(usuarioId));
    }
}