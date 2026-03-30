package com.fintrack.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Component
public class LockFileManager {

    private static final Logger log = LoggerFactory.getLogger(LockFileManager.class);
    private static final String LOCK_FILE = "fintrack.lock";

    private final Path dataDir;

    public LockFileManager(@Value("${fintrack.data.dir:${user.home}/.fintrack}") String dataDir) {
        this.dataDir = Paths.get(dataDir);
    }

    @EventListener(ApplicationStartedEvent.class)
    public void acquireLock() throws IOException {
        Files.createDirectories(dataDir);
        Path lockFile = dataDir.resolve(LOCK_FILE);

        if (Files.exists(lockFile)) {
            String pidStr = Files.readString(lockFile).trim();
            if (isProcessRunning(pidStr)) {
                log.error("Another instance of FinTrack is already running (PID: {})", pidStr);
                throw new IllegalStateException(
                    "Another instance of FinTrack is already running (PID: " + pidStr + "). " +
                    "Please close it first or delete " + lockFile);
            }
            log.warn("Stale lock file found (PID: {}), overwriting", pidStr);
        }

        long pid = ProcessHandle.current().pid();
        Files.writeString(lockFile, String.valueOf(pid));
        log.info("Lock file acquired (PID: {})", pid);
    }

    private boolean isProcessRunning(String pidStr) {
        try {
            long pid = Long.parseLong(pidStr);
            return ProcessHandle.of(pid).map(ProcessHandle::isAlive).orElse(false);
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
