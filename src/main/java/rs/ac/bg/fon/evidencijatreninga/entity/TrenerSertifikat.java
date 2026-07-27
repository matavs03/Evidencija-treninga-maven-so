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
 * Asocijativna klasa koja povezuje trenera sa sertifikatom koji poseduje, i
 * cuva datum kad je taj sertifikat izdat.
 *
 * @author matavs03
 */
@Entity
@Table(name = "trener_sertifikat")
public class TrenerSertifikat {

    /** Identifikator zapisa u bazi podataka. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTrenerSertifikat;

    /** Datum kad je sertifikat izdat, ne sme biti u buducnosti. */
    private LocalDate datumIzdavanja;

    /** Trener koji poseduje sertifikat. */
    @ManyToOne
    @JoinColumn(name = "id_trener")
    @JsonBackReference
    private Trener trener;

    /** Sertifikat koji trener poseduje. */
    @ManyToOne
    @JoinColumn(name = "id_sertifikat")
    private Sertifikat sertifikat;

    /**
     * Prazan konstruktor, potreban Hibernate-u da napravi instancu pre nego sto
     * ucita podatke iz baze.
     */
    public TrenerSertifikat() {
    }

    /**
     * Pravi novi zapis o sertifikatu trenera.
     *
     * @param datumIzdavanja datum izdavanja sertifikata, ne sme biti null ni u buducnosti
     * @param trener         trener koji poseduje sertifikat, ne sme biti null
     * @param sertifikat     sertifikat koji trener poseduje, ne sme biti null
     * @throws java.lang.NullPointerException     ako je neki od parametara null
     * @throws java.lang.IllegalArgumentException ako je datumIzdavanja u buducnosti
     */
    public TrenerSertifikat(LocalDate datumIzdavanja, Trener trener, Sertifikat sertifikat) {
        setDatumIzdavanja(datumIzdavanja);
        setTrener(trener);
        setSertifikat(sertifikat);
    }

    /**
     * @return id zapisa, ili null ako jos nije sacuvan u bazi
     */
    public Long getIdTrenerSertifikat() {
        return idTrenerSertifikat;
    }

    /**
     * @param idTrenerSertifikat novi identifikator zapisa
     */
    public void setIdTrenerSertifikat(Long idTrenerSertifikat) {
        this.idTrenerSertifikat = idTrenerSertifikat;
    }

    /**
     * @return datum izdavanja sertifikata
     */
    public LocalDate getDatumIzdavanja() {
        return datumIzdavanja;
    }

    /**
     * Postavlja datum izdavanja sertifikata.
     *
     * @param datumIzdavanja datum, ne sme biti null ni u buducnosti
     * @throws java.lang.NullPointerException     ako je datumIzdavanja null
     * @throws java.lang.IllegalArgumentException ako je datumIzdavanja u buducnosti
     */
    public void setDatumIzdavanja(LocalDate datumIzdavanja) {
        if (datumIzdavanja == null) {
            throw new NullPointerException("Datum izdavanja ne sme biti null");
        }
        if (datumIzdavanja.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Datum izdavanja ne sme biti u budućnosti");
        }
        this.datumIzdavanja = datumIzdavanja;
    }

    /**
     * @return trener koji poseduje sertifikat
     */
    public Trener getTrener() {
        return trener;
    }

    /**
     * Postavlja trenera.
     *
     * @param trener trener, ne sme biti null
     * @throws java.lang.NullPointerException ako je trener null
     */
    public void setTrener(Trener trener) {
        if (trener == null) {
            throw new NullPointerException("Trener ne sme biti null");
        }
        this.trener = trener;
    }

    /**
     * @return sertifikat koji trener poseduje
     */
    public Sertifikat getSertifikat() {
        return sertifikat;
    }

    /**
     * Postavlja sertifikat.
     *
     * @param sertifikat sertifikat, ne sme biti null
     * @throws java.lang.NullPointerException ako je sertifikat null
     */
    public void setSertifikat(Sertifikat sertifikat) {
        if (sertifikat == null) {
            throw new NullPointerException("Sertifikat ne sme biti null");
        }
        this.sertifikat = sertifikat;
    }

    /**
     * Vraca tekstualnu reprezentaciju zapisa.
     */
    @Override
    public String toString() {
        return "TrenerSertifikat{" +
                "idTrenerSertifikat=" + idTrenerSertifikat +
                ", datumIzdavanja=" + datumIzdavanja +
                ", trener=" + (trener != null ? trener.getUsername() : null) +
                ", sertifikat=" + (sertifikat != null ? sertifikat.getNaziv() : null) +
                '}';
    }

    /**
     * Dva zapisa su jednaka ako imaju iste vrednosti svih polja (id, datumIzdavanja,
     * trener, sertifikat).
     *
     * @param o objekat sa kojim se poredi
     * @return true ako je o isti objekat ili instanca TrenerSertifikat sa istim vrednostima polja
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
        TrenerSertifikat that = (TrenerSertifikat) o;
        return Objects.equals(idTrenerSertifikat, that.idTrenerSertifikat)
                && Objects.equals(datumIzdavanja, that.datumIzdavanja)
                && Objects.equals(trener, that.trener)
                && Objects.equals(sertifikat, that.sertifikat);
    }

    /**
     * Racuna hash kod na osnovu id-ja, datuma izdavanja, trenera i sertifikata.
     */
    @Override
    public int hashCode() {
        return Objects.hash(idTrenerSertifikat, datumIzdavanja, trener, sertifikat);
    }
}
