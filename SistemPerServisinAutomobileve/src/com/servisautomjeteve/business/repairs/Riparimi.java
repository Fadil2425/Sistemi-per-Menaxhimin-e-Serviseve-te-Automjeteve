
package com.servisautomjeteve.business.repairs;

import java.time.LocalDate;

public class Riparimi {

    private int idRiparimit;
    private int idDiagnostikimit;
    private int idMekanikut;
    private int idTermini;

    private LocalDate dataFillimit;
    private LocalDate dataPerfundimit;

    private String pershkrimiPunes;
    private StatusRiparimi statusi;
    private double kostoPunes;

    public Riparimi(int idRiparimit, String pershkrimiPunes) {

        if (idRiparimit <= 0) {
            throw new Exception1("ID e riparimit nuk eshte valide.");
        }

        this.idRiparimit = idRiparimit;
        this.pershkrimiPunes = pershkrimiPunes;
        this.statusi = StatusRiparimi.NE_PRITJE;
        this.kostoPunes = 0;
    }

    public void vendosDiagnostikimin(int idDiagnostikimit) {

        if (statusi != StatusRiparimi.NE_PRITJE) {
            throw new Exception1("Riparimi nuk eshte ne pritje.");
        }

        if (idDiagnostikimit <= 0) {
            throw new Exception1("Diagnostikimi nuk eshte valid.");
        }

        this.idDiagnostikimit = idDiagnostikimit;
        this.statusi = StatusRiparimi.I_DIAGNOSTIKUAR;
    }

    public void nisRiparimin(int idMekanikut) {

        if (statusi != StatusRiparimi.I_DIAGNOSTIKUAR) {
            throw new Exception1("Duhet te kryhet diagnostikimi fillimisht.");
        }

        if (idMekanikut <= 0) {
            throw new Exception1("Mekaniku nuk eshte valid.");
        }

        this.idMekanikut = idMekanikut;
        this.dataFillimit = LocalDate.now();
        this.statusi = StatusRiparimi.NE_PROCES;
    }

    public void perfundoRiparimin(double kostoPunes) {

        if (statusi != StatusRiparimi.NE_PROCES) {
            throw new Exception1("Riparimi nuk eshte ne proces.");
        }

        if (kostoPunes < 0) {
            throw new Exception1("Kostoja nuk mund te jete negative.");
        }

        this.kostoPunes = kostoPunes;
        this.dataPerfundimit = LocalDate.now();
        this.statusi = StatusRiparimi.I_PERFUNDUAR;
    }

    public void anuloRiparimin() {

        if (statusi == StatusRiparimi.I_PERFUNDUAR || statusi == StatusRiparimi.I_ANULUAR) {
            throw new Exception1("Riparimi nuk mund te anulohet.");
        }

        this.statusi = StatusRiparimi.I_ANULUAR;
    }

    public int getIdRiparimit() {
        return idRiparimit;
    }

    public int getIdDiagnostikimit() {
        return idDiagnostikimit;
    }

    public int getIdMekanikut() {
        return idMekanikut;
    }

    public LocalDate getDataFillimit() {
        return dataFillimit;
    }

    public LocalDate getDataPerfundimit() {
        return dataPerfundimit;
    }

    public String getPershkrimiPunes() {
        return pershkrimiPunes;
    }

    public StatusRiparimi getStatusi() {
        return statusi;
    }

    public double getKostoPunes() {
        return kostoPunes;
    }

    public int getIdTerminit() {
        return idTermini;
    }
    
    public void setIdTermini(int idTermini) {
        if (idTermini <= 0) {
            throw new Exception1("ID e terminit nuk eshte valide."
            );
        }

        this.idTermini = idTermini;
    }
}
