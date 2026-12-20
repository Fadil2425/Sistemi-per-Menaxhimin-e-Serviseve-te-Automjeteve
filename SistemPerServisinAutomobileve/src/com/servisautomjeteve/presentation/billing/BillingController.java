package com.servisautomjeteve.presentation.billing;

import java.util.Scanner;

import com.servisautomjeteve.business.billing.Fatura;
import com.servisautomjeteve.business.billing.MenyraPageses;
import com.servisautomjeteve.business.billing.StatusiFatures;
import com.servisautomjeteve.business.billing.BillingService;

import java.math.BigDecimal;

public class BillingController {

    private final BillingService billingService;
    private final Scanner scanner;

    public BillingController(BillingService billingService, Scanner scanner) {
        this.billingService = billingService;
        this.scanner = scanner;
    }

    public Fatura krijoFature(int idFatures, int idRiparimit) {
    return billingService.krijoFature(idFatures, idRiparimit);
}

    public String regjistroPagesen(
            int idPageses,
            int idFatures,
            BigDecimal shuma,
            MenyraPageses menyra) {

        return billingService.regjistroPagesen(
                idPageses, idFatures, shuma, menyra);
    }

    public StatusiFatures kontrolloStatusin(int idFatures) {
        return billingService.kontrolloStatusin(idFatures);
    }

    public BigDecimal llogaritTotalin(
            BigDecimal kostoPunes,
            BigDecimal kostoPjeseve) {

        return billingService.llogaritTotalin(
                kostoPunes, kostoPjeseve);
    }

    public void shfaqMenu() {

    int zgjedhja;

    do {
        System.out.println("\n--- MODULI I FATURIMIT DHE PAGESAVE ---");
        System.out.println("1. Krijo fature");
        System.out.println("2. Regjistro pagese");
        System.out.println("3. Kontrollo statusin e fatures");
        System.out.println("0. Kthehu ne menune kryesore");
        System.out.print("Zgjedhja: ");

        try {
            zgjedhja = Integer.parseInt(scanner.nextLine());

            switch (zgjedhja) {

                case 1:
                    System.out.print("ID e fatures: ");
                    int idFatures = Integer.parseInt(scanner.nextLine());

                    System.out.print("ID e riparimit: ");
                    int idRiparimit = Integer.parseInt(scanner.nextLine());

                    System.out.println(
                            krijoFature(idFatures, idRiparimit));
                    break;

                case 2:
                    System.out.print("ID e pageses: ");
                    int idPageses = Integer.parseInt(scanner.nextLine());

                    System.out.print("ID e fatures: ");
                    int idFaturePageses = Integer.parseInt(scanner.nextLine());

                    System.out.print("Shuma: ");
                    BigDecimal shuma = new BigDecimal(scanner.nextLine());

                    System.out.println("1. Para te gatshme");
                    System.out.println("2. Transfer bankar");
                    System.out.print("Zgjedh menyren e pageses: ");

                    int menyra = Integer.parseInt(scanner.nextLine());

                    MenyraPageses metoda;

                    if (menyra == 1) {
                        metoda = MenyraPageses.PARA_TE_GATSHME;
                    } else if (menyra == 2) {
                        metoda = MenyraPageses.TRANSFER_BANKAR;
                    } else {
                        throw new IllegalArgumentException(
                                "Menyra e pageses nuk eshte valide.");
                    }

                    System.out.println(regjistroPagesen(
                            idPageses, idFaturePageses, shuma, metoda));
                    break;

                case 3:
                    System.out.print("ID e fatures: ");
                    int idKontrollit = Integer.parseInt(scanner.nextLine());

                    System.out.println("Statusi: "
                            + kontrolloStatusin(idKontrollit));
                    break;

                case 0:
                    System.out.println("Duke u kthyer ne menune kryesore...");
                    break;

                default:
                    System.out.println("Zgjedhje jo valide.");
            }

        } catch (Exception e) {
            System.out.println("Gabim: " + e.getMessage());
            zgjedhja = -1;
        }

    } while (zgjedhja != 0);
}
}