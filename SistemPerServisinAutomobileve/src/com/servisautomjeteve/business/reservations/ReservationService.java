
package com.servisautomjeteve.business.reservations;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.servisautomjeteve.data.reservations.KlientiRepository;
import com.servisautomjeteve.data.reservations.AutomjetiRepository;
import com.servisautomjeteve.data.reservations.TerminiRepository;

public class ReservationService {

    private final KlientiRepository klientiRepository;
    private final AutomjetiRepository automjetiRepository;
    private final TerminiRepository terminiRepository;

    public ReservationService(
            KlientiRepository klientiRepository,
            AutomjetiRepository automjetiRepository,
            TerminiRepository terminiRepository) {

        this.klientiRepository = klientiRepository;
        this.automjetiRepository = automjetiRepository;
        this.terminiRepository = terminiRepository;
    }

    // Regjistrimi i klientit
    public void regjistroKlientin(Klienti klienti) {

        if (klienti == null) {
            throw new IllegalArgumentException("Klienti nuk eshte valid.");
        }

        klientiRepository.ruaj(klienti);
    }

    // Regjistrimi i automjetit
    public void regjistroAutomjetin(Automjeti automjeti) {

        if (automjeti == null) {
            throw new IllegalArgumentException("Automjeti nuk eshte valid.");
        }

        Klienti klienti =
                klientiRepository.gjejNgaId(automjeti.getIdKlientit());

        if (klienti == null) {
            throw new IllegalArgumentException("Klienti nuk ekziston.");
        }

        automjetiRepository.ruaj(automjeti);
    }

    // Caktimi i terminit
    public void caktoTermin(
            int idTerminit,
            int idKlientit,
            int idAutomjetit,
            LocalDate data,
            LocalTime ora,
            String arsyeja) {

        Klienti klienti = klientiRepository.gjejNgaId(idKlientit);

        if (klienti == null) {
            throw new IllegalArgumentException("Klienti nuk ekziston.");
        }

        Automjeti automjeti =
                automjetiRepository.gjejNgaId(idAutomjetit);

        if (automjeti == null) {
            throw new IllegalArgumentException("Automjeti nuk ekziston.");
        }

        if (automjeti.getIdKlientit() != idKlientit) {
            throw new IllegalArgumentException(
                    "Automjeti nuk i perket ketij klienti.");
        }

        if (data.isBefore(LocalDate.now())
                || (data.equals(LocalDate.now())
                && ora.isBefore(LocalTime.now()))) {
            throw new IllegalArgumentException(
                    "Data dhe ora e terminit duhet te jene ne te ardhmen.");
        }

        if (terminiRepository.kaTerminNeOrar(data, ora)) {
            throw new IllegalArgumentException(
                    "Ky orar eshte i rezervuar. Zgjidhni nje orar tjeter.");
        }

        Termini termini = new Termini(
                idTerminit, idKlientit, idAutomjetit,
                data, ora, arsyeja);

        termini.konfirmo();

        terminiRepository.ruaj(termini);
    }

    // Pranimi i automjetit
    public void pranoAutomjetin(int idTerminit) {

        Termini termini = terminiRepository.gjejNgaId(idTerminit);

        if (termini == null) {
            throw new IllegalArgumentException("Termini nuk ekziston.");
        }

        termini.pranoAutomjetin();
    }

    // Perfundimi i pranimit
    public void perfundoPranimin(int idTerminit) {

        Termini termini = terminiRepository.gjejNgaId(idTerminit);

        if (termini == null) {
            throw new IllegalArgumentException("Termini nuk ekziston.");
        }

        termini.perfundoPranimin();
    }

    // Anulimi i terminit
    public void anuloTermin(int idTerminit) {

        Termini termini = terminiRepository.gjejNgaId(idTerminit);

        if (termini == null) {
            throw new IllegalArgumentException("Termini nuk ekziston.");
        }

        termini.anulo();
    }

    // Marrja e detajeve te pranimit per modulin e riparimeve
    public Termini merrDetajetEPranimit(int idTerminit) {

        Termini termini = terminiRepository.gjejNgaId(idTerminit);

        if (termini == null) {
            throw new IllegalArgumentException("Termini nuk ekziston.");
        }

        if (termini.getStatusi() != StatusTermini.I_PRANUAR
                && termini.getStatusi() != StatusTermini.I_PERFUNDUAR) {
            throw new IllegalStateException(
                    "Automjeti nuk eshte pranuar ne servis.");
        }

        return termini;
    }

    // Lista e klienteve
    public List<Klienti> merrTeGjitheKlientet() {
        return klientiRepository.merrTeGjithe();
    }

    // Lista e automjeteve
    public List<Automjeti> merrTeGjitheAutomjetet() {
        return automjetiRepository.merrTeGjithe();
    }

    // Lista e termineve
    public List<Termini> merrTeGjithaTerminet() {
        return terminiRepository.merrTeGjithe();
    }
}
