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

class TrenerSertifikatTest {

    private TrenerSertifikat trenerSertifikat;
    private Trener trener;
    private Sertifikat sertifikat;

    @BeforeEach
    void setUp() {
        trener = new Trener("marko", "lozinka1", "Marko", "Markovic");
        sertifikat = new Sertifikat("Trener atletike", "Atletski savez Srbije");
        trenerSertifikat = new TrenerSertifikat(LocalDate.of(2020, 6, 15), trener, sertifikat);
    }

    @AfterEach
    void tearDown() {
        trenerSertifikat = null;
        trener = null;
        sertifikat = null;
    }

    @Test
    void testKonstruktor() {
        assertEquals(LocalDate.of(2020, 6, 15), trenerSertifikat.getDatumIzdavanja());
        assertEquals(trener, trenerSertifikat.getTrener());
        assertEquals(sertifikat, trenerSertifikat.getSertifikat());
    }

    @Test
    void testSetIdTrenerSertifikat() {
        trenerSertifikat.setIdTrenerSertifikat(9L);
        assertEquals(9L, trenerSertifikat.getIdTrenerSertifikat());
    }

    @Test
    void testSetDatumIzdavanja() {
        trenerSertifikat.setDatumIzdavanja(LocalDate.of(2019, 9, 10));
        assertEquals(LocalDate.of(2019, 9, 10), trenerSertifikat.getDatumIzdavanja());
    }

    @Test
    void testSetDatumIzdavanjaNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> trenerSertifikat.setDatumIzdavanja(null));
        assertEquals("Datum izdavanja ne sme biti null", ex.getMessage());
    }

    @Test
    void testSetDatumIzdavanjaBuducnost() {
        LocalDate sutra = LocalDate.now().plusDays(1);
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> trenerSertifikat.setDatumIzdavanja(sutra));
        assertEquals("Datum izdavanja ne sme biti u budućnosti", ex.getMessage());
    }

    @Test
    void testSetTrener() {
        Trener drugi = new Trener("jelena", "lozinka2", "Jelena", "Jelic");
        trenerSertifikat.setTrener(drugi);
        assertEquals(drugi, trenerSertifikat.getTrener());
    }

    @Test
    void testSetTrenerNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> trenerSertifikat.setTrener(null));
        assertEquals("Trener ne sme biti null", ex.getMessage());
    }

    @Test
    void testSetSertifikat() {
        Sertifikat drugi = new Sertifikat("Licenca trenera", "Sportski savez Beograda");
        trenerSertifikat.setSertifikat(drugi);
        assertEquals(drugi, trenerSertifikat.getSertifikat());
    }

    @Test
    void testSetSertifikatNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> trenerSertifikat.setSertifikat(null));
        assertEquals("Sertifikat ne sme biti null", ex.getMessage());
    }

    @ParameterizedTest(name = "{0}/{1}/{2} -> {3}")
    @CsvSource({
            "2020-06-15, marko, 'Trener atletike', true",
            "2019-09-10, marko, 'Trener atletike', false",
            "2020-06-15, jelena, 'Trener atletike', false",
            "2020-06-15, marko, 'Licenca trenera', false"
    })
    void testEquals(String datum, String username, String naziv, boolean ocekivano) {
        Trener drugiTrener = new Trener(username, "lozinka1", "Marko", "Markovic");
        Sertifikat drugiSertifikat = new Sertifikat(naziv, "Atletski savez Srbije");
        TrenerSertifikat drugi = new TrenerSertifikat(LocalDate.parse(datum), drugiTrener, drugiSertifikat);
        assertEquals(ocekivano, trenerSertifikat.equals(drugi));
    }

    @Test
    void testEqualsNull() {
        assertFalse(trenerSertifikat.equals(null));
    }

    @Test
    void testEqualsIstiObjekat() {
        assertTrue(trenerSertifikat.equals(trenerSertifikat));
    }

    @Test
    void testToString() {
        String rezultat = trenerSertifikat.toString();
        assertTrue(rezultat.contains("marko"));
        assertTrue(rezultat.contains("Trener atletike"));
    }
}
