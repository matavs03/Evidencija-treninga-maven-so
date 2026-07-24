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

class TreningTest {

    private Trening trening;

    @BeforeEach
    void setUp() {
        trening = new Trening("Intervalni trening", "Naizmenično brzo i sporo trčanje");
    }

    @AfterEach
    void tearDown() {
        trening = null;
    }

    @Test
    void testKonstruktor() {
        assertEquals("Intervalni trening", trening.getNaziv());
        assertEquals("Naizmenično brzo i sporo trčanje", trening.getOpis());
    }

    @Test
    void testSetIdTrening() {
        trening.setIdTrening(4L);
        assertEquals(4L, trening.getIdTrening());
    }

    @Test
    void testSetNaziv() {
        trening.setNaziv("Duga deonica");
        assertEquals("Duga deonica", trening.getNaziv());
    }

    @Test
    void testSetNazivNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> trening.setNaziv(null));
        assertEquals("Naziv ne sme biti null", ex.getMessage());
    }

    @ParameterizedTest(name = "prazan naziv: [{0}]")
    @CsvSource({"''", "' '", "'   '"})
    void testSetNazivPrazan(String naziv) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> trening.setNaziv(naziv));
        assertEquals("Naziv ne sme biti prazan", ex.getMessage());
    }

    @Test
    void testSetOpis() {
        trening.setOpis("Trčanje umerenim tempom");
        assertEquals("Trčanje umerenim tempom", trening.getOpis());
    }

    @Test
    void testSetOpisNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> trening.setOpis(null));
        assertEquals("Opis ne sme biti null", ex.getMessage());
    }

    @ParameterizedTest(name = "prazan opis: [{0}]")
    @CsvSource({"''", "' '", "'   '"})
    void testSetOpisPrazan(String opis) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> trening.setOpis(opis));
        assertEquals("Opis ne sme biti prazan", ex.getMessage());
    }

    @ParameterizedTest(name = "{0}/{1} -> {2}")
    @CsvSource({
            "Intervalni trening, 'Naizmenično brzo i sporo trčanje', true",
            "Duga deonica, 'Naizmenično brzo i sporo trčanje', false",
            "Intervalni trening, 'Trčanje umerenim tempom', false"
    })
    void testEquals(String naziv, String opis, boolean ocekivano) {
        Trening drugi = new Trening(naziv, opis);
        assertEquals(ocekivano, trening.equals(drugi));
    }

    @Test
    void testEqualsNull() {
        assertFalse(trening.equals(null));
    }

    @Test
    void testEqualsIstiObjekat() {
        assertTrue(trening.equals(trening));
    }

    @Test
    void testToString() {
        String rezultat = trening.toString();
        assertTrue(rezultat.contains("Intervalni trening"));
    }
}
