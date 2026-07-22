package rs.ac.bg.fon.evidencijatreninga.service;

import java.util.List;

import rs.ac.bg.fon.evidencijatreninga.dto.DodajSertifikatZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajTrenerZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.PrijavaZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.Trener;

public interface TrenerServis {

    Trener prijava(PrijavaZahtev zahtev);

    Trener kreirajTrenera(KreirajTrenerZahtev zahtev);

    List<Trener> pretraziTrenere();

    Trener dodajSertifikatTreneru(Long idTrener, DodajSertifikatZahtev zahtev);
}
