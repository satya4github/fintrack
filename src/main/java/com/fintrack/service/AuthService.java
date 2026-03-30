package com.fintrack.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);
    private static final String PASSWORD_FILE = "master.hash";

    private final PasswordEncoder passwordEncoder;
    private final Path dataDir;

    public AuthService(
            PasswordEncoder passwordEncoder,
            @Value("${fintrack.data.dir:${user.home}/.fintrack}") String dataDir) {
        this.passwordEncoder = passwordEncoder;
        this.dataDir = Paths.get(dataDir);
    }

    public boolean isSetupComplete() {
        return Files.exists(dataDir.resolve(PASSWORD_FILE));
    }

    public void setupMasterPassword(String rawPassword) {
        try {
            Files.createDirectories(dataDir);
            String hash = passwordEncoder.encode(rawPassword);
            Files.writeString(dataDir.resolve(PASSWORD_FILE), hash);
            log.info("Master password configured");
        } catch (IOException e) {
            throw new RuntimeException("Failed to save master password", e);
        }
    }

    public boolean verifyPassword(String rawPassword) {
        try {
            if (!isSetupComplete()) {
                return false;
            }
            String storedHash = Files.readString(dataDir.resolve(PASSWORD_FILE));
            return passwordEncoder.matches(rawPassword, storedHash.trim());
        } catch (IOException e) {
            log.error("Failed to read master password hash", e);
            return false;
        }
    }
}
