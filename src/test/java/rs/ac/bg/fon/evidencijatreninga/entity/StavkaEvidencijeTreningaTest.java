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

class StavkaEvidencijeTreningaTest {

    private StavkaEvidencijeTreninga stavka;
    private Trening trening;

    @BeforeEach
    void setUp() {
        trening = new Trening("Intervalni trening", "opis1");
        stavka = new StavkaEvidencijeTreninga(1, LocalDate.of(2026, 6, 5), 5, trening);
    }

    @AfterEach
    void tearDown() {
        stavka = null;
        trening = null;
    }

    @Test
    void testKonstruktor() {
        assertEquals(1, stavka.getRb());
        assertEquals(LocalDate.of(2026, 6, 5), stavka.getDatumPrisustva());
        assertEquals(5, stavka.getOcena());
        assertEquals(trening, stavka.getTrening());
        assertNull(stavka.getEvidencijaTreninga());
    }

    @Test
    void testSetIdStavka() {
        stavka.setIdStavka(11L);
        assertEquals(11L, stavka.getIdStavka());
    }

    @Test
    void testSetRb() {
        stavka.setRb(3);
        assertEquals(3, stavka.getRb());
    }

    @Test
    void testSetRbNevalidan() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> stavka.setRb(0));
        assertEquals("Redni broj mora biti pozitivan", ex.getMessage());
    }

    @Test
    void testSetDatumPrisustva() {
        stavka.setDatumPrisustva(LocalDate.of(2026, 6, 12));
        assertEquals(LocalDate.of(2026, 6, 12), stavka.getDatumPrisustva());
    }

    @Test
    void testSetDatumPrisustvaNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> stavka.setDatumPrisustva(null));
        assertEquals("Datum prisustva ne sme biti null", ex.getMessage());
    }

    @Test
    void testSetOcena() {
        stavka.setOcena(3);
        assertEquals(3, stavka.getOcena());
    }

    @ParameterizedTest(name = "nevalidna ocena: [{0}]")
    @CsvSource({"0", "6"})
    void testSetOcenaNevalidna(int ocena) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> stavka.setOcena(ocena));
        assertEquals("Ocena mora biti u opsegu od 1 do 5", ex.getMessage());
    }

    @Test
    void testSetTrening() {
        Trening drugi = new Trening("Duga deonica", "opis2");
        stavka.setTrening(drugi);
        assertEquals(drugi, stavka.getTrening());
    }

    @Test
    void testSetTreningNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> stavka.setTrening(null));
        assertEquals("Trening ne sme biti null", ex.getMessage());
    }

    @Test
    void testSetEvidencijaTreninga() {
        Trener trener = new Trener("marko", "lozinka1", "Marko", "Markovic");
        Trkac trkac = new Trkac("Ana", "Anic", "ana.anic@example.com", new NivoForme("Rekreativac"));
        EvidencijaTreninga evidencija = new EvidencijaTreninga(
                LocalDate.of(2026, 1, 1), LocalDate.of(2026, 2, 1), trener, trkac);
        stavka.setEvidencijaTreninga(evidencija);
        assertEquals(evidencija, stavka.getEvidencijaTreninga());
    }

    @Test
    void testSetEvidencijaTreningaNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> stavka.setEvidencijaTreninga(null));
        assertEquals("Evidencija treninga ne sme biti null", ex.getMessage());
    }

    @ParameterizedTest(name = "{0}/{1}/{2}/{3} -> {4}")
    @CsvSource({
            "1, 2026-06-05, 5, 'Intervalni trening', true",
            "2, 2026-06-05, 5, 'Intervalni trening', false",
            "1, 2026-06-12, 5, 'Intervalni trening', false",
            "1, 2026-06-05, 4, 'Intervalni trening', false",
            "1, 2026-06-05, 5, 'Duga deonica', false"
    })
    void testEquals(int rb, String datum, int ocena, String treningNaziv, boolean ocekivano) {
        Trening drugiTrening = new Trening(treningNaziv, "opis1");
        StavkaEvidencijeTreninga drugi = new StavkaEvidencijeTreninga(rb, LocalDate.parse(datum), ocena, drugiTrening);
        assertEquals(ocekivano, stavka.equals(drugi));
    }

    @Test
    void testEqualsIstaEvidencija() {
        Trener trener = new Trener("marko", "lozinka1", "Marko", "Markovic");
        Trkac trkac = new Trkac("Ana", "Anic", "ana.anic@example.com", new NivoForme("Rekreativac"));
        EvidencijaTreninga evidencija = new EvidencijaTreninga(
                LocalDate.of(2026, 1, 1), LocalDate.of(2026, 2, 1), trener, trkac);

        stavka.setEvidencijaTreninga(evidencija);
        StavkaEvidencijeTreninga drugi = new StavkaEvidencijeTreninga(1, LocalDate.of(2026, 6, 5), 5, trening);
        drugi.setEvidencijaTreninga(evidencija);

        assertTrue(stavka.equals(drugi));
    }

    @Test
    void testEqualsRazlicitaEvidencija() {
        Trener trener = new Trener("marko", "lozinka1", "Marko", "Markovic");
        Trkac trkac = new Trkac("Ana", "Anic", "ana.anic@example.com", new NivoForme("Rekreativac"));
        EvidencijaTreninga evidencija1 = new EvidencijaTreninga(
                LocalDate.of(2026, 1, 1), LocalDate.of(2026, 2, 1), trener, trkac);
        EvidencijaTreninga evidencija2 = new EvidencijaTreninga(
                LocalDate.of(2026, 3, 1), LocalDate.of(2026, 4, 1), trener, trkac);

        stavka.setEvidencijaTreninga(evidencija1);
        StavkaEvidencijeTreninga drugi = new StavkaEvidencijeTreninga(1, LocalDate.of(2026, 6, 5), 5, trening);
        drugi.setEvidencijaTreninga(evidencija2);

        assertFalse(stavka.equals(drugi));
    }

    @Test
    void testEqualsNull() {
        assertFalse(stavka.equals(null));
    }

    @Test
    void testEqualsIstiObjekat() {
        assertTrue(stavka.equals(stavka));
    }

    @Test
    void testToString() {
        String rezultat = stavka.toString();
        assertTrue(rezultat.contains("1"));
        assertTrue(rezultat.contains("5"));
    }
}
