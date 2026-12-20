package com.servisautomjeteve.data.billing;

import com.servisautomjeteve.business.billing.Pagesa;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class PagesaRepository {

    private final Map<Integer, Pagesa> pagesat = new HashMap<>();

    // Ruajtja e pageses
    public void save(Pagesa pagesa) {
        if (pagesa == null) {
            throw new IllegalArgumentException(
                    "Pagesa nuk mund te jete null.");
        }

        pagesat.put(pagesa.getIdPageses(), pagesa);
    }

    // Gjetja e pageses sipas ID-se
    public Optional<Pagesa> findById(int idPageses) {
        return Optional.ofNullable(pagesat.get(idPageses));
    }

    // Kthimi i te gjitha pagesave
    public List<Pagesa> findAll() {
        return new ArrayList<>(pagesat.values());
    }

    // Gjetja e pagesave per nje fature
    public List<Pagesa> findByFaturaId(int idFatures) {
        return pagesat.values()
                .stream()
                .filter(p -> p.getIdFatures() == idFatures)
                .collect(Collectors.toList());
    }

    // Kontrollimi nese ekziston pagesa
    public boolean existsById(int idPageses) {
        return pagesat.containsKey(idPageses);
    }

    // Fshirja e pageses
    public void deleteById(int idPageses) {
        pagesat.remove(idPageses);
    }

    // Numri total i pagesave
    public int count() {
        return pagesat.size();
    }
}