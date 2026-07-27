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
 * Evaluacija trkaca na odredjeni datum - prati napredak trkaca kroz vreme, za
 * razliku od NivoForme koji predstavlja samo trenutno stanje. Uvek pripada
 * tacno jednom trkacu i ne moze postojati bez njega.
 *
 * @author matavs03
 */
@Entity
@Table(name = "evaluacija_trkaca")
public class EvaluacijaTrkaca {

    /** Identifikator evaluacije u bazi podataka. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEvaluacija;

    /** Datum kad je evaluacija izvrsena, ne sme biti u buducnosti. */
    private LocalDate datumEvaluacije;

    /** Ocena trkaca, u opsegu od 1 do 5. */
    private int ocena;

    /** Opciono tekstualno obrazlozenje ocene. */
    private String komentar;

    /** Trkac na kog se evaluacija odnosi. */
    @ManyToOne
    @JoinColumn(name = "id_trkac")
    @JsonBackReference
    private Trkac trkac;

    /**
     * Prazan konstruktor, potreban Hibernate-u da napravi instancu pre nego sto
     * ucita podatke iz baze.
     */
    public EvaluacijaTrkaca() {
    }

    /**
     * Pravi novu evaluaciju trkaca. Veza ka trkacu se ne postavlja ovde, nego
     * kroz metodu dodajEvaluaciju u Trkac.
     *
     * @param datumEvaluacije datum evaluacije, ne sme biti null ni u buducnosti
     * @param ocena           ocena, mora biti u opsegu od 1 do 5
     * @param komentar        opciono tekstualno obrazlozenje ocene, moze biti null
     * @throws java.lang.NullPointerException     ako je datumEvaluacije null
     * @throws java.lang.IllegalArgumentException ako je datumEvaluacije u buducnosti ili ocena nije u opsegu od 1 do 5
     */
    public EvaluacijaTrkaca(LocalDate datumEvaluacije, int ocena, String komentar) {
        setDatumEvaluacije(datumEvaluacije);
        setOcena(ocena);
        setKomentar(komentar);
    }

    /**
     * @return id evaluacije, ili null ako jos nije sacuvana u bazi
     */
    public Long getIdEvaluacija() {
        return idEvaluacija;
    }

    /**
     * @param idEvaluacija novi identifikator evaluacije
     */
    public void setIdEvaluacija(Long idEvaluacija) {
        this.idEvaluacija = idEvaluacija;
    }

    /**
     * @return datum evaluacije
     */
    public LocalDate getDatumEvaluacije() {
        return datumEvaluacije;
    }

    /**
     * Postavlja datum evaluacije.
     *
     * @param datumEvaluacije datum, ne sme biti null ni u buducnosti
     * @throws java.lang.NullPointerException     ako je datumEvaluacije null
     * @throws java.lang.IllegalArgumentException ako je datumEvaluacije u buducnosti
     */
    public void setDatumEvaluacije(LocalDate datumEvaluacije) {
        if (datumEvaluacije == null) {
            throw new NullPointerException("Datum evaluacije ne sme biti null");
        }
        if (datumEvaluacije.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Datum evaluacije ne sme biti u budućnosti");
        }
        this.datumEvaluacije = datumEvaluacije;
    }

    /**
     * @return ocena trkaca
     */
    public int getOcena() {
        return ocena;
    }

    /**
     * Postavlja ocenu.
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
     * @return komentar uz evaluaciju, moze biti null
     */
    public String getKomentar() {
        return komentar;
    }

    /**
     * Postavlja komentar. Ovo je opciono polje, pa nema validacije.
     *
     * @param komentar novi komentar, moze biti null
     */
    public void setKomentar(String komentar) {
        this.komentar = komentar;
    }

    /**
     * @return trkac na kog se evaluacija odnosi
     */
    public Trkac getTrkac() {
        return trkac;
    }

    /**
     * Postavlja trkaca. Ovo poziva metoda dodajEvaluaciju u Trkac, ne poziva se rucno.
     *
     * @param trkac trkac, ne sme biti null
     * @throws java.lang.NullPointerException ako je trkac null
     */
    public void setTrkac(Trkac trkac) {
        if (trkac == null) {
            throw new NullPointerException("Trkač ne sme biti null");
        }
        this.trkac = trkac;
    }

    /**
     * Vraca tekstualnu reprezentaciju evaluacije.
     */
    @Override
    public String toString() {
        return "EvaluacijaTrkaca{" +
                "idEvaluacija=" + idEvaluacija +
                ", datumEvaluacije=" + datumEvaluacije +
                ", ocena=" + ocena +
                ", komentar='" + komentar + '\'' +
                ", trkac=" + (trkac != null ? trkac.getIdTrkac() : null) +
                '}';
    }

    /**
     * Dve evaluacije su jednake ako imaju iste vrednosti svih polja (id,
     * datumEvaluacije, ocena, komentar, trkac).
     *
     * @param o objekat sa kojim se poredi
     * @return true ako je o isti objekat ili instanca EvaluacijaTrkaca sa istim vrednostima polja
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
        EvaluacijaTrkaca that = (EvaluacijaTrkaca) o;
        return ocena == that.ocena
                && Objects.equals(idEvaluacija, that.idEvaluacija)
                && Objects.equals(datumEvaluacije, that.datumEvaluacije)
                && Objects.equals(komentar, that.komentar)
                && Objects.equals(trkac, that.trkac);
    }

    /**
     * Racuna hash kod na osnovu id-ja, datuma evaluacije, ocene, komentara i trkaca.
     */
    @Override
    public int hashCode() {
        return Objects.hash(idEvaluacija, datumEvaluacije, ocena, komentar, trkac);
    }
}
