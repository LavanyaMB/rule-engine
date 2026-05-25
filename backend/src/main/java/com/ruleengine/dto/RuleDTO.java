package com.ruleengine.dto;

import com.ruleengine.entity.Rule;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RuleDTO {

    private Long id;

    @NotBlank(message = "Rule name is required")
    private String name;

    private String description;

    @NotBlank(message = "Condition is required")
    private String condition;

    @NotBlank(message = "Action is required")
    private String action;

    @Min(value = 1, message = "Priority must be at least 1")
    private Integer priority;

    private String status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Long executionCount;

    public RuleDTO(Rule rule) {
        this.id = rule.getId();
        this.name = rule.getName();
        this.description = rule.getDescription();
        this.condition = rule.getCondition();
        this.action = rule.getAction();
        this.priority = rule.getPriority();
        this.status = rule.getStatus().name();
        this.createdAt = rule.getCreatedAt();
        this.updatedAt = rule.getUpdatedAt();
        this.executionCount = rule.getExecutionCount();
    }
}
