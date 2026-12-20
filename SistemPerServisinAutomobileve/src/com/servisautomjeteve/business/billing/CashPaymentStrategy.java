package com.servisautomjeteve.business.billing;

import com.servisautomjeteve.business.billing.MenyraPageses;
import java.math.BigDecimal;

public class CashPaymentStrategy implements PaymentStrategy {

    @Override
    public MenyraPageses getMenyraPageses() {
        return MenyraPageses.PARA_TE_GATSHME;
    }

    @Override
    public String processPayment(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Shuma e pageses duhet te jete pozitive.");
        }

        return "Pagesa me para te gatshme u procesua me sukses. "
                + "Shuma: " + amount + " EUR";
    }
}