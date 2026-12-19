
package com.servisautomjeteve.data.repairs;

import java.util.ArrayList;
import java.util.List;

import com.servisautomjeteve.business.repairs.Mekaniku;
import com.servisautomjeteve.business.repairs.Exception1;

public class MekanikuRepository {

    private List<Mekaniku> mekaniket = new ArrayList<>();

    public void ruaj(Mekaniku mekaniku) {
        if (gjejNgaId(mekaniku.getIdMekanikut()) != null) {
            throw new Exception1("Mekaniku ekziston!");
        }

        mekaniket.add(mekaniku);
    }

    public Mekaniku gjejNgaId(int id) {
        for (Mekaniku m : mekaniket) {
            if (m.getIdMekanikut() == id) {
                return m;
            }
        }
        return null;
    }

    public List<Mekaniku> merrTeGjithe() {
        return new ArrayList<>(mekaniket);
    }
}
