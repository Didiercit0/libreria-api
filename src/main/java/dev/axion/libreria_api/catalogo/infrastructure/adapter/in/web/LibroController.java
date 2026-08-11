package dev.axion.libreria_api.catalogo.infrastructure.adapter.in.web;

import dev.axion.libreria_api.catalogo.application.dto.LibroRequest;
import dev.axion.libreria_api.catalogo.application.dto.LibroResponse;
import dev.axion.libreria_api.catalogo.application.port.in.ConsultarCatalogoUseCase;
import dev.axion.libreria_api.catalogo.application.port.in.GestionarLibroUseCase;
import dev.axion.libreria_api.catalogo.application.port.in.RegistrarLibroUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/libros")
public class LibroController {

    private final RegistrarLibroUseCase registrarUseCase;
    private final ConsultarCatalogoUseCase consultarUseCase;
    private final GestionarLibroUseCase gestionarUseCase;

    public LibroController(RegistrarLibroUseCase registrarUseCase,
                           ConsultarCatalogoUseCase consultarUseCase,
                           GestionarLibroUseCase gestionarUseCase) {
        this.registrarUseCase = registrarUseCase;
        this.consultarUseCase = consultarUseCase;
        this.gestionarUseCase = gestionarUseCase;
    }

    @PreAuthorize("hasAnyRole('EMPLEADO', 'ADMIN')")
    @PostMapping
    public ResponseEntity<LibroResponse> registrarLibro(@RequestBody LibroRequest request) {
        return new ResponseEntity<>(registrarUseCase.registrar(request), HttpStatus.CREATED);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/{id}/baja")
    public ResponseEntity<Void> darDeBajaLibro(@PathVariable Long id) {
        gestionarUseCase.darDeBaja(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<LibroResponse>> listarDisponibles() {
        return ResponseEntity.ok(consultarUseCase.obtenerDisponibles());
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<LibroResponse>> buscarPorCategoria(@PathVariable String categoria) {
        return ResponseEntity.ok(consultarUseCase.obtenerPorCategoria(categoria));
    }

    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<LibroResponse> buscarPorIsbn(@PathVariable String isbn) {
        return ResponseEntity.ok(consultarUseCase.obtenerPorIsbn(isbn));
    }
}