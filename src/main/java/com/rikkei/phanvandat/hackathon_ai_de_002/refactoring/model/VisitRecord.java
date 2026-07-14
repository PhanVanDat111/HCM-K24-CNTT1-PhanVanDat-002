package com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.model;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public record VisitRecord(String id, BigDecimal baseFee, List<ServiceItem> extraServices) {

    public VisitRecord {
        Objects.requireNonNull(id, "Mã lượt khám không được để trống");
        Objects.requireNonNull(baseFee, "Phí khám cơ bản không được để trống");
        if (baseFee.signum() < 0) {
            throw new IllegalArgumentException("Phí khám cơ bản không được là số âm");
        }
        extraServices = extraServices == null ? List.of() : List.copyOf(extraServices);
    }

    public BigDecimal totalBeforeInsurance() {
        return extraServices.stream()
                .map(ServiceItem::fee)
                .reduce(baseFee, BigDecimal::add);
    }
}
