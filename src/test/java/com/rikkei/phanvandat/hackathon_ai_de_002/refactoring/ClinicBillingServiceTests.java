package com.rikkei.phanvandat.hackathon_ai_de_002.refactoring;

import com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.insurance.BaoVietInsurancePolicy;
import com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.insurance.PublicHealthInsurancePolicy;
import com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.model.Invoice;
import com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.model.Patient;
import com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.model.ServiceItem;
import com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.model.VisitRecord;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ClinicBillingServiceTests {

    private static final Patient ACTIVE_PATIENT = new Patient("BN001", "Nguyễn Văn An", "0901234567", true);
    private static final VisitRecord VISIT = new VisitRecord(
            "LK001",
            new BigDecimal("1000000"),
            List.of(new ServiceItem("Xét nghiệm", new BigDecimal("200000")))
    );

    @Test
    void bhytChiThanhToanHaiMuoiPhanTram() {
        AtomicReference<Invoice> notifiedInvoice = new AtomicReference<>();
        AtomicReference<BigDecimal> paidAmount = new AtomicReference<>();
        Clock clock = Clock.fixed(Instant.parse("2026-07-14T00:00:00Z"), ZoneOffset.UTC);
        ClinicBillingService service = new ClinicBillingService(notifiedInvoice::set, clock);

        Invoice invoice = service.calculateAndPay(
                ACTIVE_PATIENT,
                VISIT,
                new PublicHealthInsurancePolicy(),
                (patient, amount) -> paidAmount.set(amount)
        );

        assertThat(invoice.totalFee()).isEqualByComparingTo("240000");
        assertThat(paidAmount.get()).isEqualByComparingTo("240000");
        assertThat(notifiedInvoice.get()).isEqualTo(invoice);
        assertThat(invoice.status()).isEqualTo("PAID");
    }

    @Test
    void baoVietKhongLamTongTienAm() {
        VisitRecord lowCostVisit = new VisitRecord("LK002", new BigDecimal("200000"), List.of());
        ClinicBillingService service = new ClinicBillingService(invoice -> { });

        Invoice invoice = service.calculateAndPay(
                ACTIVE_PATIENT,
                lowCostVisit,
                new BaoVietInsurancePolicy(),
                (patient, amount) -> { }
        );

        assertThat(invoice.totalFee()).isZero();
    }

    @Test
    void tuChoiHoSoBenhNhanBiKhoa() {
        Patient lockedPatient = new Patient("BN002", "Trần Thị Bình", "0900000000", false);
        ClinicBillingService service = new ClinicBillingService(invoice -> { });

        assertThatThrownBy(() -> service.calculateAndPay(
                lockedPatient,
                VISIT,
                new PublicHealthInsurancePolicy(),
                (patient, amount) -> { }
        )).isInstanceOf(IllegalStateException.class)
                .hasMessage("Hồ sơ bệnh nhân đang bị khóa");
    }
}
