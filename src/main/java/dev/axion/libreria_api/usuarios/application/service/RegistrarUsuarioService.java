package dev.axion.libreria_api.usuarios.application.service;

import dev.axion.libreria_api.usuarios.application.dto.RegistroRequest;
import dev.axion.libreria_api.usuarios.application.port.in.RegistrarUsuarioUseCase;
import dev.axion.libreria_api.usuarios.domain.model.Usuario;
import dev.axion.libreria_api.usuarios.domain.port.out.UsuarioRepositoryPort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegistrarUsuarioService implements RegistrarUsuarioUseCase {

    private final UsuarioRepositoryPort repositoryPort;
    private final PasswordEncoder passwordEncoder;

    public RegistrarUsuarioService(UsuarioRepositoryPort repositoryPort, PasswordEncoder passwordEncoder) {
        this.repositoryPort = repositoryPort;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void registrar(RegistroRequest request) {
        if (repositoryPort.existePorEmail(request.email())) {
            throw new IllegalArgumentException("El email ya se encuentra registrado.");
        }

        Usuario nuevoUsuario = new Usuario(
                null,
                request.nombre(),
                request.email(),
                passwordEncoder.encode(request.password()),
                request.rol(),
                true
        );

        repositoryPort.guardar(nuevoUsuario);
    }
}