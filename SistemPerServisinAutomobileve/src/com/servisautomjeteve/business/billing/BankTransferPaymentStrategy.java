package com.servisautomjeteve.business.billing;

import com.servisautomjeteve.business.billing.MenyraPageses;
import java.math.BigDecimal;

public class BankTransferPaymentStrategy implements PaymentStrategy {

    @Override
    public MenyraPageses getMenyraPageses() {
        return MenyraPageses.TRANSFER_BANKAR;
    }

    @Override
    public String processPayment(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Shuma e transferit duhet te jete pozitive.");
        }

        return "Transferi bankar u regjistrua per procesim. "
                + "Shuma: " + amount + " EUR";
    }
}