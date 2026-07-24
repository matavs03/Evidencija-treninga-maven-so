package rs.ac.bg.fon.evidencijatreninga.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TrkacTest {

    private Trkac trkac;
    private NivoForme nivoForme;

    @BeforeEach
    void setUp() {
        nivoForme = new NivoForme("Rekreativac");
        trkac = new Trkac("Ana", "Anic", "ana.anic@example.com", nivoForme);
    }

    @AfterEach
    void tearDown() {
        trkac = null;
        nivoForme = null;
    }

    @Test
    void testKonstruktor() {
        assertEquals("Ana", trkac.getIme());
        assertEquals("Anic", trkac.getPrezime());
        assertEquals("ana.anic@example.com", trkac.getEmail());
        assertEquals(nivoForme, trkac.getNivoForme());
        assertNotNull(trkac.getEvaluacije());
        assertTrue(trkac.getEvaluacije().isEmpty());
    }

    @Test
    void testSetIdTrkac() {
        trkac.setIdTrkac(7L);
        assertEquals(7L, trkac.getIdTrkac());
    }

    @Test
    void testSetIme() {
        trkac.setIme("Milica");
        assertEquals("Milica", trkac.getIme());
    }

    @Test
    void testSetImeNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> trkac.setIme(null));
        assertEquals("Ime ne sme biti null", ex.getMessage());
    }

    @ParameterizedTest(name = "prazno ime: [{0}]")
    @CsvSource({"''", "' '", "'   '"})
    void testSetImePrazno(String ime) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> trkac.setIme(ime));
        assertEquals("Ime ne sme biti prazno", ex.getMessage());
    }

    @Test
    void testSetPrezime() {
        trkac.setPrezime("Milic");
        assertEquals("Milic", trkac.getPrezime());
    }

    @Test
    void testSetPrezimeNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> trkac.setPrezime(null));
        assertEquals("Prezime ne sme biti null", ex.getMessage());
    }

    @Test
    void testSetEmail() {
        trkac.setEmail("nova@example.com");
        assertEquals("nova@example.com", trkac.getEmail());
    }

    @Test
    void testSetEmailNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> trkac.setEmail(null));
        assertEquals("Email ne sme biti null", ex.getMessage());
    }

    @Test
    void testSetEmailPrazan() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> trkac.setEmail(""));
        assertEquals("Email ne sme biti prazan", ex.getMessage());
    }

    @Test
    void testSetEmailNevalidan() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> trkac.setEmail("nevalidan"));
        assertEquals("Email nije ispravnog formata", ex.getMessage());
    }

    @Test
    void testSetNivoForme() {
        NivoForme drugi = new NivoForme("Napredni");
        trkac.setNivoForme(drugi);
        assertEquals(drugi, trkac.getNivoForme());
    }

    @Test
    void testSetNivoFormeNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> trkac.setNivoForme(null));
        assertEquals("Nivo forme ne sme biti null", ex.getMessage());
    }

    @Test
    void testSetEvaluacijeNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> trkac.setEvaluacije(null));
        assertEquals("Lista evaluacija ne sme biti null", ex.getMessage());
    }

    @Test
    void testSetEvaluacije() {
        List<EvaluacijaTrkaca> lista = new ArrayList<>();
        trkac.setEvaluacije(lista);
        assertEquals(lista, trkac.getEvaluacije());
    }

    @Test
    void testDodajEvaluaciju() {
        EvaluacijaTrkaca evaluacija = new EvaluacijaTrkaca(LocalDate.of(2026, 1, 5), 4, "Dobar napredak");

        trkac.dodajEvaluaciju(evaluacija);

        assertEquals(1, trkac.getEvaluacije().size());
        assertEquals(trkac, evaluacija.getTrkac());
    }

    @Test
    void testDodajEvaluacijuNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> trkac.dodajEvaluaciju(null));
        assertEquals("Evaluacija ne sme biti null", ex.getMessage());
    }

    @ParameterizedTest(name = "{0}/{1}/{2}/{3} -> {4}")
    @CsvSource({
            "Ana, Anic, ana.anic@example.com, Rekreativac, true",
            "Milica, Anic, ana.anic@example.com, Rekreativac, false",
            "Ana, Milic, ana.anic@example.com, Rekreativac, false",
            "Ana, Anic, druga@example.com, Rekreativac, false",
            "Ana, Anic, ana.anic@example.com, Napredni, false"
    })
    void testEquals(String ime, String prezime, String email, String nivoOpis, boolean ocekivano) {
        Trkac drugi = new Trkac(ime, prezime, email, new NivoForme(nivoOpis));
        assertEquals(ocekivano, trkac.equals(drugi));
    }

    @Test
    void testEqualsNull() {
        assertFalse(trkac.equals(null));
    }

    @Test
    void testEqualsIstiObjekat() {
        assertTrue(trkac.equals(trkac));
    }

    @Test
    void testToString() {
        String rezultat = trkac.toString();
        assertTrue(rezultat.contains("Ana"));
        assertTrue(rezultat.contains("Anic"));
    }
}
