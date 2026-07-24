package rs.ac.bg.fon.evidencijatreninga.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class EvaluacijaTrkacaTest {

    private EvaluacijaTrkaca evaluacija;

    @BeforeEach
    void setUp() {
        evaluacija = new EvaluacijaTrkaca(LocalDate.of(2026, 1, 5), 4, "Dobar napredak");
    }

    @AfterEach
    void tearDown() {
        evaluacija = null;
    }

    @Test
    void testKonstruktor() {
        assertEquals(LocalDate.of(2026, 1, 5), evaluacija.getDatumEvaluacije());
        assertEquals(4, evaluacija.getOcena());
        assertEquals("Dobar napredak", evaluacija.getKomentar());
        assertNull(evaluacija.getTrkac());
    }

    @Test
    void testSetIdEvaluacija() {
        evaluacija.setIdEvaluacija(8L);
        assertEquals(8L, evaluacija.getIdEvaluacija());
    }

    @Test
    void testSetDatumEvaluacije() {
        evaluacija.setDatumEvaluacije(LocalDate.of(2026, 2, 5));
        assertEquals(LocalDate.of(2026, 2, 5), evaluacija.getDatumEvaluacije());
    }

    @Test
    void testSetDatumEvaluacijeNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> evaluacija.setDatumEvaluacije(null));
        assertEquals("Datum evaluacije ne sme biti null", ex.getMessage());
    }

    @Test
    void testSetDatumEvaluacijeBuducnost() {
        LocalDate sutra = LocalDate.now().plusDays(1);
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> evaluacija.setDatumEvaluacije(sutra));
        assertEquals("Datum evaluacije ne sme biti u budućnosti", ex.getMessage());
    }

    @Test
    void testSetOcena() {
        evaluacija.setOcena(3);
        assertEquals(3, evaluacija.getOcena());
    }

    @ParameterizedTest(name = "nevalidna ocena: [{0}]")
    @CsvSource({"0", "6"})
    void testSetOcenaNevalidna(int ocena) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> evaluacija.setOcena(ocena));
        assertEquals("Ocena mora biti u opsegu od 1 do 5", ex.getMessage());
    }

    @Test
    void testSetKomentar() {
        evaluacija.setKomentar("Odlicno");
        assertEquals("Odlicno", evaluacija.getKomentar());
    }

    @Test
    void testSetKomentarNull() {
        evaluacija.setKomentar(null);
        assertNull(evaluacija.getKomentar());
    }

    @Test
    void testSetTrkac() {
        Trkac trkac = new Trkac("Ana", "Anic", "ana.anic@example.com", new NivoForme("Rekreativac"));
        evaluacija.setTrkac(trkac);
        assertEquals(trkac, evaluacija.getTrkac());
    }

    @Test
    void testSetTrkacNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> evaluacija.setTrkac(null));
        assertEquals("Trkač ne sme biti null", ex.getMessage());
    }

    @ParameterizedTest(name = "{0}/{1}/{2} -> {3}")
    @CsvSource({
            "2026-01-05, 4, 'Dobar napredak', true",
            "2026-02-05, 4, 'Dobar napredak', false",
            "2026-01-05, 3, 'Dobar napredak', false",
            "2026-01-05, 4, 'Odlican napredak', false"
    })
    void testEquals(String datum, int ocena, String komentar, boolean ocekivano) {
        EvaluacijaTrkaca drugi = new EvaluacijaTrkaca(LocalDate.parse(datum), ocena, komentar);
        assertEquals(ocekivano, evaluacija.equals(drugi));
    }

    @Test
    void testEqualsNull() {
        assertFalse(evaluacija.equals(null));
    }

    @Test
    void testEqualsIstiObjekat() {
        assertTrue(evaluacija.equals(evaluacija));
    }

    @Test
    void testToString() {
        String rezultat = evaluacija.toString();
        assertTrue(rezultat.contains("4"));
        assertTrue(rezultat.contains("Dobar napredak"));
    }
}
