package com.servisautomjeteve.data.billing;

import com.servisautomjeteve.business.billing.Fatura;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class FaturaRepository {

    private final Map<Integer, Fatura> faturat = new HashMap<>();

    // Ruajtja e fatures
    public void save(Fatura fatura) {
        if (fatura == null) {
            throw new IllegalArgumentException(
                    "Fatura nuk mund te jete null.");
        }

        faturat.put(fatura.getIdFatures(), fatura);
    }

    // Gjetja e fatures sipas ID-se
    public Optional<Fatura> findById(int idFatures) {
        return Optional.ofNullable(faturat.get(idFatures));
    }

    // Kthimi i te gjitha faturave
    public List<Fatura> findAll() {
        return new ArrayList<>(faturat.values());
    }

    // Kontrollimi nese ekziston fatura
    public boolean existsById(int idFatures) {
        return faturat.containsKey(idFatures);
    }

    // Fshirja e fatures
    public void deleteById(int idFatures) {
        faturat.remove(idFatures);
    }

    // Numri total i faturave
    public int count() {
        return faturat.size();
    }
}