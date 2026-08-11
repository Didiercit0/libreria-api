package dev.axion.libreria_api.usuarios.application.port.in;

import dev.axion.libreria_api.usuarios.application.dto.RegistroRequest;

public interface RegistrarUsuarioUseCase {
    void registrar(RegistroRequest request);
}