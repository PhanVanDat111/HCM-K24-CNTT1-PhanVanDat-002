package com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.insurance;

import java.math.BigDecimal;

@FunctionalInterface
public interface InsurancePolicy {

    BigDecimal calculatePatientPayable(BigDecimal totalFee);
}
