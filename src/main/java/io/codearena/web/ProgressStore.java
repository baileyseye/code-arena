package io.codearena.web;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * Локальное файловое хранилище прогресса пользователя.
 * По умолчанию лежит вне репозитория: ~/.code-arena/progress.json.
 */
@Service
public class ProgressStore {

    private static final Logger log = LoggerFactory.getLogger(ProgressStore.class);
    private static final ObjectMapper JSON = new ObjectMapper();
    private static final long MAX_PAYLOAD_BYTES = 10_000_000L;

    private final Path path;
    private final Object lock = new Object();

    public ProgressStore(@Value("${codearena.progress.file:}") String configuredPath) {
        String value = configuredPath == null ? "" : configuredPath.trim();
        if (value.isEmpty()) {
            value = System.getenv("CODE_ARENA_PROGRESS_FILE");
        }
        if (value == null || value.isBlank()) {
            value = Path.of(System.getProperty("user.home"), ".code-arena", "progress.json").toString();
        }
        this.path = Path.of(value).toAbsolutePath().normalize();
    }

    public Path getPath() {
        return path;
    }

    public JsonNode load() {
        synchronized (lock) {
            JsonNode main = readNode(path);
            if (main != null) {
                return main;
            }
            JsonNode backup = readNode(backupPath());
            if (backup != null) {
                log.warn("Основной файл прогресса недоступен, используется резервная копия: {}", backupPath());
                return backup;
            }
            return empty();
        }
    }

    public void save(JsonNode data) {
        synchronized (lock) {
            if (data == null || !data.isObject()) {
                throw new IllegalArgumentException("Прогресс должен быть JSON-объектом");
            }
            try {
                byte[] bytes = JSON.writerWithDefaultPrettyPrinter().writeValueAsBytes(data);
                if (bytes.length > MAX_PAYLOAD_BYTES) {
                    throw new IllegalArgumentException("Слишком большой объём прогресса");
                }
                Path parent = path.getParent();
                if (parent != null) {
                    Files.createDirectories(parent);
                }
                if (Files.exists(path)) {
                    try {
                        Files.copy(path, backupPath(), StandardCopyOption.REPLACE_EXISTING);
                    } catch (IOException e) {
                        log.debug("Не удалось обновить резервную копию прогресса: {}", e.getMessage());
                    }
                }
                Path temp = path.resolveSibling(path.getFileName() + ".tmp");
                Files.write(temp, bytes, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING,
                    StandardOpenOption.WRITE);
                try {
                    Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                } catch (AtomicMoveNotSupportedException e) {
                    Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING);
                }
            } catch (IOException e) {
                throw new IllegalStateException("Не удалось сохранить прогресс: " + e.getMessage(), e);
            }
        }
    }

    private JsonNode readNode(Path source) {
        if (!Files.exists(source)) {
            return null;
        }
        try {
            String raw = Files.readString(source);
            if (raw.isBlank()) {
                return null;
            }
            JsonNode node = JSON.readTree(raw);
            if (node == null || !node.isObject()) {
                log.warn("Файл прогресса не является JSON-объектом: {}", source);
                return null;
            }
            return node;
        } catch (Exception e) {
            log.warn("Не удалось прочитать файл прогресса {}: {}", source, e.getMessage());
            return null;
        }
    }

    private ObjectNode empty() {
        ObjectNode node = JSON.createObjectNode();
        node.put("version", 1);
        return node;
    }

    private Path backupPath() {
        return path.resolveSibling(path.getFileName() + ".bak");
    }
}
