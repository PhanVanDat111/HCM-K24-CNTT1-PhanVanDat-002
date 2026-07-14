package com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.insurance;

import java.math.BigDecimal;

public final class BaoVietInsurancePolicy implements InsurancePolicy {

    private static final BigDecimal COVERAGE = new BigDecimal("500000");

    @Override
    public BigDecimal calculatePatientPayable(BigDecimal totalFee) {
        return totalFee.subtract(COVERAGE).max(BigDecimal.ZERO);
    }
}
