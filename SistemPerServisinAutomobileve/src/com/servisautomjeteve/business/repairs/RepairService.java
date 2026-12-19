
package com.servisautomjeteve.business.repairs;

import java.util.List;

import com.servisautomjeteve.data.repairs.MekanikuRepository;
import com.servisautomjeteve.data.repairs.DiagnostikimiRepository;
import com.servisautomjeteve.data.repairs.RiparimiRepository;
import com.servisautomjeteve.business.repairs.Exception1;

public class RepairService {

    private final MekanikuRepository mekanikuRepository;
    private final DiagnostikimiRepository diagnostikimiRepository;
    private final RiparimiRepository riparimiRepository;

    public RepairService(MekanikuRepository mekanikuRepository,DiagnostikimiRepository diagnostikimiRepository,RiparimiRepository riparimiRepository) {

        this.mekanikuRepository = mekanikuRepository;
        this.diagnostikimiRepository = diagnostikimiRepository;
        this.riparimiRepository = riparimiRepository;
    }

    public void regjistroMekanikun(Mekaniku mekaniku) {
        if (mekaniku == null) {
            throw new Exception1("Mekaniku nuk eshte valid.");
        }

        mekanikuRepository.ruaj(mekaniku);
    }

    public void krijoRiparim(Riparimi riparimi) {
        if (riparimi == null) {
            throw new Exception1("Riparimi nuk eshte valid.");
        }

        riparimiRepository.ruaj(riparimi);
    }

    public void krijoDiagnostikim(Diagnostikimi diagnostikimi) {

        if (diagnostikimi == null) {
            throw new Exception1("Diagnostikimi nuk eshte valid.");
        }

        Riparimi riparimi = riparimiRepository.gjejNgaId(diagnostikimi.getIdRiparimit());

        if (riparimi == null) {
            throw new Exception1("Riparimi nuk ekziston.");
        }

        if (riparimi.getStatusi() != StatusRiparimi.NE_PRITJE) {
            
            throw new Exception1("Diagnostikimi nuk mund te regjistrohet ne kete faze.");
        }

        if (diagnostikimiRepository.gjejNgaId(diagnostikimi.getIdDiagnostikimit()) != null) {

            throw new Exception1("Diagnostikimi ekziston!");
        }

        diagnostikimiRepository.ruaj(diagnostikimi);

        riparimi.vendosDiagnostikimin(diagnostikimi.getIdDiagnostikimit());
    }

    public void nisRiparimin(int idRiparimit, int idMekanikut) {

        Riparimi riparimi =riparimiRepository.gjejNgaId(idRiparimit);

        if (riparimi == null) {
            throw new Exception1("Riparimi nuk ekziston.");
        }

        Mekaniku mekaniku = mekanikuRepository.gjejNgaId(idMekanikut);

        if (mekaniku == null) {
            throw new Exception1("Mekaniku nuk ekziston.");
        }

        Diagnostikimi diagnostikimi = diagnostikimiRepository.gjejNgaId(riparimi.getIdDiagnostikimit());

        if (diagnostikimi == null) {
            throw new Exception1("Duhet te regjistrohet diagnostikimi fillimisht.");
        }

        riparimi.nisRiparimin(idMekanikut);
    }

    public void perfundoRiparimin(
            int idRiparimit, double kostoPunes) {

        Riparimi riparimi = riparimiRepository.gjejNgaId(idRiparimit);

        if (riparimi == null) {
            throw new Exception1("Riparimi nuk ekziston.");
        }

        riparimi.perfundoRiparimin(kostoPunes);
    }

    public void anuloRiparimin(int idRiparimit) {

        Riparimi riparimi = riparimiRepository.gjejNgaId(idRiparimit);

        if (riparimi == null) {
            throw new Exception1("Riparimi nuk ekziston.");
        }

        riparimi.anuloRiparimin();
    }

    public Riparimi merrRiparimin(int idRiparimit) {

        Riparimi riparimi = riparimiRepository.gjejNgaId(idRiparimit);

        if (riparimi == null) {
            throw new Exception1("Riparimi nuk ekziston.");
        }

        return riparimi;
    }

    public List<Riparimi> merrTeGjithaRiparimet() {
        return riparimiRepository.merrTeGjitha();
    }

    public Riparimi merrPermbledhjenRiparimit(int idRiparimit) {

        Riparimi riparimi = merrRiparimin(idRiparimit);

        if (riparimi.getStatusi() != StatusRiparimi.I_PERFUNDUAR) {
            throw new Exception1("Riparimi ende nuk eshte perfunduar.");
        }

        return riparimi;
    }
}
