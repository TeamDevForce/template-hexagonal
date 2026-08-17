package com.devforce.hexagonal.application.ports.out;

import com.devforce.hexagonal.domain.model.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioOutputPort {

    Usuario salvar(Usuario usuario);

    Optional<Usuario> buscarPorId(Long id);

    List<Usuario> listar();

    void deletarPorId(Long id);

    boolean existsByEmail(String email);
}
