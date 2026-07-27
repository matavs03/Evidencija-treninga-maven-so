package rs.ac.bg.fon.evidencijatreninga.service;

import java.util.List;

import rs.ac.bg.fon.evidencijatreninga.dto.DodajEvaluacijuZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.IzmeniTrkacaZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajTrkacaZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.Trkac;

/**
 * Interfejs koji definise poslovnu logiku za rad sa trkacima - kreiranje,
 * izmenu podataka i dodavanje evaluacija.
 *
 * @author matavs03
 */
public interface TrkacServis {

    /**
     * Kreira novog trkaca.
     *
     * @param zahtev podaci za novog trkaca
     * @return sacuvan trkac sa dodeljenim identifikatorom
     * @throws org.springframework.web.server.ResponseStatusException ako nivo forme sa zadatim id-jem ne postoji (HTTP 404 NOT_FOUND)
     */
    Trkac kreirajTrkaca(KreirajTrkacaZahtev zahtev);

    /**
     * @return lista svih trkaca
     */
    List<Trkac> pretraziTrkace();

    /**
     * Menja podatke postojeceg trkaca.
     *
     * @param idTrkac id trkaca koji se menja
     * @param zahtev  izmenjeni podaci
     * @return izmenjeni trkac
     * @throws org.springframework.web.server.ResponseStatusException ako trkac ili nivo forme sa zadatim id-jem ne postoji (HTTP 404 NOT_FOUND)
     */
    Trkac izmeniTrkaca(Long idTrkac, IzmeniTrkacaZahtev zahtev);

    /**
     * Dodaje evaluaciju postojecem trkacu.
     *
     * @param idTrkac id trkaca kome se dodaje evaluacija
     * @param zahtev  podaci za novu evaluaciju
     * @return trkac sa dodatom evaluacijom
     * @throws org.springframework.web.server.ResponseStatusException ako trkac sa zadatim id-jem ne postoji (HTTP 404 NOT_FOUND)
     */
    Trkac dodajEvaluacijuTrkacu(Long idTrkac, DodajEvaluacijuZahtev zahtev);
}
