package com.devforce.hexagonal.domain.model;


public record Usuario(
        Long id,
        String nome,
        String email
) {
}
