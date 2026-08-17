package com.devforce.hexagonal.application.usecase;

import com.devforce.hexagonal.domain.exceptions.BusinessException;
import com.devforce.hexagonal.application.ports.out.UsuarioOutputPort;
import org.springframework.stereotype.Component;

@Component
public class DeletarUsuarioUseCase {

    private final UsuarioOutputPort usuarioOutputPort;

    public DeletarUsuarioUseCase(UsuarioOutputPort usuarioOutputPort) {
        this.usuarioOutputPort = usuarioOutputPort;
    }

    public void executar(Long id) {
        if (!usuarioOutputPort.buscarPorId(id).isPresent()) {
            throw new BusinessException("Usuário não encontrado.");
        }
        usuarioOutputPort.deletarPorId(id);
    }
}
