package com.servisautomjeteve.tests;

import com.servisautomjeteve.business.parts.PartService;
import com.servisautomjeteve.business.parts.PjesaRezerve;
import com.servisautomjeteve.data.parts.PjesaRepository;
import com.servisautomjeteve.data.parts.PjesaERiparimitRepository;

import java.math.BigDecimal;

public class PartServiceTest {

    public static void main(String[] args) {

        PjesaRepository pjesaRepository =
            new PjesaRepository();

        PjesaERiparimitRepository perdorimiRepository =
            new PjesaERiparimitRepository();

        PartService service = new PartService(
            pjesaRepository,
            perdorimiRepository,
            id -> id == 10 || id == 20
        );

        // Testi 1 - Regjistrimi i pjeses

        service.regjistroPjesen(
            new PjesaRezerve(
                1,
                "Filter vaji",
                "Filter standard",
                new BigDecimal("12.50"),
                10
            )
        );

        kontrollo(
            service.shfaqPjeset().size() == 1,
            "Regjistrimi i pjeses"
        );

        // Testi 2 - Kontrollimi i stokut

        kontrollo(
            service.kontrolloStokun(1) == 10,
            "Kontrollimi i stokut"
        );

        // Testi 3 - Disponueshmeria

        kontrollo(
            service.kontrolloDisponueshmerine(1, 5),
            "Kontrollimi i disponueshmerise"
        );

        // Testi 4 - Stoku i pamjaftueshem

        kontrollo(
            !service.kontrolloDisponueshmerine(1, 15),
            "Refuzimi i sasise se pamjaftueshme"
        );

        // Testi 5 - Rezervimi

        service.rezervoPjese(10, 1, 6);

        kontrollo(
            service.sasiaDisponueshme(1) == 4,
            "Rezervimi i pjeseve"
        );

        // Testi 6 - Rezervimi nuk ndryshon stokun fizik

        kontrollo(
            service.kontrolloStokun(1) == 10,
            "Ruajtja e stokut fizik pas rezervimit"
        );

        // Testi 7 - Parandalimi i mbirezervimit

        pritGabim(
            () -> service.rezervoPjese(20, 1, 5),
            IllegalStateException.class,
            "Parandalimi i mbirezervimit"
        );

        // Testi 8 - Perdorimi i pjeseve

        service.regjistroPerdorimin(10, 1, 4);

        kontrollo(
            service.kontrolloStokun(1) == 6,
            "Regjistrimi i perdorimit"
        );

        // Testi 9 - Parandalimi i zbritjes se dyfishte

        kontrollo(
            service.sasiaDisponueshme(1) == 4,
            "Parandalimi i zbritjes se dyfishte"
        );

        // Testi 10 - Llogaritja e kostos

        kontrollo(
            service.merrKostonEPjeseve(10)
                .compareTo(new BigDecimal("50.00")) == 0,
            "Llogaritja e kostos se pjeseve"
        );

        // Testi 11 - Anulimi i rezervimit

        service.anuloRezervimin(10, 1, 2);

        kontrollo(
            service.sasiaDisponueshme(1) == 6,
            "Anulimi i rezervimit"
        );

        // Testi 12 - Parandalimi i stokut negativ

        pritGabim(
            () -> service.perditesoStokun(1, -5),
            IllegalArgumentException.class,
            "Parandalimi i stokut negativ"
        );

        // Testi 13 - Validimi i riparimit

        pritGabim(
            () -> service.rezervoPjese(999, 1, 1),
            IllegalArgumentException.class,
            "Refuzimi i riparimit qe nuk ekziston"
        );

        // Testi 14 - Perdorimi pa rezervim

        pritGabim(
            () -> service.regjistroPerdorimin(20, 1, 1),
            IllegalStateException.class,
            "Refuzimi i perdorimit pa rezervim"
        );

        // Testi 15 - Gjendja e stokut

        kontrollo(
            service.merrGjendjenEStokut(1).equals("Ne stok"),
            "Kontrollimi i gjendjes se stokut"
        );

        System.out.println("\n================================");
        System.out.println("TE GJITHA 15 TESTET KALUAN ME SUKSES!");
        System.out.println("================================");
    }

    private static void kontrollo(
            boolean kushti, String emriTestit) {

        if (!kushti) {

            throw new AssertionError(
                "Testi deshtoi: " + emriTestit
            );
        }

        System.out.println("[PASS] " + emriTestit);
    }

    private static void pritGabim(
            Runnable veprimi,
            Class<? extends RuntimeException> tipi,
            String emriTestit) {

        try {

            veprimi.run();

        } catch (RuntimeException e) {

            kontrollo(tipi.isInstance(e), emriTestit);
            return;
        }

        throw new AssertionError(
            "Testi deshtoi: " + emriTestit
        );
    }
}