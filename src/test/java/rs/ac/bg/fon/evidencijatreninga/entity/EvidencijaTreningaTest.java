package rs.ac.bg.fon.evidencijatreninga.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class EvidencijaTreningaTest {

    private EvidencijaTreninga evidencija;
    private Trener trener;
    private Trkac trkac;

    @BeforeEach
    void setUp() {
        trener = new Trener("marko", "lozinka1", "Marko", "Markovic");
        trkac = new Trkac("Ana", "Anic", "ana.anic@example.com", new NivoForme("Rekreativac"));
        evidencija = new EvidencijaTreninga(LocalDate.of(2026, 1, 10), LocalDate.of(2026, 2, 10), trener, trkac);
    }

    @AfterEach
    void tearDown() {
        evidencija = null;
        trener = null;
        trkac = null;
    }

    @Test
    void testKonstruktor() {
        assertEquals(LocalDate.of(2026, 1, 10), evidencija.getDatumPocetka());
        assertEquals(LocalDate.of(2026, 2, 10), evidencija.getDatumKraja());
        assertEquals(trener, evidencija.getTrener());
        assertEquals(trkac, evidencija.getTrkac());
        assertEquals(0, evidencija.getBrojTreninga());
        assertEquals(0, evidencija.getProsecnaOcena());
        assertTrue(evidencija.getStavke().isEmpty());
    }

    @Test
    void testSetIdEvidencijaTreninga() {
        evidencija.setIdEvidencijaTreninga(6L);
        assertEquals(6L, evidencija.getIdEvidencijaTreninga());
    }

    @Test
    void testSetDatumPocetka() {
        evidencija.setDatumPocetka(LocalDate.of(2026, 1, 15));
        assertEquals(LocalDate.of(2026, 1, 15), evidencija.getDatumPocetka());
    }

    @Test
    void testSetDatumPocetkaNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> evidencija.setDatumPocetka(null));
        assertEquals("Datum početka ne sme biti null", ex.getMessage());
    }

    @Test
    void testSetDatumPocetkaPosleDatumaKraja() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> evidencija.setDatumPocetka(LocalDate.of(2026, 3, 1)));
        assertEquals("Datum kraja ne sme biti pre datuma početka", ex.getMessage());
    }

    @Test
    void testSetDatumKraja() {
        evidencija.setDatumKraja(LocalDate.of(2026, 2, 20));
        assertEquals(LocalDate.of(2026, 2, 20), evidencija.getDatumKraja());
    }

    @Test
    void testSetDatumKrajaNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> evidencija.setDatumKraja(null));
        assertEquals("Datum kraja ne sme biti null", ex.getMessage());
    }

    @Test
    void testSetDatumKrajaPreDatumaPocetka() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> evidencija.setDatumKraja(LocalDate.of(2026, 1, 1)));
        assertEquals("Datum kraja ne sme biti pre datuma početka", ex.getMessage());
    }

    @Test
    void testSetBrojTreninga() {
        evidencija.setBrojTreninga(5);
        assertEquals(5, evidencija.getBrojTreninga());
    }

    @Test
    void testSetBrojTreningaNegativan() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> evidencija.setBrojTreninga(-1));
        assertEquals("Broj treninga ne sme biti negativan", ex.getMessage());
    }

    @Test
    void testSetProsecnaOcena() {
        evidencija.setProsecnaOcena(4.5);
        assertEquals(4.5, evidencija.getProsecnaOcena());
    }

    @Test
    void testSetTrener() {
        Trener drugi = new Trener("jelena", "lozinka2", "Jelena", "Jelic");
        evidencija.setTrener(drugi);
        assertEquals(drugi, evidencija.getTrener());
    }

    @Test
    void testSetTrenerNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> evidencija.setTrener(null));
        assertEquals("Trener ne sme biti null", ex.getMessage());
    }

    @Test
    void testSetTrkac() {
        Trkac drugi = new Trkac("Milica", "Milic", "milica@example.com", new NivoForme("Napredni"));
        evidencija.setTrkac(drugi);
        assertEquals(drugi, evidencija.getTrkac());
    }

    @Test
    void testSetTrkacNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> evidencija.setTrkac(null));
        assertEquals("Trkač ne sme biti null", ex.getMessage());
    }

    @Test
    void testSetStavkeNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> evidencija.setStavke(null));
        assertEquals("Lista stavki ne sme biti null", ex.getMessage());
    }

    @Test
    void testDodajStavku() {
        Trening trening = new Trening("Intervalni trening", "opis");
        StavkaEvidencijeTreninga stavka = new StavkaEvidencijeTreninga(1, LocalDate.of(2026, 1, 12), 5, trening);

        evidencija.dodajStavku(stavka);

        assertEquals(1, evidencija.getStavke().size());
        assertEquals(evidencija, stavka.getEvidencijaTreninga());
    }

    @Test
    void testDodajStavkuNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> evidencija.dodajStavku(null));
        assertEquals("Stavka ne sme biti null", ex.getMessage());
    }

    @Test
    void testPreracunajProsecnuOcenuPrazna() {
        evidencija.preracunajProsecnuOcenu();
        assertEquals(0, evidencija.getProsecnaOcena());
        assertEquals(0, evidencija.getBrojTreninga());
    }

    @Test
    void testPreracunajProsecnuOcenuSaStavkama() {
        Trening trening = new Trening("Intervalni trening", "opis");
        evidencija.dodajStavku(new StavkaEvidencijeTreninga(1, LocalDate.of(2026, 1, 12), 4, trening));
        evidencija.dodajStavku(new StavkaEvidencijeTreninga(2, LocalDate.of(2026, 1, 19), 5, trening));

        evidencija.preracunajProsecnuOcenu();

        assertEquals(4.5, evidencija.getProsecnaOcena());
        assertEquals(2, evidencija.getBrojTreninga());
    }

    @ParameterizedTest(name = "{0}/{1}/{2}/{3} -> {4}")
    @CsvSource({
            "2026-01-10, 2026-02-10, marko, Ana, true",
            "2026-01-15, 2026-02-10, marko, Ana, false",
            "2026-01-10, 2026-02-15, marko, Ana, false",
            "2026-01-10, 2026-02-10, jelena, Ana, false",
            "2026-01-10, 2026-02-10, marko, Milica, false"
    })
    void testEquals(String datumPocetka, String datumKraja, String username, String ime, boolean ocekivano) {
        Trener drugiTrener = new Trener(username, "lozinka1", "Marko", "Markovic");
        Trkac drugiTrkac = new Trkac(ime, "Anic", "ana.anic@example.com", new NivoForme("Rekreativac"));
        EvidencijaTreninga drugi = new EvidencijaTreninga(
                LocalDate.parse(datumPocetka), LocalDate.parse(datumKraja), drugiTrener, drugiTrkac);
        assertEquals(ocekivano, evidencija.equals(drugi));
    }

    @Test
    void testEqualsNull() {
        assertFalse(evidencija.equals(null));
    }

    @Test
    void testEqualsIstiObjekat() {
        assertTrue(evidencija.equals(evidencija));
    }

    @Test
    void testToString() {
        String rezultat = evidencija.toString();
        assertTrue(rezultat.contains("marko"));
        assertTrue(rezultat.contains("Ana"));
    }
}
