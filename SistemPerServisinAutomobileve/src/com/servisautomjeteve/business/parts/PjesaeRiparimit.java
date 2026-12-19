package com.servisautomjeteve.business.parts;

import java.math.BigDecimal;

public final class PjesaERiparimit {

    private final int id;
    private final int idRiparimit;
    private final int idPjeses;
    private final int sasia;
    private final BigDecimal cmimiPerNjesi;

    public PjesaERiparimit(int id, int idRiparimit,
                           int idPjeses, int sasia,
                           BigDecimal cmimiPerNjesi) {

        if (id <= 0 || idRiparimit <= 0 ||
            idPjeses <= 0 || sasia <= 0) {
            throw new IllegalArgumentException(
                "ID-te dhe sasia duhet te jene pozitive."
            );
        }

        if (cmimiPerNjesi == null ||
            cmimiPerNjesi.signum() < 0) {
            throw new IllegalArgumentException(
                "Cmimi nuk mund te jete negativ."
            );
        }

        this.id = id;
        this.idRiparimit = idRiparimit;
        this.idPjeses = idPjeses;
        this.sasia = sasia;
        this.cmimiPerNjesi = cmimiPerNjesi;
    }

    public int getId() {
        return id;
    }

    public int getIdRiparimit() {
        return idRiparimit;
    }

    public int getIdPjeses() {
        return idPjeses;
    }

    public int getSasia() {
        return sasia;
    }

    public BigDecimal getCmimiPerNjesi() {
        return cmimiPerNjesi;
    }

    public BigDecimal llogaritKoston() {
        return cmimiPerNjesi.multiply(
            BigDecimal.valueOf(sasia)
        );
    }
}
