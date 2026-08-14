package rs.ac.bg.fon.evidencijatreninga.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import rs.ac.bg.fon.evidencijatreninga.dto.IzvestajEvaluacijaTrkacaDto;
import rs.ac.bg.fon.evidencijatreninga.entity.EvaluacijaTrkaca;
import rs.ac.bg.fon.evidencijatreninga.entity.NivoForme;
import rs.ac.bg.fon.evidencijatreninga.entity.Trkac;
import rs.ac.bg.fon.evidencijatreninga.repository.TrkacRepository;

@ExtendWith(MockitoExtension.class)
class IzvestajServisImplTest {

    @Mock
    private TrkacRepository trkacRepository;

    @TempDir
    Path tempDir;

    private IzvestajServisImpl izvestajServis;

    @BeforeEach
    void setUp() {
        ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());
        izvestajServis = new IzvestajServisImpl(trkacRepository, objectMapper, tempDir.toString());
    }

    @AfterEach
    void tearDown() {
        izvestajServis = null;
    }

    private Trkac trkacSaEvaluacijama() {
        Trkac trkac = new Trkac("Ana", "Anic", "ana.anic@example.com", new NivoForme("Rekreativac"));
        trkac.setIdTrkac(1L);
        trkac.dodajEvaluaciju(new EvaluacijaTrkaca(LocalDate.of(2026, 1, 5), 4, "Dobar napredak"));
        trkac.dodajEvaluaciju(new EvaluacijaTrkaca(LocalDate.of(2026, 2, 5), 5, "Odličan napredak"));
        return trkac;
    }

    @Test
    void testIzveziIzvestaj() throws Exception {
        when(trkacRepository.findById(1L)).thenReturn(Optional.of(trkacSaEvaluacijama()));

        IzvestajEvaluacijaTrkacaDto rezultat = izvestajServis.izveziIzvestaj(1L);

        assertEquals(1L, rezultat.idTrkac());
        assertEquals("Ana Anic", rezultat.imePrezime());
        assertEquals(4.5, rezultat.prosecnaOcena());
        assertEquals(2, rezultat.evaluacije().size());
        assertTrue(Files.exists(tempDir.resolve("evaluacije-trkac-1.json")));
    }

    @Test
    void testIzveziIzvestajTrkacNePostoji() {
        when(trkacRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class, () -> izvestajServis.izveziIzvestaj(99L));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
        assertEquals("Trkač ne postoji", ex.getReason());
    }

    @Test
    void testUcitajIzvestaj() {
        when(trkacRepository.findById(1L)).thenReturn(Optional.of(trkacSaEvaluacijama()));
        izvestajServis.izveziIzvestaj(1L);

        IzvestajEvaluacijaTrkacaDto rezultat = izvestajServis.ucitajIzvestaj(1L);

        assertEquals(1L, rezultat.idTrkac());
        assertEquals("Ana Anic", rezultat.imePrezime());
        assertEquals(4.5, rezultat.prosecnaOcena());
        assertEquals(2, rezultat.evaluacije().size());
        assertEquals(4, rezultat.evaluacije().get(0).ocena());
    }

    @Test
    void testUcitajIzvestajNePostoji() {
        ResponseStatusException ex = assertThrows(ResponseStatusException.class, () -> izvestajServis.ucitajIzvestaj(42L));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
        assertEquals("Izveštaj ne postoji", ex.getReason());
    }
}
