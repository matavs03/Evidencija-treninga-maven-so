package rs.ac.bg.fon.evidencijatreninga.service;

import java.util.List;

import rs.ac.bg.fon.evidencijatreninga.dto.KreirajEvidencijuZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.StavkaZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.EvidencijaTreninga;

/**
 * Interfejs koji definise poslovnu logiku za rad sa evidencijama treninga.
 *
 * @author matavs03
 */
public interface EvidencijaTreningaServis {

    /**
     * Kreira novu evidenciju treninga, zajedno sa svim stavkama iz zahteva, i
     * odmah preracunava prosecnu ocenu.
     *
     * @param zahtev podaci za novu evidenciju, ukljucujuci listu stavki
     * @return sacuvana evidencija sa dodeljenim identifikatorom
     * @throws org.springframework.web.server.ResponseStatusException ako zahtev nema nijednu stavku (HTTP 400 BAD_REQUEST),
     *         ili ako trener, trkac ili neka od vrsta treninga iz stavki ne postoje (HTTP 404 NOT_FOUND)
     */
    EvidencijaTreninga kreirajEvidenciju(KreirajEvidencijuZahtev zahtev);

    /**
     * Pretrazuje evidencije, opciono filtrirane po treneru i/ili trkacu.
     *
     * @param idTrener id trenera za filtriranje, ili null ako se ne filtrira po treneru
     * @param idTrkac  id trkaca za filtriranje, ili null ako se ne filtrira po trkacu
     * @return lista evidencija koje odgovaraju zadatim filterima
     */
    List<EvidencijaTreninga> pretraziEvidencije(Long idTrener, Long idTrkac);

    /**
     * Vraca evidenciju sa zadatim identifikatorom.
     *
     * @param id id evidencije
     * @return evidencija sa zadatim identifikatorom
     * @throws org.springframework.web.server.ResponseStatusException ako evidencija sa zadatim id-jem ne postoji (HTTP 404 NOT_FOUND)
     */
    EvidencijaTreninga vratiEvidenciju(Long id);

    /**
     * Dodaje novu stavku postojecoj evidenciji i ponovo preracunava prosecnu ocenu.
     *
     * @param id     id evidencije kojoj se dodaje stavka
     * @param zahtev podaci za novu stavku
     * @return evidencija sa dodatom stavkom
     * @throws org.springframework.web.server.ResponseStatusException ako evidencija ili vrsta treninga sa zadatim id-jem ne postoji (HTTP 404 NOT_FOUND)
     */
    EvidencijaTreninga dodajStavkuUEvidenciju(Long id, StavkaZahtev zahtev);

    /**
     * Brise evidenciju sa zadatim identifikatorom.
     *
     * @param id id evidencije koja se brise
     * @throws org.springframework.web.server.ResponseStatusException ako evidencija sa zadatim id-jem ne postoji (HTTP 404 NOT_FOUND)
     */
    void obrisiEvidenciju(Long id);
}
