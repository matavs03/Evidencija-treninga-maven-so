package rs.ac.bg.fon.evidencijatreninga.service;

import java.util.List;

import rs.ac.bg.fon.evidencijatreninga.dto.KreirajNivoFormeZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajSertifikatZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajTreningZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.NivoForme;
import rs.ac.bg.fon.evidencijatreninga.entity.Sertifikat;
import rs.ac.bg.fon.evidencijatreninga.entity.Trening;

/**
 * Interfejs koji definise poslovnu logiku za rad sa sifarnicima aplikacije -
 * sertifikatima, nivoima forme i vrstama treninga.
 *
 * @author matavs03
 */
public interface SifarnikServis {

    /**
     * Kreira novi sertifikat.
     *
     * @param zahtev podaci za novi sertifikat
     * @return sacuvan sertifikat sa dodeljenim identifikatorom
     */
    Sertifikat kreirajSertifikat(KreirajSertifikatZahtev zahtev);

    /**
     * @return lista svih sertifikata
     */
    List<Sertifikat> pretraziSertifikate();

    /**
     * Kreira novi nivo forme.
     *
     * @param zahtev podaci za novi nivo forme
     * @return sacuvan nivo forme sa dodeljenim identifikatorom
     */
    NivoForme kreirajNivoForme(KreirajNivoFormeZahtev zahtev);

    /**
     * @return lista svih nivoa forme
     */
    List<NivoForme> pretraziNivoeForme();

    /**
     * Kreira novu vrstu treninga.
     *
     * @param zahtev podaci za novi trening
     * @return sacuvan trening sa dodeljenim identifikatorom
     */
    Trening kreirajTrening(KreirajTreningZahtev zahtev);

    /**
     * @return lista svih vrsta treninga
     */
    List<Trening> pretraziTreninge();
}
