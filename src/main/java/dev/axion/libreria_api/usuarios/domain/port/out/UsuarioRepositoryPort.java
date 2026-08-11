package dev.axion.libreria_api.usuarios.domain.port.out;

import dev.axion.libreria_api.usuarios.domain.model.Usuario;
import java.util.Optional;

public interface UsuarioRepositoryPort {
    Usuario guardar(Usuario usuario);
    Optional<Usuario> buscarPorEmail(String email);
    boolean existePorEmail(String email);
    Optional<Usuario> buscarPorId(Long id);
}