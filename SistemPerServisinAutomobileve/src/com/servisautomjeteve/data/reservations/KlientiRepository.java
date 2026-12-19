
package com.servisautomjeteve.data.reservations;

import java.util.ArrayList;
import java.util.List;

import com.servisautomjeteve.business.reservations.Klienti;

public class KlientiRepository {

    private List<Klienti> klientet = new ArrayList<>();

    public void ruaj(Klienti klienti) {

        if (gjejNgaId(klienti.getIdKlientit()) != null) {
            throw new IllegalArgumentException("Klienti ekziston!");
        }

        klientet.add(klienti);
    }

    public Klienti gjejNgaId(int id) {

        for (Klienti k : klientet) {
            if (k.getIdKlientit() == id) {
                return k;
            }
        }

        return null;
    }

    public List<Klienti> merrTeGjithe() {
        return new ArrayList<>(klientet);
    }
}
