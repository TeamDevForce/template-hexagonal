package com.devforce.hexagonal.application.usecase;

import com.devforce.hexagonal.domain.exceptions.BusinessException;
import com.devforce.hexagonal.domain.model.Usuario;
import com.devforce.hexagonal.application.ports.out.UsuarioOutputPort;
import org.springframework.stereotype.Component;

@Component
public class AtualizarUsuarioUseCase {

    private final UsuarioOutputPort usuarioOutputPort;

    public AtualizarUsuarioUseCase(UsuarioOutputPort usuarioOutputPort) {
        this.usuarioOutputPort = usuarioOutputPort;
    }

    public Usuario executar(Long id, Usuario usuario) {
        Usuario existente = usuarioOutputPort.buscarPorId(id)
                .orElseThrow(() -> new BusinessException("Usuário não encontrado."));

        if (usuario == null) {
            throw new BusinessException("Usuário inválido.");
        }
        if (usuario.nome() == null || usuario.nome().isBlank()) {
            throw new BusinessException("O nome é obrigatório.");
        }
        if (usuario.email() == null || usuario.email().isBlank()) {
            throw new BusinessException("O email é obrigatório.");
        }
        if (!existente.email().equalsIgnoreCase(usuario.email())
                && usuarioOutputPort.existsByEmail(usuario.email())) {
            throw new BusinessException("Já existe um usuário com este email.");
        }

        Usuario atualizado = new Usuario(existente.id(), usuario.nome(), usuario.email());
        return usuarioOutputPort.salvar(atualizado);
    }
}
