package rs.ac.bg.fon.evidencijatreninga.service;

import rs.ac.bg.fon.evidencijatreninga.dto.IzvestajEvaluacijaTrkacaDto;

/**
 * Interfejs koji definise poslovnu logiku za JSON izvestaj o evaluacijama
 * trkaca. Izvestaj se perzistira u JSON fajl na disku, odvojeno od baze
 * podataka, i moze se naknadno ucitati iz tog fajla.
 *
 * @author matavs03
 */
public interface IzvestajServis {

    /**
     * Pravi izvestaj o svim evaluacijama trkaca i upisuje ga u JSON fajl na disku.
     *
     * @param idTrkac id trkaca za kog se pravi izvestaj
     * @return napravljeni izvestaj
     * @throws org.springframework.web.server.ResponseStatusException ako trkac sa zadatim id-jem ne postoji (HTTP 404 NOT_FOUND),
     *         ili ako dodje do greske pri upisu u fajl (HTTP 500 INTERNAL_SERVER_ERROR)
     */
    IzvestajEvaluacijaTrkacaDto izveziIzvestaj(Long idTrkac);

    /**
     * Ucitava prethodno izvezeni izvestaj o evaluacijama trkaca iz JSON fajla na disku.
     *
     * @param idTrkac id trkaca ciji se izvestaj ucitava
     * @return ucitani izvestaj
     * @throws org.springframework.web.server.ResponseStatusException ako izvestaj za zadatog trkaca ne postoji (HTTP 404 NOT_FOUND),
     *         ili ako dodje do greske pri citanju fajla (HTTP 500 INTERNAL_SERVER_ERROR)
     */
    IzvestajEvaluacijaTrkacaDto ucitajIzvestaj(Long idTrkac);
}
