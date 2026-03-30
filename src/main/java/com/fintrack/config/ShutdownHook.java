package com.fintrack.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PreDestroy;
import javax.sql.DataSource;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.Statement;

@Component
public class ShutdownHook {

    private static final Logger log = LoggerFactory.getLogger(ShutdownHook.class);

    private final DataSource dataSource;
    private final Path dataDir;

    public ShutdownHook(
            DataSource dataSource,
            @Value("${fintrack.data.dir:${user.home}/.fintrack}") String dataDir) {
        this.dataSource = dataSource;
        this.dataDir = Paths.get(dataDir);
    }

    @PreDestroy
    public void onShutdown() {
        log.info("Initiating graceful shutdown...");

        walCheckpoint();
        removeLockFile();

        log.info("Graceful shutdown complete");
    }

    private void walCheckpoint() {
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute("PRAGMA wal_checkpoint(TRUNCATE)");
            log.info("WAL checkpoint completed");
        } catch (Exception e) {
            log.error("Failed to perform WAL checkpoint", e);
        }
    }

    private void removeLockFile() {
        try {
            Path lockFile = dataDir.resolve("fintrack.lock");
            if (Files.deleteIfExists(lockFile)) {
                log.info("Lock file removed");
            }
        } catch (Exception e) {
            log.error("Failed to remove lock file", e);
        }
    }
}
