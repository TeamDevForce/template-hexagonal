package com.devforce.hexagonal.adapter.out.persistence;

import com.devforce.hexagonal.application.ports.out.UsuarioOutputPort;
import com.devforce.hexagonal.domain.model.Usuario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class UsuarioRepositoryAdapter implements UsuarioOutputPort {

    private static final Logger log = LoggerFactory.getLogger(UsuarioRepositoryAdapter.class);

    private final UsuarioJpaRepository usuarioJpaRepository;

    public UsuarioRepositoryAdapter(UsuarioJpaRepository usuarioJpaRepository) {
        this.usuarioJpaRepository = usuarioJpaRepository;
    }

    @Override
    public Usuario salvar(Usuario usuario) {
        log.info("Persistindo usuário: nome={}, email={}", usuario.nome(), usuario.email());
        UsuarioEntity entity = new UsuarioEntity(usuario.id(), usuario.nome(), usuario.email());
        UsuarioEntity salvo = usuarioJpaRepository.save(entity);
        log.info("Usuário persistido com sucesso: id={}, email={}", salvo.getId(), salvo.getEmail());
        return new Usuario(salvo.getId(), salvo.getNome(), salvo.getEmail());
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        log.info("Consultando usuário por id={}", id);
        return usuarioJpaRepository.findById(id)
                .map(entity -> new Usuario(entity.getId(), entity.getNome(), entity.getEmail()));
    }

    @Override
    public List<Usuario> listar() {
        log.info("Consultando todos os usuários");
        return usuarioJpaRepository.findAll().stream()
                .map(entity -> new Usuario(entity.getId(), entity.getNome(), entity.getEmail()))
                .toList();
    }

    @Override
    public void deletarPorId(Long id) {
        log.info("Removendo usuário do banco: id={}", id);
        usuarioJpaRepository.deleteById(id);
    }

    @Override
    public boolean existsByEmail(String email) {
        log.info("Verificando existência de email no banco: {}", email);
        return usuarioJpaRepository.findByEmail(email).isPresent();
    }
}
