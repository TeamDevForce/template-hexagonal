package com.devforce.hexagonal.application.usecase;

import com.devforce.hexagonal.domain.exceptions.BusinessException;
import com.devforce.hexagonal.domain.model.Usuario;
import com.devforce.hexagonal.application.ports.out.UsuarioOutputPort;
import org.springframework.stereotype.Component;

@Component
public class CriarUsuarioUseCase {

    private final UsuarioOutputPort usuarioOutputPort;

    public CriarUsuarioUseCase(UsuarioOutputPort usuarioOutputPort) {
        this.usuarioOutputPort = usuarioOutputPort;
    }

    public Usuario executar(Usuario usuario) {
        if (usuario == null) {
            throw new BusinessException("Usuário inválido.");
        }
        if (usuario.nome() == null || usuario.nome().isBlank()) {
            throw new BusinessException("O nome é obrigatório.");
        }
        if (usuario.email() == null || usuario.email().isBlank()) {
            throw new BusinessException("O email é obrigatório.");
        }
        if (usuarioOutputPort.existsByEmail(usuario.email())) {
            throw new BusinessException("Já existe um usuário com este email.");
        }
        return usuarioOutputPort.salvar(usuario);
    }
}
