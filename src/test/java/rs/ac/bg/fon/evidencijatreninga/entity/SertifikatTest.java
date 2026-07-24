package rs.ac.bg.fon.evidencijatreninga.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class SertifikatTest {

    private Sertifikat sertifikat;

    @BeforeEach
    void setUp() {
        sertifikat = new Sertifikat("Trener atletike", "Atletski savez Srbije");
    }

    @AfterEach
    void tearDown() {
        sertifikat = null;
    }

    @Test
    void testKonstruktor() {
        assertEquals("Trener atletike", sertifikat.getNaziv());
        assertEquals("Atletski savez Srbije", sertifikat.getInstitucija());
    }

    @Test
    void testSetIdSertifikat() {
        sertifikat.setIdSertifikat(3L);
        assertEquals(3L, sertifikat.getIdSertifikat());
    }

    @Test
    void testSetNaziv() {
        sertifikat.setNaziv("Licenca trenera");
        assertEquals("Licenca trenera", sertifikat.getNaziv());
    }

    @Test
    void testSetNazivNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> sertifikat.setNaziv(null));
        assertEquals("Naziv ne sme biti null", ex.getMessage());
    }

    @ParameterizedTest(name = "prazan naziv: [{0}]")
    @CsvSource({"''", "' '", "'   '"})
    void testSetNazivPrazan(String naziv) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> sertifikat.setNaziv(naziv));
        assertEquals("Naziv ne sme biti prazan", ex.getMessage());
    }

    @Test
    void testSetInstitucija() {
        sertifikat.setInstitucija("Sportski savez Beograda");
        assertEquals("Sportski savez Beograda", sertifikat.getInstitucija());
    }

    @Test
    void testSetInstitucijaNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> sertifikat.setInstitucija(null));
        assertEquals("Institucija ne sme biti null", ex.getMessage());
    }

    @ParameterizedTest(name = "prazna institucija: [{0}]")
    @CsvSource({"''", "' '", "'   '"})
    void testSetInstitucijaPrazna(String institucija) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> sertifikat.setInstitucija(institucija));
        assertEquals("Institucija ne sme biti prazna", ex.getMessage());
    }

    @ParameterizedTest(name = "{0}/{1} -> {2}")
    @CsvSource({
            "Trener atletike, Atletski savez Srbije, true",
            "Licenca trenera, Atletski savez Srbije, false",
            "Trener atletike, Sportski savez Beograda, false"
    })
    void testEquals(String naziv, String institucija, boolean ocekivano) {
        Sertifikat drugi = new Sertifikat(naziv, institucija);
        assertEquals(ocekivano, sertifikat.equals(drugi));
    }

    @Test
    void testEqualsNull() {
        assertFalse(sertifikat.equals(null));
    }

    @Test
    void testEqualsIstiObjekat() {
        assertTrue(sertifikat.equals(sertifikat));
    }

    @Test
    void testToString() {
        String rezultat = sertifikat.toString();
        assertTrue(rezultat.contains("Trener atletike"));
        assertTrue(rezultat.contains("Atletski savez Srbije"));
    }
}
