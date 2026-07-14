package com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.notification;

import com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.model.Invoice;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SmsNotificationService implements NotificationService {

    private static final Logger log = LoggerFactory.getLogger(SmsNotificationService.class);

    @Override
    public void sendBillingNotification(Invoice invoice) {
        log.info("Đã gửi thông tin hóa đơn {} qua SMS đến số {}", invoice.visitId(), invoice.patient().phone());
    }
}
