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

class NivoFormeTest {

    private NivoForme nivoForme;

    @BeforeEach
    void setUp() {
        nivoForme = new NivoForme("Rekreativac");
    }

    @AfterEach
    void tearDown() {
        nivoForme = null;
    }

    @Test
    void testKonstruktor() {
        assertEquals("Rekreativac", nivoForme.getOpis());
    }

    @Test
    void testSetIdNivoForme() {
        nivoForme.setIdNivoForme(2L);
        assertEquals(2L, nivoForme.getIdNivoForme());
    }

    @Test
    void testSetOpis() {
        nivoForme.setOpis("Napredni");
        assertEquals("Napredni", nivoForme.getOpis());
    }

    @Test
    void testSetOpisNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> nivoForme.setOpis(null));
        assertEquals("Opis ne sme biti null", ex.getMessage());
    }

    @ParameterizedTest(name = "prazan opis: [{0}]")
    @CsvSource({"''", "' '", "'   '"})
    void testSetOpisPrazan(String opis) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> nivoForme.setOpis(opis));
        assertEquals("Opis ne sme biti prazan", ex.getMessage());
    }

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource({
            "Rekreativac, true",
            "Napredni, false"
    })
    void testEquals(String opis, boolean ocekivano) {
        NivoForme drugi = new NivoForme(opis);
        assertEquals(ocekivano, nivoForme.equals(drugi));
    }

    @Test
    void testEqualsNull() {
        assertFalse(nivoForme.equals(null));
    }

    @Test
    void testEqualsIstiObjekat() {
        assertTrue(nivoForme.equals(nivoForme));
    }

    @Test
    void testToString() {
        String rezultat = nivoForme.toString();
        assertTrue(rezultat.contains("Rekreativac"));
    }
}
