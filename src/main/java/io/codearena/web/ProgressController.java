package io.codearena.web;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/** REST API локального файла прогресса. */
@RestController
@RequestMapping("/api/progress")
@CrossOrigin(origins = "*")
public class ProgressController {

    private final ProgressStore progressStore;

    public ProgressController(ProgressStore progressStore) {
        this.progressStore = progressStore;
    }

    @GetMapping
    public ResponseEntity<JsonNode> load() {
        return ResponseEntity.ok(progressStore.load());
    }

    @RequestMapping(value = "", method = {RequestMethod.PUT, RequestMethod.POST})
    public ResponseEntity<?> save(@RequestBody JsonNode body) {
        try {
            progressStore.save(body);
            return ResponseEntity.ok(body);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error", e.getMessage()));
        }
    }
}
