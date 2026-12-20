package com.servisautomjeteve.billing;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Pagesa {

    private int idPageses;
    private int idFatures;
    private LocalDate dataPageses;
    private BigDecimal shuma;
    private MenyraPageses menyraPageses;

    public Pagesa(int idPageses, int idFatures,
                  BigDecimal shuma,
                  MenyraPageses menyraPageses) {

        if (idFatures <= 0) {
            throw new IllegalArgumentException(
                    "ID e fatures duhet te jete pozitive.");
        }

        if (shuma == null || shuma.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Shuma duhet te jete pozitive.");
        }

        if (menyraPageses == null) {
            throw new IllegalArgumentException(
                    "Menyra e pageses nuk eshte caktuar.");
        }

        this.idPageses = idPageses;
        this.idFatures = idFatures;
        this.dataPageses = LocalDate.now();
        this.shuma = shuma;
        this.menyraPageses = menyraPageses;
    }

    public int getIdPageses() {
        return idPageses;
    }

    public int getIdFatures() {
        return idFatures;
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