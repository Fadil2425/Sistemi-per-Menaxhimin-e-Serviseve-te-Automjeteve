package com.servisautomjeteve.data.parts;

import com.servisautomjeteve.business.parts.PjesaERiparimit;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PjesaERiparimitRepository {

    private final List<PjesaERiparimit> perdorimet =
        new ArrayList<>();

    private final Map<Integer, Map<Integer, Integer>> rezervimet =
        new HashMap<>();

    private int idRadhes = 1;

    public synchronized PjesaERiparimit ruajPerdorimin(
            int idRiparimit, int idPjeses,
            int sasia, BigDecimal cmimiPerNjesi) {

        PjesaERiparimit perdorimi = new PjesaERiparimit(
            idRadhes,
            idRiparimit,
            idPjeses,
            sasia,
            cmimiPerNjesi
        );

        idRadhes = Math.incrementExact(idRadhes);
        perdorimet.add(perdorimi);

        return perdorimi;
    }

    public synchronized List<PjesaERiparimit>
            gjejPjesetERiparimit(int idRiparimit) {

        List<PjesaERiparimit> rezultati = new ArrayList<>();

        for (PjesaERiparimit pjesa : perdorimet) {
            if (pjesa.getIdRiparimit() == idRiparimit) {
                rezultati.add(pjesa);
            }
        }

        return rezultati;
    }

    public synchronized int gjejSasineRezervuar(
            int idRiparimit, int idPjeses) {

        Map<Integer, Integer> sipasRiparimit =
            rezervimet.get(idPjeses);

        return sipasRiparimit == null
            ? 0
            : sipasRiparimit.getOrDefault(idRiparimit, 0);
    }

    public synchronized int gjejTotalinRezervuar(int idPjeses) {

        Map<Integer, Integer> sipasRiparimit =
            rezervimet.get(idPjeses);

        if (sipasRiparimit == null) {
            return 0;
        }

        int totali = 0;

        for (int sasia : sipasRiparimit.values()) {
            totali = Math.addExact(totali, sasia);
        }

        return totali;
    }

    public synchronized void ruajRezervimin(
            int idRiparimit, int idPjeses, int sasia) {

        if (idRiparimit <= 0 || idPjeses <= 0 || sasia <= 0) {
            throw new IllegalArgumentException(
                "Rezervimi nuk eshte i vlefshem."
            );
        }

        Map<Integer, Integer> sipasRiparimit =
            rezervimet.computeIfAbsent(
                idPjeses, id -> new HashMap<>()
            );

        sipasRiparimit.put(
            idRiparimit,
            Math.addExact(
                sipasRiparimit.getOrDefault(idRiparimit, 0),
                sasia
            )
        );
    }

    public synchronized void hiqRezervimin(
            int idRiparimit, int idPjeses, int sasia) {

        int eRezervuar = gjejSasineRezervuar(
            idRiparimit, idPjeses
        );

        if (sasia <= 0 || sasia > eRezervuar) {
            throw new IllegalArgumentException(
                "Sasia nuk mbulohet nga rezervimi."
            );
        }

        Map<Integer, Integer> sipasRiparimit =
            rezervimet.get(idPjeses);

        if (sasia == eRezervuar) {

            sipasRiparimit.remove(idRiparimit);

            if (sipasRiparimit.isEmpty()) {
                rezervimet.remove(idPjeses);
            }

        } else {

            sipasRiparimit.put(
                idRiparimit, eRezervuar - sasia
            );
        }
    }
}