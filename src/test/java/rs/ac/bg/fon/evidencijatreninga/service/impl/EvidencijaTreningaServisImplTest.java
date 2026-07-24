package rs.ac.bg.fon.evidencijatreninga.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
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

import rs.ac.bg.fon.evidencijatreninga.dto.KreirajEvidencijuZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.StavkaZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.EvidencijaTreninga;
import rs.ac.bg.fon.evidencijatreninga.entity.NivoForme;
import rs.ac.bg.fon.evidencijatreninga.entity.StavkaEvidencijeTreninga;
import rs.ac.bg.fon.evidencijatreninga.entity.Trener;
import rs.ac.bg.fon.evidencijatreninga.entity.Trening;
import rs.ac.bg.fon.evidencijatreninga.entity.Trkac;
import rs.ac.bg.fon.evidencijatreninga.repository.EvidencijaTreningaRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.TrenerRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.TreningRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.TrkacRepository;

@ExtendWith(MockitoExtension.class)
class EvidencijaTreningaServisImplTest {

    @Mock
    private EvidencijaTreningaRepository evidencijaTreningaRepository;

    @Mock
    private TrenerRepository trenerRepository;

    @Mock
    private TrkacRepository trkacRepository;

    @Mock
    private TreningRepository treningRepository;

    @InjectMocks
    private EvidencijaTreningaServisImpl evidencijaTreningaServis;

    @AfterEach
    void tearDown() {
        evidencijaTreningaServis = null;
    }

    private Trener trener() {
        Trener trener = new Trener("marko", "lozinka1", "Marko", "Markovic");
        trener.setIdTrener(1L);
        return trener;
    }

    private Trkac trkac() {
        Trkac trkac = new Trkac("Ana", "Anic", "ana.anic@example.com", new NivoForme("Rekreativac"));
        trkac.setIdTrkac(1L);
        return trkac;
    }

    private Trening trening() {
        Trening trening = new Trening("Intervalni trening", "opis1");
        trening.setIdTrening(1L);
        return trening;
    }

    @Test
    void testKreirajEvidenciju() {
        KreirajEvidencijuZahtev zahtev = new KreirajEvidencijuZahtev(1L, 1L,
                LocalDate.of(2026, 1, 10), LocalDate.of(2026, 2, 10),
                List.of(new StavkaZahtev(1, LocalDate.of(2026, 1, 12), 4, 1L),
                        new StavkaZahtev(2, LocalDate.of(2026, 1, 19), 5, 1L)));

        when(trenerRepository.findById(1L)).thenReturn(Optional.of(trener()));
        when(trkacRepository.findById(1L)).thenReturn(Optional.of(trkac()));
        when(treningRepository.findById(1L)).thenReturn(Optional.of(trening()));
        when(evidencijaTreningaRepository.save(any(EvidencijaTreninga.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        EvidencijaTreninga rezultat = evidencijaTreningaServis.kreirajEvidenciju(zahtev);

        assertEquals(2, rezultat.getBrojTreninga());
        assertEquals(4.5, rezultat.getProsecnaOcena());
    }

    @Test
    void testKreirajEvidencijuBezStavki() {
        KreirajEvidencijuZahtev zahtev = new KreirajEvidencijuZahtev(1L, 1L,
                LocalDate.of(2026, 1, 10), LocalDate.of(2026, 2, 10), List.of());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> evidencijaTreningaServis.kreirajEvidenciju(zahtev));

        assertEquals(HttpStatus.BAD_REQUEST, ex.getStatusCode());
        assertEquals("Evidencija mora imati bar jednu stavku", ex.getReason());
    }

    @Test
    void testKreirajEvidencijuNullStavke() {
        KreirajEvidencijuZahtev zahtev = new KreirajEvidencijuZahtev(1L, 1L,
                LocalDate.of(2026, 1, 10), LocalDate.of(2026, 2, 10), null);

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> evidencijaTreningaServis.kreirajEvidenciju(zahtev));

        assertEquals(HttpStatus.BAD_REQUEST, ex.getStatusCode());
        assertEquals("Evidencija mora imati bar jednu stavku", ex.getReason());
    }

    @Test
    void testKreirajEvidencijuTrenerNePostoji() {
        KreirajEvidencijuZahtev zahtev = new KreirajEvidencijuZahtev(99L, 1L,
                LocalDate.of(2026, 1, 10), LocalDate.of(2026, 2, 10),
                List.of(new StavkaZahtev(1, LocalDate.of(2026, 1, 12), 4, 1L)));
        when(trenerRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> evidencijaTreningaServis.kreirajEvidenciju(zahtev));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
        assertEquals("Trener ne postoji", ex.getReason());
    }

    @Test
    void testKreirajEvidencijuTrkacNePostoji() {
        KreirajEvidencijuZahtev zahtev = new KreirajEvidencijuZahtev(1L, 99L,
                LocalDate.of(2026, 1, 10), LocalDate.of(2026, 2, 10),
                List.of(new StavkaZahtev(1, LocalDate.of(2026, 1, 12), 4, 1L)));
        when(trenerRepository.findById(1L)).thenReturn(Optional.of(trener()));
        when(trkacRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> evidencijaTreningaServis.kreirajEvidenciju(zahtev));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
        assertEquals("Trkač ne postoji", ex.getReason());
    }

    @Test
    void testKreirajEvidencijuTreningNePostoji() {
        KreirajEvidencijuZahtev zahtev = new KreirajEvidencijuZahtev(1L, 1L,
                LocalDate.of(2026, 1, 10), LocalDate.of(2026, 2, 10),
                List.of(new StavkaZahtev(1, LocalDate.of(2026, 1, 12), 4, 99L)));
        when(trenerRepository.findById(1L)).thenReturn(Optional.of(trener()));
        when(trkacRepository.findById(1L)).thenReturn(Optional.of(trkac()));
        when(treningRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> evidencijaTreningaServis.kreirajEvidenciju(zahtev));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
        assertEquals("Trening ne postoji", ex.getReason());
    }

    @Test
    void testPretraziEvidencijeTrenerITrkac() {
        evidencijaTreningaServis.pretraziEvidencije(2L, 1L);
        verify(evidencijaTreningaRepository).findByTrkacIdTrkacAndTrenerIdTrener(1L, 2L);
    }

    @Test
    void testPretraziEvidencijeSamoTrener() {
        evidencijaTreningaServis.pretraziEvidencije(2L, null);
        verify(evidencijaTreningaRepository).findByTrenerIdTrener(2L);
    }

    @Test
    void testPretraziEvidencijeSamoTrkac() {
        evidencijaTreningaServis.pretraziEvidencije(null, 1L);
        verify(evidencijaTreningaRepository).findByTrkacIdTrkac(1L);
    }

    @Test
    void testPretraziEvidencijeBezFiltera() {
        evidencijaTreningaServis.pretraziEvidencije(null, null);
        verify(evidencijaTreningaRepository).findAll();
    }

    @Test
    void testVratiEvidenciju() {
        EvidencijaTreninga evidencija = new EvidencijaTreninga(
                LocalDate.of(2026, 1, 10), LocalDate.of(2026, 2, 10), trener(), trkac());
        when(evidencijaTreningaRepository.findById(1L)).thenReturn(Optional.of(evidencija));

        EvidencijaTreninga rezultat = evidencijaTreningaServis.vratiEvidenciju(1L);

        assertEquals(evidencija, rezultat);
    }

    @Test
    void testVratiEvidencijuNePostoji() {
        when(evidencijaTreningaRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> evidencijaTreningaServis.vratiEvidenciju(99L));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
        assertEquals("Evidencija ne postoji", ex.getReason());
    }

    @Test
    void testDodajStavkuUEvidenciju() {
        EvidencijaTreninga evidencija = new EvidencijaTreninga(
                LocalDate.of(2026, 1, 10), LocalDate.of(2026, 2, 10), trener(), trkac());
        evidencija.dodajStavku(new StavkaEvidencijeTreninga(1, LocalDate.of(2026, 1, 12), 4, trening()));
        evidencija.preracunajProsecnuOcenu();
        StavkaZahtev zahtev = new StavkaZahtev(2, LocalDate.of(2026, 1, 19), 5, 1L);

        when(evidencijaTreningaRepository.findById(1L)).thenReturn(Optional.of(evidencija));
        when(treningRepository.findById(1L)).thenReturn(Optional.of(trening()));
        when(evidencijaTreningaRepository.save(any(EvidencijaTreninga.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        EvidencijaTreninga rezultat = evidencijaTreningaServis.dodajStavkuUEvidenciju(1L, zahtev);

        assertEquals(2, rezultat.getBrojTreninga());
        assertEquals(4.5, rezultat.getProsecnaOcena());
    }

    @Test
    void testDodajStavkuUEvidencijuEvidencijaNePostoji() {
        StavkaZahtev zahtev = new StavkaZahtev(2, LocalDate.of(2026, 1, 19), 5, 1L);
        when(evidencijaTreningaRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> evidencijaTreningaServis.dodajStavkuUEvidenciju(99L, zahtev));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
        assertEquals("Evidencija ne postoji", ex.getReason());
    }

    @Test
    void testDodajStavkuUEvidencijuTreningNePostoji() {
        EvidencijaTreninga evidencija = new EvidencijaTreninga(
                LocalDate.of(2026, 1, 10), LocalDate.of(2026, 2, 10), trener(), trkac());
        StavkaZahtev zahtev = new StavkaZahtev(1, LocalDate.of(2026, 1, 19), 5, 99L);

        when(evidencijaTreningaRepository.findById(1L)).thenReturn(Optional.of(evidencija));
        when(treningRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> evidencijaTreningaServis.dodajStavkuUEvidenciju(1L, zahtev));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
        assertEquals("Trening ne postoji", ex.getReason());
    }

    @Test
    void testObrisiEvidenciju() {
        when(evidencijaTreningaRepository.existsById(1L)).thenReturn(true);

        evidencijaTreningaServis.obrisiEvidenciju(1L);

        verify(evidencijaTreningaRepository, times(1)).deleteById(1L);
    }

    @Test
    void testObrisiEvidencijuNePostoji() {
        when(evidencijaTreningaRepository.existsById(99L)).thenReturn(false);

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> evidencijaTreningaServis.obrisiEvidenciju(99L));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
        assertEquals("Evidencija ne postoji", ex.getReason());
        verify(evidencijaTreningaRepository, never()).deleteById(any());
    }
}
