package rs.ac.bg.fon.evidencijatreninga.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TrenerTest {

    private Trener trener;

    @BeforeEach
    void setUp() {
        trener = new Trener("marko", "lozinka1", "Marko", "Markovic");
    }

    @AfterEach
    void tearDown() {
        trener = null;
    }

    @Test
    void testKonstruktor() {
        assertEquals("marko", trener.getUsername());
        assertEquals("lozinka1", trener.getPassword());
        assertEquals("Marko", trener.getIme());
        assertEquals("Markovic", trener.getPrezime());
        assertNotNull(trener.getTrenerSertifikati());
        assertTrue(trener.getTrenerSertifikati().isEmpty());
    }

    @Test
    void testSetIdTrener() {
        trener.setIdTrener(5L);
        assertEquals(5L, trener.getIdTrener());
    }

    @Test
    void testSetUsername() {
        trener.setUsername("jelena");
        assertEquals("jelena", trener.getUsername());
    }

    @Test
    void testSetUsernameNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> trener.setUsername(null));
        assertEquals("Korisničko ime ne sme biti null", ex.getMessage());
    }

    @ParameterizedTest(name = "prazan username: [{0}]")
    @CsvSource({"''", "' '", "'   '"})
    void testSetUsernamePrazan(String username) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> trener.setUsername(username));
        assertEquals("Korisničko ime ne sme biti prazno", ex.getMessage());
    }

    @Test
    void testSetPassword() {
        trener.setPassword("novaLozinka");
        assertEquals("novaLozinka", trener.getPassword());
    }

    @Test
    void testSetPasswordNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> trener.setPassword(null));
        assertEquals("Lozinka ne sme biti null", ex.getMessage());
    }

    @ParameterizedTest(name = "prazna lozinka: [{0}]")
    @CsvSource({"''", "' '", "'   '"})
    void testSetPasswordPrazna(String password) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> trener.setPassword(password));
        assertEquals("Lozinka ne sme biti prazna", ex.getMessage());
    }

    @Test
    void testSetIme() {
        trener.setIme("Jelena");
        assertEquals("Jelena", trener.getIme());
    }

    @Test
    void testSetImeNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> trener.setIme(null));
        assertEquals("Ime ne sme biti null", ex.getMessage());
    }

    @ParameterizedTest(name = "prazno ime: [{0}]")
    @CsvSource({"''", "' '", "'   '"})
    void testSetImePrazno(String ime) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> trener.setIme(ime));
        assertEquals("Ime ne sme biti prazno", ex.getMessage());
    }

    @Test
    void testSetPrezime() {
        trener.setPrezime("Jelic");
        assertEquals("Jelic", trener.getPrezime());
    }

    @Test
    void testSetPrezimeNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> trener.setPrezime(null));
        assertEquals("Prezime ne sme biti null", ex.getMessage());
    }

    @ParameterizedTest(name = "prazno prezime: [{0}]")
    @CsvSource({"''", "' '", "'   '"})
    void testSetPrezimePrazno(String prezime) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> trener.setPrezime(prezime));
        assertEquals("Prezime ne sme biti prazno", ex.getMessage());
    }

    @Test
    void testSetTrenerSertifikati() {
        List<TrenerSertifikat> lista = new ArrayList<>();
        trener.setTrenerSertifikati(lista);
        assertEquals(lista, trener.getTrenerSertifikati());
    }

    @Test
    void testSetTrenerSertifikatiNull() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> trener.setTrenerSertifikati(null));
        assertEquals("Lista sertifikata ne sme biti null", ex.getMessage());
    }

    @ParameterizedTest(name = "{0}/{1}/{2}/{3} -> {4}")
    @CsvSource({
            "marko, lozinka1, Marko, Markovic, true",
            "petar, lozinka1, Marko, Markovic, false",
            "marko, lozinka2, Marko, Markovic, false",
            "marko, lozinka1, Petar, Markovic, false",
            "marko, lozinka1, Marko, Petrovic, false",
            "petar, lozinka2, Petar, Petrovic, false"
    })
    void testEquals(String username, String password, String ime, String prezime, boolean ocekivano) {
        Trener drugi = new Trener(username, password, ime, prezime);
        assertEquals(ocekivano, trener.equals(drugi));
    }

    @Test
    void testEqualsNull() {
        assertFalse(trener.equals(null));
    }

    @Test
    void testEqualsIstiObjekat() {
        assertTrue(trener.equals(trener));
    }

    @Test
    void testToString() {
        String rezultat = trener.toString();
        assertTrue(rezultat.contains("marko"));
        assertTrue(rezultat.contains("Marko"));
        assertTrue(rezultat.contains("Markovic"));
    }
}
