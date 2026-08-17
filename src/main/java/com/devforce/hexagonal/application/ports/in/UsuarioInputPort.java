package com.devforce.hexagonal.application.ports.in;

import com.devforce.hexagonal.domain.model.Usuario;

import java.util.List;

public interface UsuarioInputPort {

    Usuario criar(Usuario usuario);

    Usuario buscarPorId(Long id);

    List<Usuario> listar();

    Usuario atualizar(Long id, Usuario usuario);

    void deletar(Long id);
}
