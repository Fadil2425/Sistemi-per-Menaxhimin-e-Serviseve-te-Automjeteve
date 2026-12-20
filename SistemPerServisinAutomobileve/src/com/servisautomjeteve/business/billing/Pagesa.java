package com.servisautomjeteve.billing;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Pagesa {

    private int idPageses;
    private LocalDate dataPageses;
    private BigDecimal shuma;
    private MenyraPageses menyraPageses;

    public Pagesa(int idPageses, BigDecimal shuma,
                  MenyraPageses menyraPageses) {

        if (shuma == null || shuma.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Shuma e pageses duhet te jete pozitive.");
        }

        if (menyraPageses == null) {
            throw new IllegalArgumentException(
                    "Duhet te caktohet menyra e pageses.");
        }

        this.idPageses = idPageses;
        this.dataPageses = LocalDate.now();
        this.shuma = shuma;
        this.menyraPageses = menyraPageses;
    }

    public int getIdPageses() {
        return idPageses;
    }

    public LocalDate getDataPageses() {
        return dataPageses;
    }

    public BigDecimal getShuma() {
        return shuma;
    }

    public MenyraPageses getMenyraPageses() {
        return menyraPageses;
    }
}