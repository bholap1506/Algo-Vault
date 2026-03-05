package com.algovault.controller;

import com.algovault.entity.Algorithm;
import com.algovault.repository.AlgorithmRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/algorithms")
@Slf4j
@CrossOrigin(origins = "*")
public class AlgorithmController {
    private final AlgorithmRepository algorithmRepository;

    public AlgorithmController(AlgorithmRepository algorithmRepository) {
        this.algorithmRepository = algorithmRepository;
    }

    @GetMapping()
    public ResponseEntity<List<Algorithm>> getAllAlgorithms() {
        log.info("Fetching all algorithms");
        List<Algorithm> algorithms = algorithmRepository.findAll();
        return ResponseEntity.ok(algorithms);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Algorithm> getAlgorithmById(@PathVariable Long id) {
        log.info("Fetching algorithm with id: {}", id);
        return algorithmRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Algorithm>> getAlgorithmsByCategory(@PathVariable String category) {
        log.info("Fetching algorithms for category: {}", category);
        List<Algorithm> algorithms = algorithmRepository.findByCategory(category);
        return ResponseEntity.ok(algorithms);
    }

    @GetMapping("/difficulty/{difficulty}")
    public ResponseEntity<List<Algorithm>> getAlgorithmsByDifficulty(@PathVariable Algorithm.Difficulty difficulty) {
        log.info("Fetching algorithms for difficulty: {}", difficulty);
        List<Algorithm> algorithms = algorithmRepository.findByDifficulty(difficulty);
        return ResponseEntity.ok(algorithms);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Algorithm>> searchAlgorithms(@RequestParam String query) {
        log.info("Searching algorithms with query: {}", query);
        List<Algorithm> algorithms = algorithmRepository.searchAlgorithms(query);
        return ResponseEntity.ok(algorithms);
    }

    @PostMapping()
    public ResponseEntity<Algorithm> createAlgorithm(@RequestBody Algorithm algorithm) {
        log.info("Creating new algorithm: {}", algorithm.getName());
        Algorithm saved = algorithmRepository.save(algorithm);
        return ResponseEntity.status(201).body(saved);
    }
}
