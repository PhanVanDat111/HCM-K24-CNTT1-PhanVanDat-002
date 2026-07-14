package com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.notification;

import com.rikkei.phanvandat.hackathon_ai_de_002.refactoring.model.Invoice;

@FunctionalInterface
public interface NotificationService {

    void sendBillingNotification(Invoice invoice);
}
