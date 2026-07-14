package com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

public record Invoice(Patient patient, String visitId, BigDecimal totalFee, String status, Instant paidAt) {

    public Invoice {
        Objects.requireNonNull(patient, "Bệnh nhân không được để trống");
        Objects.requireNonNull(visitId, "Mã lượt khám không được để trống");
        Objects.requireNonNull(totalFee, "Tổng phí không được để trống");
        Objects.requireNonNull(status, "Trạng thái hóa đơn không được để trống");
        Objects.requireNonNull(paidAt, "Thời điểm thanh toán không được để trống");
    }
}
