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

import rs.ac.bg.fon.evidencijatreninga.dto.DodajEvaluacijuZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.IzmeniTrkacaZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajTrkacaZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.NivoForme;
import rs.ac.bg.fon.evidencijatreninga.entity.Trkac;
import rs.ac.bg.fon.evidencijatreninga.repository.NivoFormeRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.TrkacRepository;

@ExtendWith(MockitoExtension.class)
class TrkacServisImplTest {

    @Mock
    private TrkacRepository trkacRepository;

    @Mock
    private NivoFormeRepository nivoFormeRepository;

    @InjectMocks
    private TrkacServisImpl trkacServis;

    @AfterEach
    void tearDown() {
        trkacServis = null;
    }

    @Test
    void testKreirajTrkaca() {
        NivoForme nivoForme = new NivoForme("Rekreativac");
        KreirajTrkacaZahtev zahtev = new KreirajTrkacaZahtev("Ana", "Anic", "ana.anic@example.com", 1L);
        Trkac sacuvan = new Trkac("Ana", "Anic", "ana.anic@example.com", nivoForme);
        sacuvan.setIdTrkac(1L);

        when(nivoFormeRepository.findById(1L)).thenReturn(Optional.of(nivoForme));
        when(trkacRepository.save(any(Trkac.class))).thenReturn(sacuvan);

        Trkac rezultat = trkacServis.kreirajTrkaca(zahtev);

        assertEquals(sacuvan, rezultat);
    }

    @Test
    void testKreirajTrkacaNivoFormeNePostoji() {
        KreirajTrkacaZahtev zahtev = new KreirajTrkacaZahtev("Ana", "Anic", "ana.anic@example.com", 99L);
        when(nivoFormeRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class, () -> trkacServis.kreirajTrkaca(zahtev));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
        assertEquals("Nivo forme ne postoji", ex.getReason());
    }

    @Test
    void testPretraziTrkace() {
        List<Trkac> trkaci = List.of(new Trkac("Ana", "Anic", "ana.anic@example.com", new NivoForme("Rekreativac")));
        when(trkacRepository.findAll()).thenReturn(trkaci);

        List<Trkac> rezultat = trkacServis.pretraziTrkace();

        assertEquals(trkaci, rezultat);
    }

    @Test
    void testIzmeniTrkaca() {
        NivoForme napredni = new NivoForme("Napredni");
        Trkac postojeci = new Trkac("Ana", "Anic", "ana.anic@example.com", new NivoForme("Rekreativac"));
        postojeci.setIdTrkac(1L);
        IzmeniTrkacaZahtev zahtev = new IzmeniTrkacaZahtev("Ana", "Anic", "nova@example.com", 2L);

        when(trkacRepository.findById(1L)).thenReturn(Optional.of(postojeci));
        when(nivoFormeRepository.findById(2L)).thenReturn(Optional.of(napredni));
        when(trkacRepository.save(any(Trkac.class))).thenReturn(postojeci);

        Trkac rezultat = trkacServis.izmeniTrkaca(1L, zahtev);

        assertEquals("nova@example.com", rezultat.getEmail());
        assertEquals(napredni, rezultat.getNivoForme());
    }

    @Test
    void testIzmeniTrkacaTrkacNePostoji() {
        IzmeniTrkacaZahtev zahtev = new IzmeniTrkacaZahtev("Ana", "Anic", "nova@example.com", 2L);
        when(trkacRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> trkacServis.izmeniTrkaca(99L, zahtev));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
        assertEquals("Trkač ne postoji", ex.getReason());
    }

    @Test
    void testIzmeniTrkacaNivoFormeNePostoji() {
        Trkac postojeci = new Trkac("Ana", "Anic", "ana.anic@example.com", new NivoForme("Rekreativac"));
        postojeci.setIdTrkac(1L);
        IzmeniTrkacaZahtev zahtev = new IzmeniTrkacaZahtev("Ana", "Anic", "nova@example.com", 99L);

        when(trkacRepository.findById(1L)).thenReturn(Optional.of(postojeci));
        when(nivoFormeRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> trkacServis.izmeniTrkaca(1L, zahtev));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
        assertEquals("Nivo forme ne postoji", ex.getReason());
    }

    @Test
    void testDodajEvaluacijuTrkacu() {
        Trkac trkac = new Trkac("Ana", "Anic", "ana.anic@example.com", new NivoForme("Rekreativac"));
        trkac.setIdTrkac(1L);
        DodajEvaluacijuZahtev zahtev = new DodajEvaluacijuZahtev(LocalDate.of(2026, 1, 5), 4, "Dobar napredak");

        when(trkacRepository.findById(1L)).thenReturn(Optional.of(trkac));
        when(trkacRepository.save(any(Trkac.class))).thenReturn(trkac);

        Trkac rezultat = trkacServis.dodajEvaluacijuTrkacu(1L, zahtev);

        assertEquals(1, rezultat.getEvaluacije().size());
        assertEquals(4, rezultat.getEvaluacije().get(0).getOcena());
    }

    @Test
    void testDodajEvaluacijuTrkacNePostoji() {
        DodajEvaluacijuZahtev zahtev = new DodajEvaluacijuZahtev(LocalDate.of(2026, 1, 5), 4, "Dobar napredak");
        when(trkacRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> trkacServis.dodajEvaluacijuTrkacu(99L, zahtev));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
        assertEquals("Trkač ne postoji", ex.getReason());
    }
}
