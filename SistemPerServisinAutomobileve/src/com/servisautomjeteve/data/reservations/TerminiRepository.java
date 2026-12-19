
package com.servisautomjeteve.data.reservations;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import com.servisautomjeteve.business.reservations.Termini;
import com.servisautomjeteve.business.reservations.StatusTermini;

public class TerminiRepository {

    private List<Termini> terminet = new ArrayList<>();

    public void ruaj(Termini termini) {

        if (gjejNgaId(termini.getIdTerminit()) != null) {
            throw new IllegalArgumentException("Termini ekziston!");
        }

        terminet.add(termini);
    }

    public Termini gjejNgaId(int id) {

        for (Termini t : terminet) {
            if (t.getIdTerminit() == id) {
                return t;
            }
        }

        return null;
    }

    public boolean kaTerminNeOrar(LocalDate data, LocalTime ora) {

        for (Termini t : terminet) {

            if (t.getData().equals(data)
                    && t.getOra().equals(ora)
                    && t.getStatusi() != StatusTermini.I_ANULUAR) {
                return true;
            }
        }

        return false;
    }

    public List<Termini> merrTeGjithe() {
        return new ArrayList<>(terminet);
    }
}
