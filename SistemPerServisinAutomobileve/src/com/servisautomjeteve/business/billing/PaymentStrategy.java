package com.servisautomjeteve.business.billing;

import com.servisautomjeteve.business.billing.MenyraPageses;
import java.math.BigDecimal;

public interface PaymentStrategy {

    MenyraPageses getMenyraPageses();

    String processPayment(BigDecimal amount);
}