package dev.axion.libreria_api.usuarios.infrastructure.adapter.in.web;

import dev.axion.libreria_api.usuarios.application.dto.LoginRequest;
import dev.axion.libreria_api.usuarios.application.dto.AuthResponse;
import dev.axion.libreria_api.usuarios.application.dto.RegistroRequest;
import dev.axion.libreria_api.usuarios.application.port.in.AuthUseCase;
import dev.axion.libreria_api.usuarios.application.port.in.RegistrarUsuarioUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthUseCase authUseCase;
    private final RegistrarUsuarioUseCase registrarUsuarioUseCase;

    public AuthController(AuthUseCase authUseCase, RegistrarUsuarioUseCase registrarUsuarioUseCase) {
        this.authUseCase = authUseCase;
        this.registrarUsuarioUseCase = registrarUsuarioUseCase;
    }

    @PostMapping("/registro")
    public ResponseEntity<String> registrar(@RequestBody RegistroRequest request) {
        registrarUsuarioUseCase.registrar(request);
        return new ResponseEntity<>("Usuario registrado exitosamente.", HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authUseCase.autenticar(request));
    }
}