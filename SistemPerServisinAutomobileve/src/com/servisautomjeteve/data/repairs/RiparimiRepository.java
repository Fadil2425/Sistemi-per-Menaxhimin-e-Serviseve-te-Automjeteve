
package com.servisautomjeteve.data.repairs;

import java.util.ArrayList;
import java.util.List;

import com.servisautomjeteve.business.repairs.Riparimi;
import com.servisautomjeteve.business.repairs.Exception1;

public class RiparimiRepository {

    private List<Riparimi> riparimet = new ArrayList<>();

    public void ruaj(Riparimi riparimi) {
        if (gjejNgaId(riparimi.getIdRiparimit()) != null) {
            throw new Exception1("Riparimi ekziston!");
        }

        riparimet.add(riparimi);
    }

    public Riparimi gjejNgaId(int id) {
        for (Riparimi r : riparimet) {
            if (r.getIdRiparimit() == id) {
                return r;
            }
        }
        return null;
    }

    public List<Riparimi> merrTeGjitha() {
        return new ArrayList<>(riparimet);
    }
}
