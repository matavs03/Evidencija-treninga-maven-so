package rs.ac.bg.fon.evidencijatreninga.service;

import java.util.List;

import rs.ac.bg.fon.evidencijatreninga.dto.DodajSertifikatZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajTrenerZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.PrijavaZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.Trener;

/**
 * Interfejs koji definise poslovnu logiku za rad sa trenerima - prijavu,
 * kreiranje naloga i dodavanje sertifikata.
 *
 * @author matavs03
 */
public interface TrenerServis {

    /**
     * Prijavljuje trenera na osnovu korisnickog imena i lozinke.
     *
     * @param zahtev korisnicko ime i lozinka
     * @return trener ciji su podaci za prijavu ispravni
     * @throws org.springframework.web.server.ResponseStatusException ako korisnicko ime ne postoji ili je lozinka pogresna (HTTP 401 UNAUTHORIZED)
     */
    Trener prijava(PrijavaZahtev zahtev);

    /**
     * Kreira novi nalog trenera.
     *
     * @param zahtev podaci za novog trenera
     * @return sacuvan trener sa dodeljenim identifikatorom
     * @throws org.springframework.web.server.ResponseStatusException ako je korisnicko ime vec zauzeto (HTTP 400 BAD_REQUEST)
     */
    Trener kreirajTrenera(KreirajTrenerZahtev zahtev);

    /**
     * @return lista svih trenera
     */
    List<Trener> pretraziTrenere();

    /**
     * Dodaje sertifikat postojecem treneru.
     *
     * @param idTrener id trenera kome se dodaje sertifikat
     * @param zahtev   id sertifikata i datum izdavanja
     * @return trener sa dodatim sertifikatom
     * @throws org.springframework.web.server.ResponseStatusException ako trener ili sertifikat sa zadatim id-jem ne postoji (HTTP 404 NOT_FOUND)
     */
    Trener dodajSertifikatTreneru(Long idTrener, DodajSertifikatZahtev zahtev);
}
