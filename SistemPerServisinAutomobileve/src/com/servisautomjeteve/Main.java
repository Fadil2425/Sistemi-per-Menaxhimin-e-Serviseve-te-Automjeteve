package com.servisautomjeteve;

import java.util.Scanner;

import com.servisautomjeteve.data.reservations.KlientiRepository;
import com.servisautomjeteve.data.reservations.AutomjetiRepository;
import com.servisautomjeteve.data.reservations.TerminiRepository;
import com.servisautomjeteve.business.reservations.ReservationService;
import com.servisautomjeteve.presentation.reservations.ReservationController;

import com.servisautomjeteve.data.repairs.MekanikuRepository;
import com.servisautomjeteve.data.repairs.DiagnostikimiRepository;
import com.servisautomjeteve.data.repairs.RiparimiRepository;
import com.servisautomjeteve.business.repairs.RepairService;
import com.servisautomjeteve.presentation.repairs.RepairController;

import com.servisautomjeteve.data.parts.PjesaRepository;
import com.servisautomjeteve.data.parts.PjesaERiparimitRepository;
import com.servisautomjeteve.business.parts.PartService;
import com.servisautomjeteve.presentation.parts.PartController;

import com.servisautomjeteve.data.billing.FaturaRepository;
import com.servisautomjeteve.data.billing.PagesaRepository;
import com.servisautomjeteve.business.billing.BillingService;
import com.servisautomjeteve.presentation.billing.BillingController;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // MODULI 1 - RESERVATIONS

        KlientiRepository klientiRepository = new KlientiRepository();

        AutomjetiRepository automjetiRepository = new AutomjetiRepository();

        TerminiRepository terminiRepository = new TerminiRepository();

        ReservationService reservationService = new ReservationService(klientiRepository,automjetiRepository,terminiRepository);

        ReservationController reservationController = new ReservationController(reservationService, scanner);

        // MODULI 2 - REPAIRS

        MekanikuRepository mekanikuRepository = new MekanikuRepository();

        DiagnostikimiRepository diagnostikimiRepository = new DiagnostikimiRepository();

        RiparimiRepository riparimiRepository = new RiparimiRepository();

        RepairService repairService = new RepairService(mekanikuRepository,diagnostikimiRepository,riparimiRepository,reservationService);

        RepairController repairController =
            new RepairController(repairService, scanner);

        // MODULI 3 - SPARE PARTS

        PjesaRepository pjesaRepository =
            new PjesaRepository();

        PjesaERiparimitRepository pjesaERiparimitRepository =
            new PjesaERiparimitRepository();

        PartService partService = new PartService(
            pjesaRepository,
            pjesaERiparimitRepository,
            id -> riparimiRepository.gjejNgaId(id) != null
        );

        PartController partController =
            new PartController(partService, scanner);

        // MODULI 4 - BILLING

        FaturaRepository faturaRepository = new FaturaRepository();
        PagesaRepository pagesaRepository = new PagesaRepository();

        BillingService billingService = new BillingService(
                faturaRepository,
                pagesaRepository,
                repairService,
                partService
        );

        BillingController billingController =
        new BillingController(billingService, scanner);

        int zgjedhja;

        do {

            System.out.println("\n================================");
            System.out.println(" SISTEMI PER SERVISIN E AUTOMJETEVE");
            System.out.println("================================");
            System.out.println("1. Rezervimet dhe pranimi i automjetit");
            System.out.println("2. Diagnostikimi dhe riparimi");
            System.out.println("3. Menaxhimi i pjeseve rezerve");
            System.out.println("4. Faturimi dhe Pagesat");
            System.out.println("0. Dil nga programi");
            System.out.print("Zgjedhja juaj: ");

            try {

                zgjedhja = Integer.parseInt(scanner.nextLine());

                switch (zgjedhja) {

                    case 1:
                        reservationController.shfaqMenu();
                        break;

                    case 2:
                        repairController.shfaqMenu();
                        break;

                    case 3:
                        partController.shfaqMenu();
                        break;

                    case 4:
                        billingController.shfaqMenu();
                        break;

                    case 0:
                        System.out.println("Programi u mbyll.");
                        break;

                    default:
                        System.out.println("Zgjedhje e pavlefshme!");
                }

            } catch (NumberFormatException e) {

                zgjedhja = -1;

                System.out.println("Ju lutem shkruani nje numer!");
            }

        } while (zgjedhja != 0);

        scanner.close();
    }
}