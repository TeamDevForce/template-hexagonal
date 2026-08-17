package com.devforce.hexagonal.adapter.out.log;

import com.devforce.hexagonal.application.ports.out.LogOutputPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class LogAdapter implements LogOutputPort {

    @Override
    public void info(String message) {
        log.info(message);

    }

    @Override
    public void error(String message) {
        log.error(message);
    }
}
