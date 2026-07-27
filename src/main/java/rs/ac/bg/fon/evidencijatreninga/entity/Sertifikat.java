package rs.ac.bg.fon.evidencijatreninga.entity;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Sertifikat koji trener moze posedovati (npr. licenca trenera atletike),
 * izdat od strane neke institucije.
 *
 * @author matavs03
 */
@Entity
@Table(name = "sertifikat")
public class Sertifikat {

    /** Identifikator sertifikata u bazi podataka. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSertifikat;

    /** Naziv sertifikata. */
    private String naziv;

    /** Institucija koja je izdala sertifikat. */
    private String institucija;

    /**
     * Prazan konstruktor, potreban Hibernate-u da napravi instancu pre nego sto
     * ucita podatke iz baze.
     */
    public Sertifikat() {
    }

    /**
     * Pravi novi sertifikat.
     *
     * @param naziv       naziv sertifikata, ne sme biti null ni prazan
     * @param institucija institucija koja je izdala sertifikat, ne sme biti null ni prazna
     * @throws java.lang.NullPointerException     ako je naziv ili institucija null
     * @throws java.lang.IllegalArgumentException ako je naziv ili institucija prazan string
     */
    public Sertifikat(String naziv, String institucija) {
        setNaziv(naziv);
        setInstitucija(institucija);
    }

    /**
     * @return id sertifikata, ili null ako jos nije sacuvan u bazi
     */
    public Long getIdSertifikat() {
        return idSertifikat;
    }

    /**
     * @param idSertifikat novi identifikator sertifikata
     */
    public void setIdSertifikat(Long idSertifikat) {
        this.idSertifikat = idSertifikat;
    }

    /**
     * @return naziv sertifikata
     */
    public String getNaziv() {
        return naziv;
    }

    /**
     * Postavlja naziv sertifikata.
     *
     * @param naziv naziv, ne sme biti null ni prazan
     * @throws java.lang.NullPointerException     ako je naziv null
     * @throws java.lang.IllegalArgumentException ako je naziv prazan
     */
    public void setNaziv(String naziv) {
        if (naziv == null) {
            throw new NullPointerException("Naziv ne sme biti null");
        }
        if (naziv.isBlank()) {
            throw new IllegalArgumentException("Naziv ne sme biti prazan");
        }
        this.naziv = naziv;
    }

    /**
     * @return institucija koja je izdala sertifikat
     */
    public String getInstitucija() {
        return institucija;
    }

    /**
     * Postavlja instituciju.
     *
     * @param institucija institucija, ne sme biti null ni prazna
     * @throws java.lang.NullPointerException     ako je institucija null
     * @throws java.lang.IllegalArgumentException ako je institucija prazna
     */
    public void setInstitucija(String institucija) {
        if (institucija == null) {
            throw new NullPointerException("Institucija ne sme biti null");
        }
        if (institucija.isBlank()) {
            throw new IllegalArgumentException("Institucija ne sme biti prazna");
        }
        this.institucija = institucija;
    }

    /**
     * Vraca tekstualnu reprezentaciju sertifikata.
     */
    @Override
    public String toString() {
        return "Sertifikat{" +
                "idSertifikat=" + idSertifikat +
                ", naziv='" + naziv + '\'' +
                ", institucija='" + institucija + '\'' +
                '}';
    }

    /**
     * Dva sertifikata su jednaka ako imaju iste vrednosti svih polja (id, naziv,
     * institucija).
     *
     * @param o objekat sa kojim se poredi
     * @return true ako je o isti objekat ili instanca Sertifikat sa istim vrednostima polja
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
        Sertifikat that = (Sertifikat) o;
        return Objects.equals(idSertifikat, that.idSertifikat)
                && Objects.equals(naziv, that.naziv)
                && Objects.equals(institucija, that.institucija);
    }

    /**
     * Racuna hash kod na osnovu id-ja, naziva i institucije.
     */
    @Override
    public int hashCode() {
        return Objects.hash(idSertifikat, naziv, institucija);
    }
}
