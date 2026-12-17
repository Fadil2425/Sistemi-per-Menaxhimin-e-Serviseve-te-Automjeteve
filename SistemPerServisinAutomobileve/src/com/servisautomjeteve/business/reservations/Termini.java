
package com.servisautomjeteve.business.reservations;

import java.time.LocalDate;
import java.time.LocalTime;

public class Termini {

    private int idTerminit;
    private int idKlientit;
    private int idAutomjetit;

    private LocalDate data;
    private LocalTime ora;
    private String arsyeja;

    private StatusTermini statusi;

    public Termini(int idTerminit, int idKlientit,
                   int idAutomjetit, LocalDate data,
                   LocalTime ora, String arsyeja) {

        if (idTerminit <= 0 || idKlientit <= 0 || idAutomjetit <= 0) {
            throw new IllegalArgumentException("ID nuk eshte valide.");
        }

        if (data == null || ora == null || arsyeja == null || arsyeja.isBlank()) {
            throw new IllegalArgumentException("Te gjitha te dhenat duhet te plotesohen.");
        }

        this.idTerminit = idTerminit;
        this.idKlientit = idKlientit;
        this.idAutomjetit = idAutomjetit;
        this.data = data;
        this.ora = ora;
        this.arsyeja = arsyeja;
        this.statusi = StatusTermini.I_KRIJUAR;
    }

    public void konfirmo() {
        if (statusi != StatusTermini.I_KRIJUAR) {
            throw new IllegalStateException("Termini nuk mund te konfirmohet.");
        }

        statusi = StatusTermini.I_KONFIRMUAR;
    }

    public void pranoAutomjetin() {
        if (statusi != StatusTermini.I_KONFIRMUAR) {
            throw new IllegalStateException("Termini duhet te jete i konfirmuar.");
        }

        statusi = StatusTermini.I_PRANUAR;
    }

    public void perfundoPranimin() {
        if (statusi != StatusTermini.I_PRANUAR) {
            throw new IllegalStateException("Automjeti nuk eshte pranuar.");
        }

        statusi = StatusTermini.I_PERFUNDUAR;
    }

    public void anulo() {
        if (statusi == StatusTermini.I_PRANUAR
                || statusi == StatusTermini.I_PERFUNDUAR
                || statusi == StatusTermini.I_ANULUAR) {
            throw new IllegalStateException("Ky termin nuk mund te anulohet.");
        }

        statusi = StatusTermini.I_ANULUAR;
    }

    public int getIdTerminit() {
        return idTerminit;
    }

    public int getIdKlientit() {
        return idKlientit;
    }

    public int getIdAutomjetit() {
        return idAutomjetit;
    }

    public LocalDate getData() {
        return data;
    }

    public LocalTime getOra() {
        return ora;
    }

    public String getArsyeja() {
        return arsyeja;
    }

    public StatusTermini getStatusi() {
        return statusi;
    }
}
