package rs.ac.bg.fon.evidencijatreninga.entity;

import java.time.LocalDate;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Jedna stavka evidencije treninga - jedan odrzan trening, sa ocenom i vrstom
 * treninga koja je odradjena. Slaba je klasa, egzistencijalno zavisna od
 * evidencije treninga kojoj pripada, i uvek pripada tacno jednoj evidenciji.
 *
 * @author matavs03
 */
@Entity
@Table(name = "stavka_evidencije_treninga")
public class StavkaEvidencijeTreninga {

    /** Identifikator stavke u bazi podataka. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idStavka;

    /** Redni broj stavke unutar evidencije, mora biti pozitivan. */
    private int rb;

    /** Datum odrzavanja treninga. */
    private LocalDate datumPrisustva;

    /** Ocena prisustva, u opsegu od 1 do 5. */
    private int ocena;

    /** Evidencija treninga kojoj stavka pripada. */
    @ManyToOne
    @JoinColumn(name = "id_evidencija")
    @JsonBackReference
    private EvidencijaTreninga evidencijaTreninga;

    /** Vrsta treninga koja je odradjena na ovoj stavci. */
    @ManyToOne
    @JoinColumn(name = "id_trening")
    private Trening trening;

    /**
     * Prazan konstruktor, potreban Hibernate-u da napravi instancu pre nego sto
     * ucita podatke iz baze.
     */
    public StavkaEvidencijeTreninga() {
    }

    /**
     * Pravi novu stavku evidencije. Veza ka evidenciji se ne postavlja ovde, nego
     * kroz metodu dodajStavku u EvidencijaTreninga.
     *
     * @param rb             redni broj stavke, mora biti pozitivan
     * @param datumPrisustva datum odrzavanja treninga, ne sme biti null
     * @param ocena          ocena prisustva, mora biti u opsegu od 1 do 5
     * @param trening        vrsta treninga koja je odradjena, ne sme biti null
     * @throws java.lang.NullPointerException     ako je datumPrisustva ili trening null
     * @throws java.lang.IllegalArgumentException ako rb nije pozitivan ili ocena nije u opsegu od 1 do 5
     */
    public StavkaEvidencijeTreninga(int rb, LocalDate datumPrisustva, int ocena, Trening trening) {
        setRb(rb);
        setDatumPrisustva(datumPrisustva);
        setOcena(ocena);
        setTrening(trening);
    }

    /**
     * @return id stavke, ili null ako jos nije sacuvana u bazi
     */
    public Long getIdStavka() {
        return idStavka;
    }

    /**
     * @param idStavka novi identifikator stavke
     */
    public void setIdStavka(Long idStavka) {
        this.idStavka = idStavka;
    }

    /**
     * @return redni broj stavke
     */
    public int getRb() {
        return rb;
    }

    /**
     * Postavlja redni broj stavke.
     *
     * @param rb redni broj, mora biti pozitivan
     * @throws java.lang.IllegalArgumentException ako rb nije pozitivan
     */
    public void setRb(int rb) {
        if (rb <= 0) {
            throw new IllegalArgumentException("Redni broj mora biti pozitivan");
        }
        this.rb = rb;
    }

    /**
     * @return datum odrzavanja treninga
     */
    public LocalDate getDatumPrisustva() {
        return datumPrisustva;
    }

    /**
     * Postavlja datum odrzavanja treninga.
     *
     * @param datumPrisustva datum, ne sme biti null
     * @throws java.lang.NullPointerException ako je datumPrisustva null
     */
    public void setDatumPrisustva(LocalDate datumPrisustva) {
        if (datumPrisustva == null) {
            throw new NullPointerException("Datum prisustva ne sme biti null");
        }
        this.datumPrisustva = datumPrisustva;
    }

    /**
     * @return ocena prisustva
     */
    public int getOcena() {
        return ocena;
    }

    /**
     * Postavlja ocenu prisustva.
     *
     * @param ocena ocena, mora biti u opsegu od 1 do 5
     * @throws java.lang.IllegalArgumentException ako ocena nije u opsegu od 1 do 5
     */
    public void setOcena(int ocena) {
        if (ocena < 1 || ocena > 5) {
            throw new IllegalArgumentException("Ocena mora biti u opsegu od 1 do 5");
        }
        this.ocena = ocena;
    }

    /**
     * @return evidencija treninga kojoj stavka pripada
     */
    public EvidencijaTreninga getEvidencijaTreninga() {
        return evidencijaTreninga;
    }

    /**
     * Postavlja evidenciju treninga kojoj stavka pripada. Ovo poziva metoda
     * dodajStavku u EvidencijaTreninga, ne poziva se rucno.
     *
     * @param evidencijaTreninga evidencija, ne sme biti null
     * @throws java.lang.NullPointerException ako je evidencijaTreninga null
     */
    public void setEvidencijaTreninga(EvidencijaTreninga evidencijaTreninga) {
        if (evidencijaTreninga == null) {
            throw new NullPointerException("Evidencija treninga ne sme biti null");
        }
        this.evidencijaTreninga = evidencijaTreninga;
    }

    /**
     * @return vrsta treninga koja je odradjena na ovoj stavci
     */
    public Trening getTrening() {
        return trening;
    }

    /**
     * Postavlja vrstu treninga.
     *
     * @param trening trening, ne sme biti null
     * @throws java.lang.NullPointerException ako je trening null
     */
    public void setTrening(Trening trening) {
        if (trening == null) {
            throw new NullPointerException("Trening ne sme biti null");
        }
        this.trening = trening;
    }

    /**
     * Vraca tekstualnu reprezentaciju stavke.
     */
    @Override
    public String toString() {
        return "StavkaEvidencijeTreninga{" +
                "idStavka=" + idStavka +
                ", rb=" + rb +
                ", datumPrisustva=" + datumPrisustva +
                ", ocena=" + ocena +
                ", trening=" + trening +
                ", evidencijaTreninga=" + (evidencijaTreninga != null ? evidencijaTreninga.getIdEvidencijaTreninga() : null) +
                '}';
    }

    /**
     * Dve stavke su jednake ako imaju iste vrednosti svih polja (id, rb,
     * datumPrisustva, ocena, trening, evidencijaTreninga). Evidencija se namerno
     * poredi (a ne izostavlja) jer rb ima smisla samo u okviru jedne evidencije.
     *
     * @param o objekat sa kojim se poredi
     * @return true ako je o isti objekat ili instanca StavkaEvidencijeTreninga sa istim vrednostima polja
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
        StavkaEvidencijeTreninga that = (StavkaEvidencijeTreninga) o;
        return rb == that.rb
                && ocena == that.ocena
                && Objects.equals(idStavka, that.idStavka)
                && Objects.equals(datumPrisustva, that.datumPrisustva)
                && Objects.equals(trening, that.trening)
                && Objects.equals(evidencijaTreninga, that.evidencijaTreninga);
    }

    /**
     * Racuna hash kod na osnovu id-ja, rednog broja, datuma prisustva, ocene,
     * treninga i evidencije.
     */
    @Override
    public int hashCode() {
        return Objects.hash(idStavka, rb, datumPrisustva, ocena, trening, evidencijaTreninga);
    }
}
