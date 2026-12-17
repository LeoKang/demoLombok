package com.example.demoLombok;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class LogApplication implements ApplicationRunner {
    @Override
    public void run(ApplicationArguments args) throws Exception {
        log.trace("application started");
        log.debug("application started");
        log.info("application started");
        log.warn("application started");
        log.error("application started");
    }
}
