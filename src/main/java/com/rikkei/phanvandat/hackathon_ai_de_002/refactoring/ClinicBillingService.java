package com.rikkei.phanvandat.hackathon_ai_de_002.refactoring;

import com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.insurance.InsurancePolicy;
import com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.model.Invoice;
import com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.model.Patient;
import com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.model.VisitRecord;
import com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.notification.NotificationService;
import com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.payment.PaymentGateway;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.util.Objects;

public final class ClinicBillingService {

    private final NotificationService notificationService;
    private final Clock clock;

    public ClinicBillingService(NotificationService notificationService) {
        this(notificationService, Clock.systemUTC());
    }

    public ClinicBillingService(NotificationService notificationService, Clock clock) {
        this.notificationService = Objects.requireNonNull(notificationService);
        this.clock = Objects.requireNonNull(clock);
    }

    public Invoice calculateAndPay(Patient patient, VisitRecord visit, InsurancePolicy insurancePolicy,
                                   PaymentGateway paymentGateway) {
        Objects.requireNonNull(patient, "Bệnh nhân không được để trống");
        Objects.requireNonNull(visit, "Lượt khám không được để trống");
        Objects.requireNonNull(insurancePolicy, "Chính sách bảo hiểm không được để trống");
        Objects.requireNonNull(paymentGateway, "Cổng thanh toán không được để trống");

        if (!patient.active()) {
            throw new IllegalStateException("Hồ sơ bệnh nhân đang bị khóa");
        }

        BigDecimal payable = insurancePolicy.calculatePatientPayable(visit.totalBeforeInsurance());
        if (payable == null || payable.signum() < 0) {
            throw new IllegalStateException("Chính sách bảo hiểm trả về số tiền không hợp lệ");
        }

        paymentGateway.pay(patient, payable);
        Invoice invoice = new Invoice(patient, visit.id(), payable, "PAID", Instant.now(clock));
        notificationService.sendBillingNotification(invoice);
        return invoice;
    }
}
