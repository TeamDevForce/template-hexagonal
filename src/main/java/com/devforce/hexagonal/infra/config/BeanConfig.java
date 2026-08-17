package com.devforce.hexagonal.infra.config;

import com.devforce.hexagonal.application.facade.UsuarioFacade;
import com.devforce.hexagonal.application.ports.out.UsuarioOutputPort;
import com.devforce.hexagonal.application.usecase.AtualizarUsuarioUseCase;
import com.devforce.hexagonal.application.usecase.BuscarUsuarioPorIdUseCase;
import com.devforce.hexagonal.application.usecase.CriarUsuarioUseCase;
import com.devforce.hexagonal.application.usecase.DeletarUsuarioUseCase;
import com.devforce.hexagonal.application.usecase.ListarUsuariosUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public CriarUsuarioUseCase criarUsuarioUseCase(UsuarioOutputPort usuarioOutputPort) {
        return new CriarUsuarioUseCase(usuarioOutputPort);
    }

    @Bean
    public BuscarUsuarioPorIdUseCase buscarUsuarioPorIdUseCase(UsuarioOutputPort usuarioOutputPort) {
        return new BuscarUsuarioPorIdUseCase(usuarioOutputPort);
    }

    @Bean
    public ListarUsuariosUseCase listarUsuariosUseCase(UsuarioOutputPort usuarioOutputPort) {
        return new ListarUsuariosUseCase(usuarioOutputPort);
    }

    @Bean
    public AtualizarUsuarioUseCase atualizarUsuarioUseCase(UsuarioOutputPort usuarioOutputPort) {
        return new AtualizarUsuarioUseCase(usuarioOutputPort);
    }

    @Bean
    public DeletarUsuarioUseCase deletarUsuarioUseCase(UsuarioOutputPort usuarioOutputPort) {
        return new DeletarUsuarioUseCase(usuarioOutputPort);
    }

    @Bean
    public UsuarioFacade usuarioFacade(CriarUsuarioUseCase criarUsuarioUseCase,
                                      BuscarUsuarioPorIdUseCase buscarUsuarioPorIdUseCase,
                                      ListarUsuariosUseCase listarUsuariosUseCase,
                                      AtualizarUsuarioUseCase atualizarUsuarioUseCase,
                                      DeletarUsuarioUseCase deletarUsuarioUseCase) {
        return new UsuarioFacade(criarUsuarioUseCase, buscarUsuarioPorIdUseCase, listarUsuariosUseCase, atualizarUsuarioUseCase, deletarUsuarioUseCase);
    }
}
