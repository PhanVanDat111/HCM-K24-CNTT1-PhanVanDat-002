package com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.insurance;

import java.math.BigDecimal;

public final class NoInsurancePolicy implements InsurancePolicy {

    @Override
    public BigDecimal calculatePatientPayable(BigDecimal totalFee) {
        return totalFee;
    }
}
