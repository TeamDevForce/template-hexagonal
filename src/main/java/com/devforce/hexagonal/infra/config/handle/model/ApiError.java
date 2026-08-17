package com.devforce.hexagonal.infra.config.handle.model;

import java.time.LocalDateTime;

public record ApiError(
        String message,
        int statusCode,
        LocalDateTime timestamp
) {}
