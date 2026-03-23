package com.um.springbootprojstructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Configuration
public class PromptLoggerConfig {

    @Bean
    public Path promptLogPath() throws IOException {
        Path path = Path.of("user-prompt.log");
        if (Files.notExists(path)) {
            Files.createFile(path);
        }
        return path;
    }
}
