package dev.axion.libreria_api.usuarios.application.port.in;

import dev.axion.libreria_api.usuarios.application.dto.LoginRequest;
import dev.axion.libreria_api.usuarios.application.dto.AuthResponse;

public interface AuthUseCase {
    AuthResponse autenticar(LoginRequest request);
}