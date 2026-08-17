package com.devforce.hexagonal.application.facade;

import com.devforce.hexagonal.application.ports.in.UsuarioInputPort;
import com.devforce.hexagonal.application.usecase.AtualizarUsuarioUseCase;
import com.devforce.hexagonal.application.usecase.BuscarUsuarioPorIdUseCase;
import com.devforce.hexagonal.application.usecase.CriarUsuarioUseCase;
import com.devforce.hexagonal.application.usecase.DeletarUsuarioUseCase;
import com.devforce.hexagonal.application.usecase.ListarUsuariosUseCase;
import com.devforce.hexagonal.domain.model.Usuario;

import java.util.List;

public class UsuarioFacade implements UsuarioInputPort {

    private final CriarUsuarioUseCase criarUsuarioUseCase;
    private final BuscarUsuarioPorIdUseCase buscarUsuarioPorIdUseCase;
    private final ListarUsuariosUseCase listarUsuariosUseCase;
    private final AtualizarUsuarioUseCase atualizarUsuarioUseCase;
    private final DeletarUsuarioUseCase deletarUsuarioUseCase;

    public UsuarioFacade(CriarUsuarioUseCase criarUsuarioUseCase,
                        BuscarUsuarioPorIdUseCase buscarUsuarioPorIdUseCase,
                        ListarUsuariosUseCase listarUsuariosUseCase,
                        AtualizarUsuarioUseCase atualizarUsuarioUseCase,
                        DeletarUsuarioUseCase deletarUsuarioUseCase) {
        this.criarUsuarioUseCase = criarUsuarioUseCase;
        this.buscarUsuarioPorIdUseCase = buscarUsuarioPorIdUseCase;
        this.listarUsuariosUseCase = listarUsuariosUseCase;
        this.atualizarUsuarioUseCase = atualizarUsuarioUseCase;
        this.deletarUsuarioUseCase = deletarUsuarioUseCase;
    }

    @Override
    public Usuario criar(Usuario usuario) {
        return criarUsuarioUseCase.executar(usuario);
    }

    @Override
    public Usuario buscarPorId(Long id) {
        return buscarUsuarioPorIdUseCase.executar(id);
    }

    @Override
    public List<Usuario> listar() {
        return listarUsuariosUseCase.executar();
    }

    @Override
    public Usuario atualizar(Long id, Usuario usuario) {
        return atualizarUsuarioUseCase.executar(id, usuario);
    }

    @Override
    public void deletar(Long id) {
        deletarUsuarioUseCase.executar(id);
    }
}
