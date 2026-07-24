package rs.ac.bg.fon.evidencijatreninga.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import rs.ac.bg.fon.evidencijatreninga.dto.DodajSertifikatZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajTrenerZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.PrijavaZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.Sertifikat;
import rs.ac.bg.fon.evidencijatreninga.entity.Trener;
import rs.ac.bg.fon.evidencijatreninga.repository.SertifikatRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.TrenerRepository;

@ExtendWith(MockitoExtension.class)
class TrenerServisImplTest {

    @Mock
    private TrenerRepository trenerRepository;

    @Mock
    private SertifikatRepository sertifikatRepository;

    @InjectMocks
    private TrenerServisImpl trenerServis;

    @AfterEach
    void tearDown() {
        trenerServis = null;
    }

    @Test
    void testPrijava() {
        Trener trener = new Trener("marko", "lozinka1", "Marko", "Markovic");
        when(trenerRepository.findByUsername("marko")).thenReturn(Optional.of(trener));

        Trener rezultat = trenerServis.prijava(new PrijavaZahtev("marko", "lozinka1"));

        assertEquals(trener, rezultat);
    }

    @Test
    void testPrijavaPogresnaLozinka() {
        Trener trener = new Trener("marko", "lozinka1", "Marko", "Markovic");
        when(trenerRepository.findByUsername("marko")).thenReturn(Optional.of(trener));

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> trenerServis.prijava(new PrijavaZahtev("marko", "pogresna")));

        assertEquals(HttpStatus.UNAUTHORIZED, ex.getStatusCode());
        assertEquals("Pogrešno korisničko ime ili lozinka", ex.getReason());
    }

    @Test
    void testPrijavaNepostojeciUsername() {
        when(trenerRepository.findByUsername("nepostoji")).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> trenerServis.prijava(new PrijavaZahtev("nepostoji", "lozinka1")));

        assertEquals(HttpStatus.UNAUTHORIZED, ex.getStatusCode());
        assertEquals("Pogrešno korisničko ime ili lozinka", ex.getReason());
    }

    @Test
    void testKreirajTrenera() {
        KreirajTrenerZahtev zahtev = new KreirajTrenerZahtev("jelena", "lozinka2", "Jelena", "Jelic");
        Trener sacuvan = new Trener("jelena", "lozinka2", "Jelena", "Jelic");
        sacuvan.setIdTrener(2L);

        when(trenerRepository.findByUsername("jelena")).thenReturn(Optional.empty());
        when(trenerRepository.save(any(Trener.class))).thenReturn(sacuvan);

        Trener rezultat = trenerServis.kreirajTrenera(zahtev);

        assertEquals(sacuvan, rezultat);
    }

    @Test
    void testKreirajTreneraUsernameZauzet() {
        KreirajTrenerZahtev zahtev = new KreirajTrenerZahtev("marko", "lozinka1", "Marko", "Markovic");
        when(trenerRepository.findByUsername("marko"))
                .thenReturn(Optional.of(new Trener("marko", "lozinka1", "Marko", "Markovic")));

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> trenerServis.kreirajTrenera(zahtev));

        assertEquals(HttpStatus.BAD_REQUEST, ex.getStatusCode());
        assertEquals("Korisničko ime je već zauzeto", ex.getReason());
    }

    @Test
    void testPretraziTrenere() {
        List<Trener> treneri = List.of(new Trener("marko", "lozinka1", "Marko", "Markovic"));
        when(trenerRepository.findAll()).thenReturn(treneri);

        List<Trener> rezultat = trenerServis.pretraziTrenere();

        assertEquals(treneri, rezultat);
    }

    @Test
    void testDodajSertifikatTreneru() {
        Trener trener = new Trener("marko", "lozinka1", "Marko", "Markovic");
        trener.setIdTrener(1L);
        Sertifikat sertifikat = new Sertifikat("Trener atletike", "Atletski savez Srbije");
        sertifikat.setIdSertifikat(1L);
        DodajSertifikatZahtev zahtev = new DodajSertifikatZahtev(1L, LocalDate.of(2020, 6, 15));

        when(trenerRepository.findById(1L)).thenReturn(Optional.of(trener));
        when(sertifikatRepository.findById(1L)).thenReturn(Optional.of(sertifikat));
        when(trenerRepository.save(any(Trener.class))).thenReturn(trener);

        Trener rezultat = trenerServis.dodajSertifikatTreneru(1L, zahtev);

        assertEquals(1, rezultat.getTrenerSertifikati().size());
        assertEquals(sertifikat, rezultat.getTrenerSertifikati().get(0).getSertifikat());
    }

    @Test
    void testDodajSertifikatTrenerNePostoji() {
        DodajSertifikatZahtev zahtev = new DodajSertifikatZahtev(1L, LocalDate.of(2020, 6, 15));
        when(trenerRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> trenerServis.dodajSertifikatTreneru(99L, zahtev));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
        assertEquals("Trener ne postoji", ex.getReason());
    }

    @Test
    void testDodajSertifikatSertifikatNePostoji() {
        Trener trener = new Trener("marko", "lozinka1", "Marko", "Markovic");
        trener.setIdTrener(1L);
        DodajSertifikatZahtev zahtev = new DodajSertifikatZahtev(99L, LocalDate.of(2020, 6, 15));

        when(trenerRepository.findById(1L)).thenReturn(Optional.of(trener));
        when(sertifikatRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> trenerServis.dodajSertifikatTreneru(1L, zahtev));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
        assertEquals("Sertifikat ne postoji", ex.getReason());
    }
}
