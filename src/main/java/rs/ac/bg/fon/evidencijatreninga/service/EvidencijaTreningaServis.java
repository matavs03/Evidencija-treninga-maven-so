package rs.ac.bg.fon.evidencijatreninga.service;

import java.util.List;

import rs.ac.bg.fon.evidencijatreninga.dto.KreirajEvidencijuZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.StavkaZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.EvidencijaTreninga;

public interface EvidencijaTreningaServis {

    EvidencijaTreninga kreirajEvidenciju(KreirajEvidencijuZahtev zahtev);

    List<EvidencijaTreninga> pretraziEvidencije(Long idTrener, Long idTrkac);

    EvidencijaTreninga vratiEvidenciju(Long id);

    EvidencijaTreninga dodajStavkuUEvidenciju(Long id, StavkaZahtev zahtev);

    void obrisiEvidenciju(Long id);
}
