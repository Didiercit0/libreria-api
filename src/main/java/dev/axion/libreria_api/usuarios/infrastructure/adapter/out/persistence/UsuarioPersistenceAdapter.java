package dev.axion.libreria_api.usuarios.infrastructure.adapter.out.persistence;

import dev.axion.libreria_api.usuarios.domain.model.Usuario;
import dev.axion.libreria_api.usuarios.domain.port.out.UsuarioRepositoryPort;
import dev.axion.libreria_api.usuarios.infrastructure.adapter.out.persistence.entity.UsuarioEntity;
import dev.axion.libreria_api.usuarios.infrastructure.adapter.out.persistence.repository.SpringDataUsuarioRepository;
import org.springframework.stereotype.Component;
import java.util.Optional;

@Component
public class UsuarioPersistenceAdapter implements UsuarioRepositoryPort {

    private final SpringDataUsuarioRepository repository;

    public UsuarioPersistenceAdapter(SpringDataUsuarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        UsuarioEntity entity = new UsuarioEntity(usuario.getId(), usuario.getNombre(), usuario.getEmail(), usuario.getPassword(), usuario.getRol(), usuario.isActivo());
        UsuarioEntity saved = repository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        return repository.findByEmail(email).map(this::toDomain);
    }

    @Override
    public boolean existePorEmail(String email) {
        return repository.existsByEmail(email);
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        return repository.findById(id).map(this::toDomain);
    }

    private Usuario toDomain(UsuarioEntity entity) {
        return new Usuario(entity.getId(), entity.getNombre(), entity.getEmail(), entity.getPassword(), entity.getRol(), entity.isActivo());
    }
}