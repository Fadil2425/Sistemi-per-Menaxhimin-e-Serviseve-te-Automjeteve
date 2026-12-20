package com.servisautomjeteve.business.billing;

import com.servisautomjeteve.business.billing.Fatura;
import com.servisautomjeteve.business.billing.Pagesa;
import com.servisautomjeteve.business.billing.StatusiFatures;
import com.servisautomjeteve.business.billing.MenyraPageses;
import com.servisautomjeteve.data.billing.FaturaRepository;
import com.servisautomjeteve.data.billing.PagesaRepository;

import com.servisautomjeteve.business.parts.PartService;
import com.servisautomjeteve.business.repairs.RepairService;
import com.servisautomjeteve.business.repairs.Riparimi;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class BillingService {

    private final FaturaRepository faturaRepository;
    private final PagesaRepository pagesaRepository;

    private final RepairService repairService;
    private final PartService partService;

    private final List<PaymentStrategy> paymentStrategies =
            Arrays.asList(
                    new CashPaymentStrategy(),
                    new BankTransferPaymentStrategy()
            );

        public BillingService(
                FaturaRepository faturaRepository,
                PagesaRepository pagesaRepository,
                RepairService repairService,
                PartService partService) {

        this.faturaRepository = faturaRepository;
        this.pagesaRepository = pagesaRepository;
        this.repairService = repairService;
        this.partService = partService;
        }

    public BigDecimal llogaritTotalin(
            BigDecimal kostoPunes,
            BigDecimal kostoPjeseve) {

        if (kostoPunes == null || kostoPjeseve == null
                || kostoPunes.compareTo(BigDecimal.ZERO) < 0
                || kostoPjeseve.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Kostot nuk mund te jene negative ose null.");
        }

        return kostoPunes.add(kostoPjeseve);
    }

    public Fatura krijoFature(int idFatures, int idRiparimit) {

    if (idFatures <= 0 || faturaRepository.existsById(idFatures)) {
        throw new IllegalArgumentException(
                "ID e fatures eshte e pavlefshme ose ekziston.");
    }

    boolean ekzistonFature = faturaRepository.findAll()
            .stream()
            .anyMatch(f -> f.getIdRiparimit() == idRiparimit);

    if (ekzistonFature) {
        throw new IllegalArgumentException(
                "Ky riparim e ka tashme nje fature.");
    }

    try {
        Riparimi riparimi =
                repairService.merrPermbledhjenRiparimit(idRiparimit);

        BigDecimal kostoPunes =
                BigDecimal.valueOf(riparimi.getKostoPunes());

        BigDecimal kostoPjeseve =
                partService.merrKostonEPjeseve(idRiparimit);

        BigDecimal totali =
                llogaritTotalin(kostoPunes, kostoPjeseve);

        Fatura fatura =
                new Fatura(idFatures, idRiparimit, totali);

        fatura.ndryshoStatusin(StatusiFatures.E_PAPAGUAR);

        faturaRepository.save(fatura);

        return fatura;

    } catch (Exception e) {
        throw new IllegalArgumentException(
                "Nuk mund te krijohet fatura. Kontrollo statusin e riparimit.",
                e);
    }
}

    public String regjistroPagesen(
            int idPageses,
            int idFatures,
            BigDecimal shuma,
            MenyraPageses menyra) {

        Fatura fatura = faturaRepository.findById(idFatures)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Fatura nuk u gjet."));

        if (pagesaRepository.existsById(idPageses)) {
            throw new IllegalArgumentException(
                    "Pagesa me kete ID ekziston.");
        }

        if (shuma == null || shuma.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Shuma duhet te jete pozitive.");
        }

        BigDecimal paguar = pagesaRepository
                .findByFaturaId(idFatures)
                .stream()
                .map(Pagesa::getShuma)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal mbetur = fatura.getTotali().subtract(paguar);

        if (shuma.compareTo(mbetur) > 0) {
            throw new IllegalArgumentException(
                    "Pagesa tejkalon shumen e mbetur.");
        }

        PaymentStrategy strategy = paymentStrategies.stream()
                .filter(s -> s.getMenyraPageses() == menyra)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Menyra e pageses nuk mbeshtetet."));

        String rezultati = strategy.processPayment(shuma);

        Pagesa pagesa = new Pagesa(
                idPageses, idFatures, shuma, menyra);

        pagesaRepository.save(pagesa);
        kontrolloStatusin(idFatures);

        return rezultati;
    }

    public StatusiFatures kontrolloStatusin(int idFatures) {

        Fatura fatura = faturaRepository.findById(idFatures)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Fatura nuk u gjet."));

        BigDecimal paguar = pagesaRepository
                .findByFaturaId(idFatures)
                .stream()
                .map(Pagesa::getShuma)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (paguar.compareTo(BigDecimal.ZERO) == 0) {
            fatura.ndryshoStatusin(StatusiFatures.E_PAPAGUAR);
        } else if (paguar.compareTo(fatura.getTotali()) >= 0) {
            fatura.ndryshoStatusin(StatusiFatures.E_PAGUAR);
        } else {
            fatura.ndryshoStatusin(
                    StatusiFatures.PJESERISHT_E_PAGUAR);
        }

        faturaRepository.save(fatura);

        return fatura.getStatusi();
    }
}