package com.devforce.hexagonal.application.ports.out;

public interface LogOutputPort {
    void info(String message);

    void error(String message);
}
