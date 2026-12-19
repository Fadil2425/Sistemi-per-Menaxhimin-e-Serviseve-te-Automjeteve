
package com.servisautomjeteve.data.repairs;

import java.util.ArrayList;
import java.util.List;

import com.servisautomjeteve.business.repairs.Diagnostikimi;
import com.servisautomjeteve.business.repairs.Exception1;

public class DiagnostikimiRepository {

    private List<Diagnostikimi> diagnostikimet = new ArrayList<>();

    public void ruaj(Diagnostikimi diagnostikimi) {
        if (gjejNgaId(diagnostikimi.getIdDiagnostikimit()) != null) {
            throw new Exception1("Diagnostikimi ekziston!");
        }

        diagnostikimet.add(diagnostikimi);
    }

    public Diagnostikimi gjejNgaId(int id) {
        for (Diagnostikimi d : diagnostikimet) {
            if (d.getIdDiagnostikimit() == id) {
                return d;
            }
        }
        return null;
    }

    public List<Diagnostikimi> merrTeGjitha() {
        return new ArrayList<>(diagnostikimet);
    }
}
