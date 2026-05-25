package com.ruleengine.service;

import com.ruleengine.dto.RuleDTO;
import com.ruleengine.entity.Rule;
import com.ruleengine.repository.RuleRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@Transactional
public class RuleService {

    private final RuleRepository ruleRepository;
    private final ExpressionParser expressionParser;

    public RuleService(RuleRepository ruleRepository) {
        this.ruleRepository = ruleRepository;
        this.expressionParser = new SpelExpressionParser();
    }

    public RuleDTO createRule(RuleDTO ruleDTO) {
        log.info("Creating rule: {}", ruleDTO.getName());
        Rule rule = Rule.builder()
                .name(ruleDTO.getName())
                .description(ruleDTO.getDescription())
                .condition(ruleDTO.getCondition())
                .action(ruleDTO.getAction())
                .priority(ruleDTO.getPriority())
                .status(Rule.RuleStatus.ACTIVE)
                .build();
        return new RuleDTO(ruleRepository.save(rule));
    }

    public RuleDTO updateRule(Long id, RuleDTO ruleDTO) {
        Rule rule = ruleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Rule not found"));
        rule.setName(ruleDTO.getName());
        rule.setDescription(ruleDTO.getDescription());
        rule.setCondition(ruleDTO.getCondition());
        rule.setAction(ruleDTO.getAction());
        rule.setPriority(ruleDTO.getPriority());
        if (ruleDTO.getStatus() != null) {
            rule.setStatus(Rule.RuleStatus.valueOf(ruleDTO.getStatus()));
        }
        return new RuleDTO(ruleRepository.save(rule));
    }

    public Optional<RuleDTO> getRuleById(Long id) {
        return ruleRepository.findById(id).map(RuleDTO::new);
    }

    public List<RuleDTO> getAllRules() {
        return ruleRepository.findAll().stream().map(RuleDTO::new).collect(Collectors.toList());
    }

    public List<RuleDTO> getActiveRules() {
        return ruleRepository.findActiveRulesOrderByPriority().stream()
                .map(RuleDTO::new).collect(Collectors.toList());
    }

    public List<RuleDTO> getRulesByStatus(String status) {
        Rule.RuleStatus ruleStatus = Rule.RuleStatus.valueOf(status.toUpperCase());
        return ruleRepository.findByStatus(ruleStatus).stream()
                .map(RuleDTO::new).collect(Collectors.toList());
    }

    public void deleteRule(Long id) {
        if (!ruleRepository.existsById(id)) {
            throw new EntityNotFoundException("Rule not found");
        }
        ruleRepository.deleteById(id);
    }

    public List<RuleDTO> searchRules(String keyword) {
        return ruleRepository.searchByKeyword(keyword).stream()
                .map(RuleDTO::new).collect(Collectors.toList());
    }

    public Map<String, Object> evaluateRule(Long ruleId, Map<String, Object> context) {
        long startTime = System.currentTimeMillis();
        Map<String, Object> result = new java.util.HashMap<>();
        
        try {
            Rule rule = ruleRepository.findById(ruleId)
                    .orElseThrow(() -> new EntityNotFoundException("Rule not found"));

            result.put("ruleId", rule.getId());
            result.put("ruleName", rule.getName());

            boolean conditionMet = evaluateExpression(rule.getCondition(), context);
            result.put("conditionMet", conditionMet);

            if (conditionMet) {
                Object actionResult = evaluateExpressionAsObject(rule.getAction(), context);
                result.put("actionResult", actionResult.toString());
            }

            result.put("success", true);
            rule.setExecutionCount(rule.getExecutionCount() + 1);
            ruleRepository.save(rule);
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("errorMessage", e.getMessage());
        }

        result.put("executionTimeMs", System.currentTimeMillis() - startTime);
        return result;
    }

    public List<Map<String, Object>> evaluateAllRules(Map<String, Object> context) {
        return ruleRepository.findActiveRulesOrderByPriority().stream()
                .map(rule -> evaluateRule(rule.getId(), context))
                .collect(Collectors.toList());
    }

    public RuleDTO toggleRuleStatus(Long id) {
        Rule rule = ruleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Rule not found"));
        Rule.RuleStatus newStatus = rule.getStatus() == Rule.RuleStatus.ACTIVE 
                ? Rule.RuleStatus.INACTIVE 
                : Rule.RuleStatus.ACTIVE;
        rule.setStatus(newStatus);
        return new RuleDTO(ruleRepository.save(rule));
    }

    private boolean evaluateExpression(String expressionString, Map<String, Object> context) {
        Expression expression = expressionParser.parseExpression(expressionString);
        StandardEvaluationContext evaluationContext = new StandardEvaluationContext();
        context.forEach(evaluationContext::setVariable);
        Object result = expression.getValue(evaluationContext);
        return result instanceof Boolean ? (Boolean) result : true;
    }

    private Object evaluateExpressionAsObject(String expressionString, Map<String, Object> context) {
        Expression expression = expressionParser.parseExpression(expressionString);
        StandardEvaluationContext evaluationContext = new StandardEvaluationContext();
        context.forEach(evaluationContext::setVariable);
        return expression.getValue(evaluationContext);
    }
}
