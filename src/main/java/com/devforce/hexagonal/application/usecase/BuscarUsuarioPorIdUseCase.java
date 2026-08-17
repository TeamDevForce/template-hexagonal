package com.devforce.hexagonal.application.usecase;

import com.devforce.hexagonal.domain.exceptions.BusinessException;
import com.devforce.hexagonal.domain.model.Usuario;
import com.devforce.hexagonal.application.ports.out.UsuarioOutputPort;
import org.springframework.stereotype.Component;

@Component
public class BuscarUsuarioPorIdUseCase {

    private final UsuarioOutputPort usuarioOutputPort;

    public BuscarUsuarioPorIdUseCase(UsuarioOutputPort usuarioOutputPort) {
        this.usuarioOutputPort = usuarioOutputPort;
    }

    public Usuario executar(Long id) {
        return usuarioOutputPort.buscarPorId(id)
                .orElseThrow(() -> new BusinessException("Usuário não encontrado."));
    }
}
