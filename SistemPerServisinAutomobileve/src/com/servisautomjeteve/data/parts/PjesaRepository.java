package com.servisautomjeteve.data.parts;

import com.servisautomjeteve.business.parts.PjesaRezerve;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class PjesaRepository {

    private final Map<Integer, PjesaRezerve> pjeset =
        new LinkedHashMap<>();

    public synchronized Optional<PjesaRezerve> gjejPjesen(
            int idPjeses) {

        return Optional.ofNullable(pjeset.get(idPjeses));
    }

    public synchronized List<PjesaRezerve> gjejTeGjitha() {
        return new ArrayList<>(pjeset.values());
    }

    public synchronized void ruajPjesen(PjesaRezerve pjesa) {

        if (pjeset.containsKey(pjesa.getIdPjeses())) {
            throw new IllegalArgumentException(
                "Pjesa me kete ID ekziston."
            );
        }

        pjeset.put(pjesa.getIdPjeses(), pjesa);
    }

    public synchronized void perditesoSasine(
            int idPjeses, int sasiaERe) {

        PjesaRezerve pjesa = gjejPjesen(idPjeses)
            .orElseThrow(() -> new IllegalArgumentException(
                "Pjesa nuk ekziston."
            ));

        pjeset.put(
            idPjeses,
            pjesa.perditesoStokun(sasiaERe)
        );
    }
}