
package com.servisautomjeteve.data.reservations;

import java.util.ArrayList;
import java.util.List;

import com.servisautomjeteve.business.reservations.Automjeti;

public class AutomjetiRepository {

    private List<Automjeti> automjetet = new ArrayList<>();

    public void ruaj(Automjeti automjeti) {

        if (gjejNgaId(automjeti.getIdAutomjetit()) != null) {
            throw new IllegalArgumentException("Automjeti ekziston!");
        }

        for (Automjeti a : automjetet) {
            if (a.getTarga().equalsIgnoreCase(automjeti.getTarga())) {
                throw new IllegalArgumentException("Kjo targe ekziston!");
            }
        }

        automjetet.add(automjeti);
    }

    public Automjeti gjejNgaId(int id) {

        for (Automjeti a : automjetet) {
            if (a.getIdAutomjetit() == id) {
                return a;
            }
        }

        return null;
    }

    public List<Automjeti> merrTeGjithe() {
        return new ArrayList<>(automjetet);
    }
}
