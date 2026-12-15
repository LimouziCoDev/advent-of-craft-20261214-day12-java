package com.christmastown.creditbureau;

import java.math.BigDecimal;

public record AllocationDecision(AllocationResult result, BigDecimal approvedBudget, String reason) {

    public AllocationDecision(AllocationResult result, BigDecimal approvedBudget) {
        this(result, approvedBudget, null);
    }
}
