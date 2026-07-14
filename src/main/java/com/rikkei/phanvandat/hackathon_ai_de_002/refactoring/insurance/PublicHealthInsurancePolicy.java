package com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.insurance;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class PublicHealthInsurancePolicy implements InsurancePolicy {

    private static final BigDecimal PATIENT_RATE = new BigDecimal("0.20");

    @Override
    public BigDecimal calculatePatientPayable(BigDecimal totalFee) {
        return totalFee.multiply(PATIENT_RATE).setScale(0, RoundingMode.HALF_UP);
    }
}
