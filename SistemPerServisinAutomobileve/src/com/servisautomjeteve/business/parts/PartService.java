package com.servisautomjeteve.business.parts;

import com.servisautomjeteve.data.parts.PjesaRepository;
import com.servisautomjeteve.data.parts.PjesaERiparimitRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.function.IntPredicate;

public class PartService {

    private static final int STOKU_MINIMAL = 5;

    private final PjesaRepository pjesaRepository;
    private final PjesaERiparimitRepository perdorimiRepository;
    private final IntPredicate ekzistonRiparimi;

    public PartService(
            PjesaRepository pjesaRepository,
            PjesaERiparimitRepository perdorimiRepository,
            IntPredicate ekzistonRiparimi) {

        this.pjesaRepository =
            Objects.requireNonNull(pjesaRepository);

        this.perdorimiRepository =
            Objects.requireNonNull(perdorimiRepository);

        this.ekzistonRiparimi =
            Objects.requireNonNull(ekzistonRiparimi);
    }

    // Regjistrimi i nje pjese rezerve
    public void regjistroPjesen(PjesaRezerve pjesa) {

        pjesaRepository.ruajPjesen(
            Objects.requireNonNull(pjesa)
        );
    }

    // Shfaqja e te gjitha pjeseve
    public List<PjesaRezerve> shfaqPjeset() {

        return pjesaRepository.gjejTeGjitha();
    }

    // Kontrollimi i stokut fizik
    public int kontrolloStokun(int idPjeses) {

        return merrPjesen(idPjeses).getSasiaNeStok();
    }

    // Perditesimi i stokut
    public void perditesoStokun(int idPjeses, int sasiaERe) {

        synchronized (pjesaRepository) {

            merrPjesen(idPjeses);

            if (sasiaERe <
                perdorimiRepository.gjejTotalinRezervuar(idPjeses)) {

                throw new IllegalArgumentException(
                    "Stoku nuk mund te jete nen sasine e rezervuar."
                );
            }

            pjesaRepository.perditesoSasine(
                idPjeses, sasiaERe
            );
        }
    }

    // Llogaritja e sasise se lire
    public int sasiaDisponueshme(int idPjeses) {

        synchronized (pjesaRepository) {

            return kontrolloStokun(idPjeses)
                - perdorimiRepository.gjejTotalinRezervuar(idPjeses);
        }
    }

    // Kontrollimi i disponueshmerise
    public boolean kontrolloDisponueshmerine(
            int idPjeses, int sasia) {

        kontrolloSasine(sasia);

        return sasiaDisponueshme(idPjeses) >= sasia;
    }

    // Rezervimi i pjeseve per nje riparim
    public void rezervoPjese(
            int idRiparimit, int idPjeses, int sasia) {

        kontrolloRiparimin(idRiparimit);
        kontrolloSasine(sasia);

        synchronized (pjesaRepository) {

            if (!kontrolloDisponueshmerine(idPjeses, sasia)) {

                throw new IllegalStateException(
                    "Nuk ka sasi te mjaftueshme ne stok."
                );
            }

            perdorimiRepository.ruajRezervimin(
                idRiparimit, idPjeses, sasia
            );
        }
    }

    // Regjistrimi i pjeseve te perdorura
    public PjesaERiparimit regjistroPerdorimin(
            int idRiparimit, int idPjeses, int sasia) {

        kontrolloRiparimin(idRiparimit);
        kontrolloSasine(sasia);

        synchronized (pjesaRepository) {

            PjesaRezerve pjesa = merrPjesen(idPjeses);

            if (perdorimiRepository.gjejSasineRezervuar(
                    idRiparimit, idPjeses) < sasia) {

                throw new IllegalStateException(
                    "Sasia e nevojshme nuk eshte rezervuar."
                );
            }

            if (pjesa.getSasiaNeStok() < sasia) {

                throw new IllegalStateException(
                    "Stoku fizik nuk eshte i mjaftueshem."
                );
            }

            PjesaERiparimit perdorimi =
                perdorimiRepository.ruajPerdorimin(
                    idRiparimit,
                    idPjeses,
                    sasia,
                    pjesa.getCmimi()
                );

            pjesaRepository.perditesoSasine(
                idPjeses,
                pjesa.getSasiaNeStok() - sasia
            );

            perdorimiRepository.hiqRezervimin(
                idRiparimit, idPjeses, sasia
            );

            return perdorimi;
        }
    }

    // Llogaritja e kostos se pjeseve te perdorura
    public BigDecimal merrKostonEPjeseve(int idRiparimit) {

        kontrolloRiparimin(idRiparimit);

        synchronized (pjesaRepository) {

            BigDecimal totali = BigDecimal.ZERO;

            for (PjesaERiparimit pjesa :
                    perdorimiRepository.gjejPjesetERiparimit(
                        idRiparimit)) {

                totali = totali.add(pjesa.llogaritKoston());
            }

            return totali;
        }
    }

    // Kontrollimi i gjendjes se stokut
    public String merrGjendjenEStokut(int idPjeses) {

        int sasia = sasiaDisponueshme(idPjeses);

        if (sasia == 0) {
            return "Pa stok";
        }

        if (sasia < STOKU_MINIMAL) {
            return "Sasi e ulet";
        }

        return "Ne stok";
    }

    // Anulimi i rezervimit
    public void anuloRezervimin(
            int idRiparimit, int idPjeses, int sasia) {

        kontrolloRiparimin(idRiparimit);
        kontrolloSasine(sasia);

        synchronized (pjesaRepository) {

            merrPjesen(idPjeses);

            perdorimiRepository.hiqRezervimin(
                idRiparimit, idPjeses, sasia
            );
        }
    }

    // Kerkimi i pjeses sipas ID-se
    private PjesaRezerve merrPjesen(int idPjeses) {

        return pjesaRepository.gjejPjesen(idPjeses)
            .orElseThrow(() -> new IllegalArgumentException(
                "Pjesa nuk ekziston."
            ));
    }

    // Validimi i sasise
    private void kontrolloSasine(int sasia) {

        if (sasia <= 0) {

            throw new IllegalArgumentException(
                "Sasia duhet te jete me e madhe se zero."
            );
        }
    }

    // Validimi i ekzistences se riparimit
    private void kontrolloRiparimin(int idRiparimit) {

        if (idRiparimit <= 0 ||
            !ekzistonRiparimi.test(idRiparimit)) {

            throw new IllegalArgumentException(
                "Riparimi nuk ekziston."
            );
        }
    }
}