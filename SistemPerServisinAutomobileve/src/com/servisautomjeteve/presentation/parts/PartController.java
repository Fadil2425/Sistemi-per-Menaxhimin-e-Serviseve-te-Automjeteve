package com.servisautomjeteve.presentation.parts;

import com.servisautomjeteve.business.parts.PartService;
import com.servisautomjeteve.business.parts.PjesaRezerve;
import com.servisautomjeteve.business.parts.PjesaERiparimit;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class PartController {

    private final PartService partService;
    private final Scanner scanner;

    public PartController(PartService partService, Scanner scanner) {

        this.partService = Objects.requireNonNull(partService);
        this.scanner = Objects.requireNonNull(scanner);
    }

    public void regjistroPjesen(
            int id, String emri, String pershkrimi,
            BigDecimal cmimi, int sasiaNeStok) {

        PjesaRezerve pjesa = new PjesaRezerve(
            id, emri, pershkrimi, cmimi, sasiaNeStok
        );

        partService.regjistroPjesen(pjesa);
    }

    public List<PjesaRezerve> shfaqPjeset() {
        return partService.shfaqPjeset();
    }

    public int kontrolloStokun(int idPjeses) {
        return partService.sasiaDisponueshme(idPjeses);
    }

    public void perditesoStokun(int idPjeses, int sasiaERe) {
        partService.perditesoStokun(idPjeses, sasiaERe);
    }

    public boolean kontrolloDisponueshmerine(
            int idPjeses, int sasia) {

        return partService.kontrolloDisponueshmerine(
            idPjeses, sasia
        );
    }

    public void rezervoPjese(
            int idRiparimit, int idPjeses, int sasia) {

        partService.rezervoPjese(
            idRiparimit, idPjeses, sasia
        );
    }

    public PjesaERiparimit regjistroPerdorimin(
            int idRiparimit, int idPjeses, int sasia) {

        return partService.regjistroPerdorimin(
            idRiparimit, idPjeses, sasia
        );
    }

    public void anuloRezervimin(
            int idRiparimit, int idPjeses, int sasia) {

        partService.anuloRezervimin(
            idRiparimit, idPjeses, sasia
        );
    }

    public String merrGjendjenEStokut(int idPjeses) {
        return partService.merrGjendjenEStokut(idPjeses);
    }

    public BigDecimal merrKostonEPjeseve(int idRiparimit) {
        return partService.merrKostonEPjeseve(idRiparimit);
    }

    public void shfaqMenu() {

        int zgjedhja;

        do {

            System.out.println("\n================================");
            System.out.println(" MENAXHIMI I PJESEVE REZERVE");
            System.out.println("================================");
            System.out.println("1. Regjistro pjese rezerve");
            System.out.println("2. Shfaq pjeset rezerve");
            System.out.println("3. Perditeso stokun");
            System.out.println("4. Kontrollo disponueshmerine");
            System.out.println("5. Rezervo pjese");
            System.out.println("6. Regjistro perdorimin");
            System.out.println("7. Shfaq koston e pjeseve");
            System.out.println("8. Anulo rezervimin");
            System.out.println("0. Kthehu ne menune kryesore");
            System.out.print("Zgjedhja juaj: ");

            try {

                zgjedhja = Integer.parseInt(scanner.nextLine());

                switch (zgjedhja) {

                    case 1:
                        regjistroNgaMenuja();
                        break;

                    case 2:
                        shfaqInventarin();
                        break;

                    case 3:
                        perditesoNgaMenuja();
                        break;

                    case 4:
                        kontrolloNgaMenuja();
                        break;

                    case 5:
                        rezervoNgaMenuja();
                        break;

                    case 6:
                        regjistroPerdoriminNgaMenuja();
                        break;

                    case 7:
                        shfaqKoston();
                        break;

                    case 8:
                        anuloNgaMenuja();
                        break;

                    case 0:
                        System.out.println(
                            "Kthimi ne menune kryesore."
                        );
                        break;

                    default:
                        System.out.println(
                            "Zgjedhje e pavlefshme!"
                        );
                }

            } catch (IllegalArgumentException |
                     IllegalStateException e) {

                zgjedhja = -1;

                System.out.println(
                    "Gabim: " + e.getMessage()
                );
            }

        } while (zgjedhja != 0);
    }

    private void regjistroNgaMenuja() {

        int id = lexoNumer("ID e pjeses: ");

        System.out.print("Emri i pjeses: ");
        String emri = scanner.nextLine();

        System.out.print("Pershkrimi: ");
        String pershkrimi = scanner.nextLine();

        System.out.print("Cmimi: ");
        BigDecimal cmimi = new BigDecimal(
            scanner.nextLine().trim().replace(',', '.')
        );

        int sasia = lexoNumer("Sasia ne stok: ");

        regjistroPjesen(id, emri, pershkrimi, cmimi, sasia);

        System.out.println("Pjesa u regjistrua me sukses!");
    }

    private void shfaqInventarin() {

        List<PjesaRezerve> pjeset = shfaqPjeset();

        if (pjeset.isEmpty()) {

            System.out.println("Nuk ka pjese te regjistruara.");
            return;
        }

        for (PjesaRezerve pjesa : pjeset) {

            System.out.println("\n--------------------------");
            System.out.println("ID: " + pjesa.getIdPjeses());
            System.out.println("Emri: " + pjesa.getEmri());
            System.out.println("Pershkrimi: " + pjesa.getPershkrimi());
            System.out.println("Cmimi: " + pjesa.getCmimi());
            System.out.println("Stoku fizik: " + pjesa.getSasiaNeStok());

            System.out.println(
                "Sasia e lire: " +
                kontrolloStokun(pjesa.getIdPjeses())
            );

            System.out.println(
                "Gjendja: " +
                merrGjendjenEStokut(pjesa.getIdPjeses())
            );
        }
    }

    private void perditesoNgaMenuja() {

        int id = lexoNumer("ID e pjeses: ");
        int sasia = lexoNumer("Sasia e re fizike: ");

        perditesoStokun(id, sasia);

        System.out.println("Stoku u perditesua me sukses!");
    }

    private void kontrolloNgaMenuja() {

        int id = lexoNumer("ID e pjeses: ");
        int sasia = lexoNumer("Sasia e kerkuar: ");

        if (kontrolloDisponueshmerine(id, sasia)) {

            System.out.println("Pjesa eshte ne dispozicion.");

        } else {

            System.out.println("Nuk ka sasi te mjaftueshme.");
        }
    }

    private void rezervoNgaMenuja() {

        int idRiparimit = lexoNumer("ID e riparimit: ");
        int idPjeses = lexoNumer("ID e pjeses: ");
        int sasia = lexoNumer("Sasia per rezervim: ");

        rezervoPjese(idRiparimit, idPjeses, sasia);

        System.out.println("Pjesa u rezervua me sukses!");
    }

    private void regjistroPerdoriminNgaMenuja() {

        int idRiparimit = lexoNumer("ID e riparimit: ");
        int idPjeses = lexoNumer("ID e pjeses: ");
        int sasia = lexoNumer("Sasia e perdorur: ");

        regjistroPerdorimin(idRiparimit, idPjeses, sasia);

        System.out.println(
            "Perdorimi u regjistrua me sukses!"
        );
    }

    private void shfaqKoston() {

        int idRiparimit = lexoNumer("ID e riparimit: ");

        System.out.println(
            "Kostoja totale e pjeseve: " +
            merrKostonEPjeseve(idRiparimit) + " EUR"
        );
    }

    private void anuloNgaMenuja() {

        int idRiparimit = lexoNumer("ID e riparimit: ");
        int idPjeses = lexoNumer("ID e pjeses: ");
        int sasia = lexoNumer("Sasia per anulim: ");

        anuloRezervimin(idRiparimit, idPjeses, sasia);

        System.out.println("Rezervimi u anulua me sukses!");
    }

    private int lexoNumer(String mesazhi) {

        System.out.print(mesazhi);

        return Integer.parseInt(scanner.nextLine().trim());
    }
}