package rs.ac.bg.fon.evidencijatreninga.service;

import java.util.List;

import rs.ac.bg.fon.evidencijatreninga.dto.DodajEvaluacijuZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.IzmeniTrkacaZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajTrkacaZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.Trkac;

public interface TrkacServis {

    Trkac kreirajTrkaca(KreirajTrkacaZahtev zahtev);

    List<Trkac> pretraziTrkace();

    Trkac izmeniTrkaca(Long idTrkac, IzmeniTrkacaZahtev zahtev);

    Trkac dodajEvaluacijuTrkacu(Long idTrkac, DodajEvaluacijuZahtev zahtev);
}
