package com.devforce.hexagonal.adapter.in;

import com.devforce.hexagonal.adapter.in.dto.mapper.UsuarioMapper;
import com.devforce.hexagonal.adapter.in.dto.request.UsuarioRequestDTO;
import com.devforce.hexagonal.adapter.in.dto.response.UsuarioResponseDTO;
import com.devforce.hexagonal.application.ports.in.UsuarioInputPort;
import com.devforce.hexagonal.domain.model.Usuario;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {

    private static final Logger log = LoggerFactory.getLogger(UsuarioController.class);

    private final UsuarioInputPort usuarioInputPort;

    public UsuarioController(UsuarioInputPort usuarioInputPort) {
        this.usuarioInputPort = usuarioInputPort;
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> criar(@Valid @RequestBody UsuarioRequestDTO request) {
        log.info("Recebida requisição para criar usuário: email={}", request.email());
        var entrada = UsuarioMapper.INSTANCE.toDomain(request);
        var saida = usuarioInputPort.criar(entrada);
        var resultado = UsuarioMapper.INSTANCE.toResponse(saida);
        log.info("Usuário criado com sucesso: id={}, email={}", resultado.id(), resultado.email());
        return ResponseEntity.status(HttpStatus.CREATED).body(resultado);
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> listar() {
        log.info("Listando usuários");
        var resultado = UsuarioMapper.INSTANCE.toResponseList(usuarioInputPort.listar());
        log.info("Total de usuários retornados: {}", resultado.size());
        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> buscarPorId(@PathVariable Long id) {
        log.info("Buscando usuário por id={}", id);
        var resultado = UsuarioMapper.INSTANCE.toResponse(usuarioInputPort.buscarPorId(id));
        log.info("Usuário encontrado: id={}, email={}", resultado.id(), resultado.email());
        return ResponseEntity.ok(resultado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> atualizar(@PathVariable Long id, @Valid @RequestBody UsuarioRequestDTO request) {
        log.info("Atualizando usuário id={}: email={}", id, request.email());
        var entrada = UsuarioMapper.INSTANCE.toDomain(request);
        var saida = usuarioInputPort.atualizar(id, entrada);
        var resultado = UsuarioMapper.INSTANCE.toResponse(saida);
        log.info("Usuário atualizado com sucesso: id={}, email={}", resultado.id(), resultado.email());
        return ResponseEntity.ok(resultado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        log.info("Removendo usuário id={}", id);
        usuarioInputPort.deletar(id);
        log.info("Usuário removido com sucesso: id={}", id);
        return ResponseEntity.noContent().build();
    }
}
