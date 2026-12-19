
package com.servisautomjeteve.presentation.repairs;

import java.util.List;
import java.util.Scanner;

import com.servisautomjeteve.business.repairs.Mekaniku;
import com.servisautomjeteve.business.repairs.Diagnostikimi;
import com.servisautomjeteve.business.repairs.Riparimi;
import com.servisautomjeteve.business.repairs.RepairService;
import com.servisautomjeteve.business.repairs.Exception1;

import com.servisautomjeteve.business.reservations.Termini;
import com.servisautomjeteve.business.reservations.ReservationService;

public class RepairController {

    private final RepairService repairService;
    private final Scanner scanner;

    public RepairController(RepairService repairService, Scanner scanner) {
        this.repairService = repairService;
        this.scanner = scanner;
    }

    public void shfaqMenu() {

        int zgjedhja;

        do {
            System.out.println("\n===== DIAGNOSTIKIMI DHE RIPARIMI =====");
            System.out.println("1. Regjistro mekanik");
            System.out.println("2. Krijo riparim");
            System.out.println("3. Regjistro diagnostikim");
            System.out.println("4. Nis riparimin");
            System.out.println("5. Perfundo riparimin");
            System.out.println("6. Shfaq te gjitha riparimet");
            System.out.println("7. Anulo riparimin");
            System.out.println("0. Kthehu");
            System.out.print("Zgjedhja: ");

            try {
                zgjedhja = Integer.parseInt(scanner.nextLine());

                switch (zgjedhja) {
                    case 1:
                        regjistroMekanikun();
                        break;
                    case 2:
                        krijoRiparim();
                        break;
                    case 3:
                        krijoDiagnostikim();
                        break;
                    case 4:
                        nisRiparimin();
                        break;
                    case 5:
                        perfundoRiparimin();
                        break;
                    case 6:
                        shfaqRiparimet();
                        break;
                    case 7:
                        anuloRiparimin();
                        break;
                    case 0:
                        System.out.println("U larguat nga moduli.");
                        break;
                    default:
                        System.out.println("Zgjedhje e pavlefshme!");
                }

            } catch (Exception1 e) {
                zgjedhja = -1;
                System.out.println("Ju lutem shkruani nje numer!");
            } catch (Exception e) {
                zgjedhja = -1;
                System.out.println("Gabim: " + e.getMessage());
            }

        } while (zgjedhja != 0);
    }

    private void regjistroMekanikun() {

        System.out.println("\n--- Regjistrimi i mekanikut ---");

        System.out.print("ID e mekanikut: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Emri: ");
        String emri = scanner.nextLine();

        System.out.print("Mbiemri: ");
        String mbiemri = scanner.nextLine();

        System.out.print("Specializimi: ");
        String specializimi = scanner.nextLine();

        System.out.print("Telefoni: ");
        String telefoni = scanner.nextLine();

        Mekaniku mekaniku = new Mekaniku(id, emri, mbiemri, specializimi, telefoni);

        repairService.regjistroMekanikun(mekaniku);

        System.out.println("Mekaniku u regjistrua me sukses!");
    }

    private void krijoRiparim() {

        System.out.println("\n--- Krijimi i riparimit ---");

        System.out.print("ID e riparimit: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Pershkrimi i punes: ");
        String pershkrimi = scanner.nextLine();

        Riparimi riparimi = new Riparimi(id, pershkrimi);

        System.out.print("Shkruaj ID e terminit: ");
        int idTermini = Integer.parseInt(scanner.nextLine());

        repairService.krijoRiparim(riparimi, idTermini);

        System.out.println("Riparimi u krijua me sukses!");
    }

    private void krijoDiagnostikim() {

        System.out.println("\n--- Regjistrimi i diagnostikimit ---");

        System.out.print("ID e diagnostikimit: ");
        int idDiag = Integer.parseInt(scanner.nextLine());

        System.out.print("ID e riparimit: ");
        int idRip = Integer.parseInt(scanner.nextLine());

        System.out.print("Pershkrimi i problemit: ");
        String problemi = scanner.nextLine();

        System.out.print("Rezultati i kontrollimit: ");
        String rezultati = scanner.nextLine();

        System.out.print("Rekomandimi: ");
        String rekomandimi = scanner.nextLine();

        Diagnostikimi diagnostikimi = new Diagnostikimi(idDiag, idRip, problemi, rezultati, rekomandimi);

        repairService.krijoDiagnostikim(diagnostikimi);

        System.out.println("Diagnostikimi u regjistrua me sukses!");
    }

    private void nisRiparimin() {

        System.out.println("\n--- Fillimi i riparimit ---");

        System.out.print("ID e riparimit: ");
        int idRip = Integer.parseInt(scanner.nextLine());

        System.out.print("ID e mekanikut: ");
        int idMek = Integer.parseInt(scanner.nextLine());

        repairService.nisRiparimin(idRip, idMek);

        System.out.println("Riparimi filloi me sukses!");
    }

    private void perfundoRiparimin() {

        System.out.println("\n--- Perfundimi i riparimit ---");

        System.out.print("ID e riparimit: ");
        int idRip = Integer.parseInt(scanner.nextLine());

        System.out.print("Kostoja e punes: ");
        double kosto = Double.parseDouble(scanner.nextLine());

        repairService.perfundoRiparimin(idRip, kosto);

        System.out.println("Riparimi u perfundua me sukses!");
    }

    private void shfaqRiparimet() {

        System.out.println("\n--- Lista e riparimeve ---");

        List<Riparimi> riparimet = repairService.merrTeGjithaRiparimet();

        if (riparimet.isEmpty()) {
            System.out.println("Nuk ka riparime te regjistruara.");
            return;
        }

        for (Riparimi r : riparimet) {
            System.out.println("-----------------------------");
            System.out.println("ID: " + r.getIdRiparimit());
            System.out.println("Pershkrimi: " + r.getPershkrimiPunes());
            System.out.println("Statusi: " + r.getStatusi());
            System.out.println("Kostoja: " + r.getKostoPunes());
        }
    }

    private void anuloRiparimin() {

        System.out.println("\n--- Anulimi i riparimit ---");

        System.out.print("ID e riparimit: ");
        int idRip = Integer.parseInt(scanner.nextLine());

        repairService.anuloRiparimin(idRip);

        System.out.println("Riparimi u anulua me sukses!");
    }
}
