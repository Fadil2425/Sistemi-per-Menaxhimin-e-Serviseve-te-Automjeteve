package com.servisautomjeteve.presentation.billing;

import com.servisautomjeteve.billing.Fatura;
import com.servisautomjeteve.billing.MenyraPageses;
import com.servisautomjeteve.billing.StatusiFatures;
import com.servisautomjeteve.business.billing.BillingService;

import java.math.BigDecimal;

public class BillingController {

    private final BillingService billingService;

    public BillingController(BillingService billingService) {
        this.billingService = billingService;
    }

    public Fatura krijoFature(
            int idFatures,
            BigDecimal kostoPunes,
            BigDecimal kostoPjeseve) {

        return billingService.krijoFature(
                idFatures, kostoPunes, kostoPjeseve);
    }

    public String regjistroPagesen(
            int idPageses,
            int idFatures,
            BigDecimal shuma,
            MenyraPageses menyra) {

        return billingService.regjistroPagesen(
                idPageses, idFatures, shuma, menyra);
    }

    public StatusiFatures kontrolloStatusin(int idFatures) {
        return billingService.kontrolloStatusin(idFatures);
    }

    public BigDecimal llogaritTotalin(
            BigDecimal kostoPunes,
            BigDecimal kostoPjeseve) {

        return billingService.llogaritTotalin(
                kostoPunes, kostoPjeseve);
    }
}