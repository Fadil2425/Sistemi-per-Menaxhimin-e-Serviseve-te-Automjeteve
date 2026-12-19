
package com.servisautomjeteve.presentation.reservations;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import com.servisautomjeteve.business.reservations.Klienti;
import com.servisautomjeteve.business.reservations.Automjeti;
import com.servisautomjeteve.business.reservations.Termini;
import com.servisautomjeteve.business.reservations.ReservationService;

public class ReservationController {

    private final ReservationService reservationService;
    private final Scanner scanner;

    public ReservationController(
            ReservationService reservationService, Scanner scanner) {

        this.reservationService = reservationService;
        this.scanner = scanner;
    }

    public void shfaqMenu() {

        int zgjedhja;

        do {
            System.out.println("\n===== REZERVIMET DHE PRANIMI I AUTOMJETIT =====");
            System.out.println("1. Regjistro klient");
            System.out.println("2. Regjistro automjet");
            System.out.println("3. Cakto termin");
            System.out.println("4. Prano automjetin");
            System.out.println("5. Perfundo pranimin");
            System.out.println("6. Anulo termin");
            System.out.println("7. Shfaq te gjitha terminet");
            System.out.println("8. Shfaq automjetet");
            System.out.println("9. Shfaq klientet");
            System.out.println("0. Kthehu");
            System.out.print("Zgjedhja: ");

            try {
                zgjedhja = Integer.parseInt(scanner.nextLine());

                switch (zgjedhja) {

                    case 1:
                        regjistroKlientin();
                        break;

                    case 2:
                        regjistroAutomjetin();
                        break;

                    case 3:
                        caktoTermin();
                        break;

                    case 4:
                        pranoAutomjetin();
                        break;

                    case 5:
                        perfundoPranimin();
                        break;

                    case 6:
                        anuloTermin();
                        break;

                    case 7:
                        shfaqTerminet();
                        break;

                    case 8:
                        shfaqAutomjetet();
                        break;

                    case 9:
                        shfaqKlientet();
                        break;

                    case 0:
                        System.out.println("U larguat nga moduli.");
                        break;

                    default:
                        System.out.println("Zgjedhje e pavlefshme!");
                }

            } catch (NumberFormatException e) {
                zgjedhja = -1;
                System.out.println("Ju lutem shkruani nje numer!");

            } catch (DateTimeParseException e) {
                zgjedhja = -1;
                System.out.println(
                        "Formati i dates ose ores nuk eshte i sakte!");

            } catch (IllegalArgumentException | IllegalStateException e) {
                zgjedhja = -1;
                System.out.println("Gabim: " + e.getMessage());
            }

        } while (zgjedhja != 0);
    }

    // Regjistrimi i klientit
    private void regjistroKlientin() {

        System.out.println("\n--- Regjistrimi i klientit ---");

        System.out.print("ID e klientit: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Emri: ");
        String emri = scanner.nextLine();

        System.out.print("Mbiemri: ");
        String mbiemri = scanner.nextLine();

        System.out.print("Telefoni: ");
        String telefoni = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        Klienti klienti = new Klienti(
                id, emri, mbiemri, telefoni, email);

        reservationService.regjistroKlientin(klienti);

        System.out.println("Klienti u regjistrua me sukses!");
    }

    // Regjistrimi i automjetit
    private void regjistroAutomjetin() {

        System.out.println("\n--- Regjistrimi i automjetit ---");

        System.out.print("ID e automjetit: ");
        int idAutomjetit = Integer.parseInt(scanner.nextLine());

        System.out.print("ID e klientit: ");
        int idKlientit = Integer.parseInt(scanner.nextLine());

        System.out.print("Marka: ");
        String marka = scanner.nextLine();

        System.out.print("Modeli: ");
        String modeli = scanner.nextLine();

        System.out.print("Viti i prodhimit: ");
        int viti = Integer.parseInt(scanner.nextLine());

        System.out.print("Targa: ");
        String targa = scanner.nextLine();

        System.out.print("Kilometrat: ");
        int kilometrat = Integer.parseInt(scanner.nextLine());

        Automjeti automjeti = new Automjeti(
                idAutomjetit, idKlientit, marka,
                modeli, viti, targa, kilometrat);

        reservationService.regjistroAutomjetin(automjeti);

        System.out.println("Automjeti u regjistrua me sukses!");
    }

    // Caktimi i terminit
    private void caktoTermin() {

        System.out.println("\n--- Caktimi i terminit ---");

        System.out.print("ID e terminit: ");
        int idTerminit = Integer.parseInt(scanner.nextLine());

        System.out.print("ID e klientit: ");
        int idKlientit = Integer.parseInt(scanner.nextLine());

        System.out.print("ID e automjetit: ");
        int idAutomjetit = Integer.parseInt(scanner.nextLine());

        System.out.print("Data (YYYY-MM-DD): ");
        LocalDate data = LocalDate.parse(scanner.nextLine());

        System.out.print("Ora (HH:mm): ");
        LocalTime ora = LocalTime.parse(scanner.nextLine());

        System.out.print("Arsyeja e vizites: ");
        String arsyeja = scanner.nextLine();

        reservationService.caktoTermin(
                idTerminit, idKlientit, idAutomjetit,
                data, ora, arsyeja);

        System.out.println("Termini u caktua dhe u konfirmua me sukses!");
    }

    // Pranimi i automjetit
    private void pranoAutomjetin() {

        System.out.println("\n--- Pranimi i automjetit ---");

        System.out.print("ID e terminit: ");
        int id = Integer.parseInt(scanner.nextLine());

        reservationService.pranoAutomjetin(id);

        System.out.println("Automjeti u pranua ne servis!");
    }

    // Perfundimi i pranimit
    private void perfundoPranimin() {

        System.out.println("\n--- Perfundimi i pranimit ---");

        System.out.print("ID e terminit: ");
        int id = Integer.parseInt(scanner.nextLine());

        reservationService.perfundoPranimin(id);

        System.out.println("Pranimi u perfundua me sukses!");
    }

    // Anulimi i terminit
    private void anuloTermin() {

        System.out.println("\n--- Anulimi i terminit ---");

        System.out.print("ID e terminit: ");
        int id = Integer.parseInt(scanner.nextLine());

        reservationService.anuloTermin(id);

        System.out.println("Termini u anulua me sukses!");
    }

    // Shfaqja e termineve
    private void shfaqTerminet() {

        System.out.println("\n--- Lista e termineve ---");

        List<Termini> terminet =
                reservationService.merrTeGjithaTerminet();

        if (terminet.isEmpty()) {
            System.out.println("Nuk ka termine te regjistruara.");
            return;
        }

        for (Termini t : terminet) {

            System.out.println("------------------------------");
            System.out.println("ID e terminit: " + t.getIdTerminit());
            System.out.println("ID e klientit: " + t.getIdKlientit());
            System.out.println("ID e automjetit: " + t.getIdAutomjetit());
            System.out.println("Data: " + t.getData());
            System.out.println("Ora: " + t.getOra());
            System.out.println("Arsyeja: " + t.getArsyeja());
            System.out.println("Statusi: " + t.getStatusi());
        }
    }

    // Shfaqja e automjeteve
    private void shfaqAutomjetet() {

        System.out.println("\n--- Lista e automjeteve ---");

        List<Automjeti> automjetet =
                reservationService.merrTeGjitheAutomjetet();

        if (automjetet.isEmpty()) {
            System.out.println("Nuk ka automjete te regjistruara.");
            return;
        }

        for (Automjeti a : automjetet) {

            System.out.println("------------------------------");
            System.out.println("ID: " + a.getIdAutomjetit());
            System.out.println("ID e klientit: " + a.getIdKlientit());
            System.out.println("Marka: " + a.getMarka());
            System.out.println("Modeli: " + a.getModeli());
            System.out.println("Viti: " + a.getVitiProdhimit());
            System.out.println("Targa: " + a.getTarga());
            System.out.println("Kilometrat: " + a.getKilometrat());
        }
    }

    // Shfaqja e klienteve
    private void shfaqKlientet() {

        System.out.println("\n--- Lista e klienteve ---");

        List<Klienti> klientet =
                reservationService.merrTeGjitheKlientet();

        if (klientet.isEmpty()) {
            System.out.println("Nuk ka kliente te regjistruar.");
            return;
        }

        for (Klienti k : klientet) {

            System.out.println("------------------------------");
            System.out.println("ID: " + k.getIdKlientit());
            System.out.println("Emri: " + k.getEmri());
            System.out.println("Mbiemri: " + k.getMbiemri());
            System.out.println("Telefoni: " + k.getTelefoni());
            System.out.println("Email: " + k.getEmail());
        }
    }
}
