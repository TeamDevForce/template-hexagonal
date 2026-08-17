package com.devforce.hexagonal.application.usecase;

import com.devforce.hexagonal.domain.model.Usuario;
import com.devforce.hexagonal.application.ports.out.UsuarioOutputPort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ListarUsuariosUseCase {

    private final UsuarioOutputPort usuarioOutputPort;

    public ListarUsuariosUseCase(UsuarioOutputPort usuarioOutputPort) {
        this.usuarioOutputPort = usuarioOutputPort;
    }

    public List<Usuario> executar() {
        return usuarioOutputPort.listar();
    }
}
