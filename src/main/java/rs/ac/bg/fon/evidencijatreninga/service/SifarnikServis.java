package rs.ac.bg.fon.evidencijatreninga.service;

import java.util.List;

import rs.ac.bg.fon.evidencijatreninga.dto.KreirajNivoFormeZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajSertifikatZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajTreningZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.NivoForme;
import rs.ac.bg.fon.evidencijatreninga.entity.Sertifikat;
import rs.ac.bg.fon.evidencijatreninga.entity.Trening;

public interface SifarnikServis {

    Sertifikat kreirajSertifikat(KreirajSertifikatZahtev zahtev);

    List<Sertifikat> pretraziSertifikate();

    NivoForme kreirajNivoForme(KreirajNivoFormeZahtev zahtev);

    List<NivoForme> pretraziNivoeForme();

    Trening kreirajTrening(KreirajTreningZahtev zahtev);

    List<Trening> pretraziTreninge();
}
