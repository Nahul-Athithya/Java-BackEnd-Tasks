package com.dynamicPricing.dynamicPricingSystem.Entity;

import com.dynamicPricing.dynamicPricingSystem.Enum.PricingRuleType;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "pricing_rules")
public class PricingRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Rule name is required")
    @Column(nullable = false)
    private String ruleName;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PricingRuleType type;

    @NotBlank(message = "Condition is required")
    @Column(nullable = false)
    private String ruleCondition;

    @NotNull
    @Min(1)
    @Column(nullable = false)
    private Double adjustmentValue;

    @NotNull
    @Min(1)
    @Column(nullable = false)
    private Integer priority;

    @NotNull
    @Column(nullable = false)
    private Boolean active;

    public PricingRule() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public PricingRuleType getType() {
        return type;
    }

    public void setType(PricingRuleType type) {
        this.type = type;
    }

    public String getRuleCondition() {
        return ruleCondition;
    }

    public void setRuleCondition(String ruleCondition) {
        this.ruleCondition = ruleCondition;
    }

    public Double getAdjustmentValue() {
        return adjustmentValue;
    }

    public void setAdjustmentValue(Double adjustmentValue) {
        this.adjustmentValue = adjustmentValue;
    }

    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}