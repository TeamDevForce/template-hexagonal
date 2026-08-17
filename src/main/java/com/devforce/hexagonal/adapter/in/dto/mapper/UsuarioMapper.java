package com.devforce.hexagonal.adapter.in.dto.mapper;

import com.devforce.hexagonal.adapter.in.dto.request.UsuarioRequestDTO;
import com.devforce.hexagonal.adapter.in.dto.response.UsuarioResponseDTO;
import com.devforce.hexagonal.domain.model.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface UsuarioMapper {

    UsuarioMapper INSTANCE = Mappers.getMapper(UsuarioMapper.class);

    @Mapping(target = "id", ignore = true)
    Usuario toDomain(UsuarioRequestDTO request);

    UsuarioResponseDTO toResponse(Usuario usuario);

    List<UsuarioResponseDTO> toResponseList(List<Usuario> usuarios);
}
