package rs.ac.bg.fon.evidencijatreninga.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import rs.ac.bg.fon.evidencijatreninga.dto.KreirajNivoFormeZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajSertifikatZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajTreningZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.NivoForme;
import rs.ac.bg.fon.evidencijatreninga.entity.Sertifikat;
import rs.ac.bg.fon.evidencijatreninga.entity.Trening;
import rs.ac.bg.fon.evidencijatreninga.repository.NivoFormeRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.SertifikatRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.TreningRepository;

@ExtendWith(MockitoExtension.class)
class SifarnikServisImplTest {

    @Mock
    private SertifikatRepository sertifikatRepository;

    @Mock
    private NivoFormeRepository nivoFormeRepository;

    @Mock
    private TreningRepository treningRepository;

    @InjectMocks
    private SifarnikServisImpl sifarnikServis;

    @AfterEach
    void tearDown() {
        sifarnikServis = null;
    }

    @Test
    void testKreirajSertifikat() {
        KreirajSertifikatZahtev zahtev = new KreirajSertifikatZahtev("Trener atletike", "Atletski savez Srbije");
        Sertifikat sacuvan = new Sertifikat("Trener atletike", "Atletski savez Srbije");
        sacuvan.setIdSertifikat(1L);
        when(sertifikatRepository.save(any(Sertifikat.class))).thenReturn(sacuvan);

        Sertifikat rezultat = sifarnikServis.kreirajSertifikat(zahtev);

        assertEquals(sacuvan, rezultat);
        verify(sertifikatRepository).save(any(Sertifikat.class));
    }

    @Test
    void testPretraziSertifikate() {
        List<Sertifikat> sertifikati = List.of(new Sertifikat("Trener atletike", "Atletski savez Srbije"));
        when(sertifikatRepository.findAll()).thenReturn(sertifikati);

        List<Sertifikat> rezultat = sifarnikServis.pretraziSertifikate();

        assertEquals(sertifikati, rezultat);
    }

    @Test
    void testKreirajNivoForme() {
        KreirajNivoFormeZahtev zahtev = new KreirajNivoFormeZahtev("Rekreativac");
        NivoForme sacuvan = new NivoForme("Rekreativac");
        sacuvan.setIdNivoForme(1L);
        when(nivoFormeRepository.save(any(NivoForme.class))).thenReturn(sacuvan);

        NivoForme rezultat = sifarnikServis.kreirajNivoForme(zahtev);

        assertEquals(sacuvan, rezultat);
    }

    @Test
    void testPretraziNivoeForme() {
        List<NivoForme> nivoi = List.of(new NivoForme("Rekreativac"), new NivoForme("Napredni"));
        when(nivoFormeRepository.findAll()).thenReturn(nivoi);

        List<NivoForme> rezultat = sifarnikServis.pretraziNivoeForme();

        assertEquals(nivoi, rezultat);
    }

    @Test
    void testKreirajTrening() {
        KreirajTreningZahtev zahtev = new KreirajTreningZahtev("Intervalni trening", "opis");
        Trening sacuvan = new Trening("Intervalni trening", "opis");
        sacuvan.setIdTrening(1L);
        when(treningRepository.save(any(Trening.class))).thenReturn(sacuvan);

        Trening rezultat = sifarnikServis.kreirajTrening(zahtev);

        assertEquals(sacuvan, rezultat);
    }

    @Test
    void testPretraziTreninge() {
        List<Trening> treninzi = List.of(new Trening("Intervalni trening", "opis"), new Trening("Duga deonica", "opis2"));
        when(treningRepository.findAll()).thenReturn(treninzi);

        List<Trening> rezultat = sifarnikServis.pretraziTreninge();

        assertEquals(treninzi, rezultat);
    }
}
