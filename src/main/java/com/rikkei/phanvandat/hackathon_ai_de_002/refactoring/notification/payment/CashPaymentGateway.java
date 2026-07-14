package com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.payment;

import com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.model.Patient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public final class CashPaymentGateway implements PaymentGateway {

    private static final Logger log = LoggerFactory.getLogger(CashPaymentGateway.class);

    @Override
    public void pay(Patient patient, BigDecimal amount) {
        log.info("Đã ghi nhận thanh toán tiền mặt {} VNĐ cho bệnh nhân {}. Vui lòng in biên lai tại quầy.", amount, patient.id());
    }
}
