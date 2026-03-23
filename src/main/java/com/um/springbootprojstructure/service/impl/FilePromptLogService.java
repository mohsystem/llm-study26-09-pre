package com.um.springbootprojstructure.service.impl;

import com.um.springbootprojstructure.service.PromptLogService;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.OffsetDateTime;

@Service
public class FilePromptLogService implements PromptLogService {

    private final Path promptLogPath;

    public FilePromptLogService(Path promptLogPath) {
        this.promptLogPath = promptLogPath;
    }

    @Override
    public void logUserPrompt(String text) {
        String line = "[" + OffsetDateTime.now() + "] " + text + System.lineSeparator();
        try {
            Files.writeString(
                    promptLogPath,
                    line,
                    StandardCharsets.UTF_8,
                    java.nio.file.StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            // Avoid breaking the request flow if logging fails
        }
    }
}
