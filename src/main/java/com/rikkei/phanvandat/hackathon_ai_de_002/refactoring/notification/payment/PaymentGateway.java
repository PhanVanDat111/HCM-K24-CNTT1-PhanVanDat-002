package com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.payment;

import com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.model.Patient;

import java.math.BigDecimal;

@FunctionalInterface
public interface PaymentGateway {

    void pay(Patient patient, BigDecimal amount);
}
