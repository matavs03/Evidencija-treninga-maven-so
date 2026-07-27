package rs.ac.bg.fon.evidencijatreninga.entity;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Nivo forme trkaca (npr. Pocetnik, Rekreativac, Napredni) - predstavlja
 * trenutno stanje trkaca, za razliku od EvaluacijaTrkaca koja prati napredak
 * kroz vreme.
 *
 * @author matavs03
 */
@Entity
@Table(name = "nivo_forme")
public class NivoForme {

    /** Identifikator nivoa forme u bazi podataka. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idNivoForme;

    /** Opis nivoa forme. */
    private String opis;

    /**
     * Prazan konstruktor, potreban Hibernate-u da napravi instancu pre nego sto
     * ucita podatke iz baze.
     */
    public NivoForme() {
    }

    /**
     * Pravi novi nivo forme.
     *
     * @param opis opis nivoa forme, ne sme biti null ni prazan
     * @throws java.lang.NullPointerException     ako je opis null
     * @throws java.lang.IllegalArgumentException ako je opis prazan string
     */
    public NivoForme(String opis) {
        setOpis(opis);
    }

    /**
     * @return id nivoa forme, ili null ako jos nije sacuvan u bazi
     */
    public Long getIdNivoForme() {
        return idNivoForme;
    }

    /**
     * @param idNivoForme novi identifikator nivoa forme
     */
    public void setIdNivoForme(Long idNivoForme) {
        this.idNivoForme = idNivoForme;
    }

    /**
     * @return opis nivoa forme
     */
    public String getOpis() {
        return opis;
    }

    /**
     * Postavlja opis nivoa forme.
     *
     * @param opis opis, ne sme biti null ni prazan
     * @throws java.lang.NullPointerException     ako je opis null
     * @throws java.lang.IllegalArgumentException ako je opis prazan
     */
    public void setOpis(String opis) {
        if (opis == null) {
            throw new NullPointerException("Opis ne sme biti null");
        }
        if (opis.isBlank()) {
            throw new IllegalArgumentException("Opis ne sme biti prazan");
        }
        this.opis = opis;
    }

    /**
     * Vraca tekstualnu reprezentaciju nivoa forme.
     */
    @Override
    public String toString() {
        return "NivoForme{" +
                "idNivoForme=" + idNivoForme +
                ", opis='" + opis + '\'' +
                '}';
    }

    /**
     * Dva nivoa forme su jednaka ako imaju iste vrednosti svih polja (id, opis).
     *
     * @param o objekat sa kojim se poredi
     * @return true ako je o isti objekat ili instanca NivoForme sa istim vrednostima polja
     *         false ako je o null, druge klase, ili se neko od polja razlikuje
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        NivoForme that = (NivoForme) o;
        return Objects.equals(idNivoForme, that.idNivoForme) && Objects.equals(opis, that.opis);
    }

    /**
     * Racuna hash kod na osnovu id-ja i opisa.
     */
    @Override
    public int hashCode() {
        return Objects.hash(idNivoForme, opis);
    }
}
