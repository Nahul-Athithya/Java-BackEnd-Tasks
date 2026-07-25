package com.dynamicPricing.dynamicPricingSystem.dto;

import com.dynamicPricing.dynamicPricingSystem.Enum.PricingRuleType;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PricingRuleDto {

    private Long id;

    @NotBlank(message = "Rule name is required")
    private String ruleName;

    @NotNull(message = "Pricing rule type is required")
    private PricingRuleType type;

    @NotBlank(message = "Condition is required")
    private String ruleCondition;

    @NotNull(message = "Adjustment value is required")
    @Min(1)
    private Double adjustmentValue;

    @NotNull(message = "Priority is required")
    @Min(1)
    private Integer priority;

    @NotNull(message = "Active status is required")
    private Boolean active;

    public PricingRuleDto() {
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