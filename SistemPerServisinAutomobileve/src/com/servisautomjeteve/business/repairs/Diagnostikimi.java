
package com.servisautomjeteve.business.repairs;

import java.time.LocalDate;

public class Diagnostikimi {

    private int idDiagnostikimit;
    private int idRiparimit;
    private LocalDate data;
    private String pershkrimiProblemit;
    private String rezultati;
    private String rekomandimi;

    public Diagnostikimi(int idDiagnostikimit, int idRiparimit,String pershkrimiProblemit,String rezultati, String rekomandimi) {

        if (idDiagnostikimit <= 0 || idRiparimit <= 0) {
            throw new Exception1("ID nuk eshte valide.");
        }

        this.idDiagnostikimit = idDiagnostikimit;
        this.idRiparimit = idRiparimit;
        this.data = LocalDate.now();
        this.pershkrimiProblemit = pershkrimiProblemit;
        this.rezultati = rezultati;
        this.rekomandimi = rekomandimi;
    }

    public int getIdDiagnostikimit() {
        return idDiagnostikimit;
    }

    public int getIdRiparimit() {
        return idRiparimit;
    }

    public LocalDate getData() {
        return data;
    }

    public String getPershkrimiProblemit() {
        return pershkrimiProblemit;
    }

    public String getRezultati() {
        return rezultati;
    }

    public String getRekomandimi() {
        return rekomandimi;
    }
}
