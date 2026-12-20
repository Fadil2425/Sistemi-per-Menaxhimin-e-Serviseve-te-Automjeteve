package com.servisautomjeteve.business.billing;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Fatura {

    private int idFatures;
    private int idRiparimit;
    private LocalDate dataLeshimit;
    private BigDecimal totali;
    private StatusiFatures statusi;

        public Fatura(int idFatures,int idRiparimit,BigDecimal totali) {
        if (totali == null || totali.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Totali nuk eshte valid.");
        }

        this.idFatures = idFatures;
        this.idRiparimit = idRiparimit;
        this.dataLeshimit = LocalDate.now();
        this.totali = totali;
        this.statusi = StatusiFatures.E_KRIJUAR;
    }

    public int getIdFatures() {
        return idFatures;
    }

    public int getIdRiparimit() {
        return idRiparimit;
    }   

    public LocalDate getDataLeshimit() {
        return dataLeshimit;
    }

    public BigDecimal getTotali() {
        return totali;
    }

    public StatusiFatures getStatusi() {
        return statusi;
    }

    public void ndryshoStatusin(StatusiFatures statusi) {
        if (statusi == null) {
            throw new IllegalArgumentException("Statusi nuk mund te jete null.");
        }
        this.statusi = statusi;
    }

    @Override
    public String toString() {
        return "Fatura{" +
                "idFatures=" + idFatures +
                ", dataLeshimit=" + dataLeshimit +
                ", totali=" + totali +
                ", statusi=" + statusi +
                '}';
    }
}