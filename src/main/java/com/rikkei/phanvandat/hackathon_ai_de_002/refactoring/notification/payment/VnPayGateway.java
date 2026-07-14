package com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.payment;

import com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.model.Patient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public final class VnPayGateway implements PaymentGateway {

    private static final Logger log = LoggerFactory.getLogger(VnPayGateway.class);

    @Override
    public void pay(Patient patient, BigDecimal amount) {
        log.info("Đang chuyển bệnh nhân {} sang cổng thanh toán VNPay, số tiền {} VNĐ", patient.id(), amount);
    }
}
