package com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.model;

import java.math.BigDecimal;
import java.util.Objects;

public record ServiceItem(String name, BigDecimal fee) {

    public ServiceItem {
        Objects.requireNonNull(name, "Tên dịch vụ không được để trống");
        Objects.requireNonNull(fee, "Phí dịch vụ không được để trống");
        if (fee.signum() < 0) {
            throw new IllegalArgumentException("Phí dịch vụ không được là số âm");
        }
    }
}
