package rs.ac.bg.fon.evidencijatreninga.entity;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Vrsta treninga (npr. intervalni trening, duga deonica) koja se moze
 * odrzati u okviru neke stavke evidencije treninga.
 *
 * @author matavs03
 */
@Entity
@Table(name = "trening")
public class Trening {

    /** Identifikator treninga u bazi podataka. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTrening;

    /** Naziv treninga. */
    private String naziv;

    /** Opis treninga. */
    private String opis;

    /**
     * Prazan konstruktor, potreban Hibernate-u da napravi instancu pre nego sto
     * ucita podatke iz baze.
     */
    public Trening() {
    }

    /**
     * Pravi novi trening.
     *
     * @param naziv naziv treninga, ne sme biti null ni prazan
     * @param opis  opis treninga, ne sme biti null ni prazan
     * @throws java.lang.NullPointerException     ako je naziv ili opis null
     * @throws java.lang.IllegalArgumentException ako je naziv ili opis prazan string
     */
    public Trening(String naziv, String opis) {
        setNaziv(naziv);
        setOpis(opis);
    }

    /**
     * @return id treninga, ili null ako jos nije sacuvan u bazi
     */
    public Long getIdTrening() {
        return idTrening;
    }

    /**
     * @param idTrening novi identifikator treninga
     */
    public void setIdTrening(Long idTrening) {
        this.idTrening = idTrening;
    }

    /**
     * @return naziv treninga
     */
    public String getNaziv() {
        return naziv;
    }

    /**
     * Postavlja naziv treninga.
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
     * @return opis treninga
     */
    public String getOpis() {
        return opis;
    }

    /**
     * Postavlja opis treninga.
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
     * Vraca tekstualnu reprezentaciju treninga.
     */
    @Override
    public String toString() {
        return "Trening{" +
                "idTrening=" + idTrening +
                ", naziv='" + naziv + '\'' +
                ", opis='" + opis + '\'' +
                '}';
    }

    /**
     * Dva treninga su jednaka ako imaju iste vrednosti svih polja (id, naziv, opis).
     *
     * @param o objekat sa kojim se poredi
     * @return true ako je o isti objekat ili instanca Trening sa istim vrednostima polja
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
        Trening that = (Trening) o;
        return Objects.equals(idTrening, that.idTrening)
                && Objects.equals(naziv, that.naziv)
                && Objects.equals(opis, that.opis);
    }

    /**
     * Racuna hash kod na osnovu id-ja, naziva i opisa.
     */
    @Override
    public int hashCode() {
        return Objects.hash(idTrening, naziv, opis);
    }
}
