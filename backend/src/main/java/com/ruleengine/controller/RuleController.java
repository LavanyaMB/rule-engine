package com.ruleengine.controller;

import com.ruleengine.dto.RuleDTO;
import com.ruleengine.service.RuleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/rules")
@Slf4j
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:5174", "http://localhost:3000"})
public class RuleController {

    private final RuleService ruleService;

    public RuleController(RuleService ruleService) {
        this.ruleService = ruleService;
    }

    @PostMapping
    public ResponseEntity<RuleDTO> createRule(@Valid @RequestBody RuleDTO ruleDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ruleService.createRule(ruleDTO));
    }

    @GetMapping
    public ResponseEntity<List<RuleDTO>> getAllRules() {
        return ResponseEntity.ok(ruleService.getAllRules());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RuleDTO> getRuleById(@PathVariable Long id) {
        return ruleService.getRuleById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/active")
    public ResponseEntity<List<RuleDTO>> getActiveRules() {
        return ResponseEntity.ok(ruleService.getActiveRules());
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<RuleDTO>> getRulesByStatus(@PathVariable String status) {
        return ResponseEntity.ok(ruleService.getRulesByStatus(status));
    }

    @GetMapping("/search")
    public ResponseEntity<List<RuleDTO>> searchRules(@RequestParam String keyword) {
        return ResponseEntity.ok(ruleService.searchRules(keyword));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RuleDTO> updateRule(@PathVariable Long id, @Valid @RequestBody RuleDTO ruleDTO) {
        return ResponseEntity.ok(ruleService.updateRule(id, ruleDTO));
    }

    @PatchMapping("/{id}/toggle")
    public ResponseEntity<RuleDTO> toggleRuleStatus(@PathVariable Long id) {
        return ResponseEntity.ok(ruleService.toggleRuleStatus(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRule(@PathVariable Long id) {
        ruleService.deleteRule(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/evaluate")
    public ResponseEntity<Map<String, Object>> evaluateRule(@RequestBody Map<String, Object> payload) {
        Long ruleId = ((Number) payload.get("ruleId")).longValue();
        @SuppressWarnings("unchecked")
        Map<String, Object> context = (Map<String, Object>) payload.get("context");
        return ResponseEntity.ok(ruleService.evaluateRule(ruleId, context));
    }

    @PostMapping("/evaluate-all")
    public ResponseEntity<List<Map<String, Object>>> evaluateAllRules(@RequestBody Map<String, Object> payload) {
        @SuppressWarnings("unchecked")
        Map<String, Object> context = (Map<String, Object>) payload.get("context");
        return ResponseEntity.ok(ruleService.evaluateAllRules(context));
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new java.util.HashMap<>();
        response.put("status", "UP");
        response.put("message", "Rule Engine API is running");
        response.put("timestamp", java.time.LocalDateTime.now());
        return ResponseEntity.ok(response);
    }
}
