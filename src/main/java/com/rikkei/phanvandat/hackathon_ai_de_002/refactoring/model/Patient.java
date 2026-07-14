package com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.model;

import java.util.Objects;

public record Patient(String id, String fullName, String phone, boolean active) {

    public Patient {
        Objects.requireNonNull(id, "Mã bệnh nhân không được để trống");
        Objects.requireNonNull(fullName, "Tên bệnh nhân không được để trống");
        Objects.requireNonNull(phone, "Số điện thoại không được để trống");
    }
}
