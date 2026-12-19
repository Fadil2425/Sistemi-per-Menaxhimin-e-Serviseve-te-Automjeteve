
package com.servisautomjeteve.business.parts;

import java.math.BigDecimal;
import java.util.Objects;

public final class PjesaRezerve {

    private final int idPjeses;
    private final String emri;
    private final String pershkrimi;
    private final BigDecimal cmimi;
    private final int sasiaNeStok;

    public PjesaRezerve(int idPjeses, String emri,
                        String pershkrimi, BigDecimal cmimi,
                        int sasiaNeStok) {

        if (idPjeses <= 0 || emri == null || emri.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "ID dhe emri duhet te jene te vlefshem."
            );
        }

        if (cmimi == null || cmimi.signum() < 0 || sasiaNeStok < 0) {
            throw new IllegalArgumentException(
                "Cmimi dhe stoku nuk mund te jene negative."
            );
        }

        this.idPjeses = idPjeses;
        this.emri = emri;
        this.pershkrimi = Objects.requireNonNull(pershkrimi);
        this.cmimi = cmimi;
        this.sasiaNeStok = sasiaNeStok;
    }

    public int getIdPjeses() {
        return idPjeses;
    }

    public String getEmri() {
        return emri;
    }

    public String getPershkrimi() {
        return pershkrimi;
    }

    public BigDecimal getCmimi() {
        return cmimi;
    }

    public int getSasiaNeStok() {
        return sasiaNeStok;
    }

    public PjesaRezerve perditesoStokun(int sasiaERe) {
        return new PjesaRezerve(
            idPjeses, emri, pershkrimi, cmimi, sasiaERe
        );
    }
}
