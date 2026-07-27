package rs.ac.bg.fon.evidencijatreninga.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/**
 * Trkac koji je clan kluba i ucestvuje u treninzima. Ima tacno jedan nivo
 * forme koji predstavlja trenutno stanje, i moze imati vise evaluacija koje
 * prate njegov napredak kroz vreme.
 *
 * @author matavs03
 */
@Entity
@Table(name = "trkac")
public class Trkac {

    /** Identifikator trkaca u bazi podataka. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTrkac;

    /** Ime trkaca. */
    private String ime;

    /** Prezime trkaca. */
    private String prezime;

    /** Email trkaca. */
    private String email;

    /** Nivo forme koji trkac trenutno ima. */
    @ManyToOne
    @JoinColumn(name = "id_nivo_forme")
    private NivoForme nivoForme;

    /** Evaluacije trkaca kroz vreme. */
    @OneToMany(mappedBy = "trkac", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<EvaluacijaTrkaca> evaluacije = new ArrayList<>();

    /**
     * Prazan konstruktor, potreban Hibernate-u da napravi instancu pre nego sto
     * ucita podatke iz baze.
     */
    public Trkac() {
    }

    /**
     * Pravi novog trkaca.
     *
     * @param ime       ime trkaca, ne sme biti null ni prazno
     * @param prezime   prezime trkaca, ne sme biti null ni prazno
     * @param email     email trkaca, ne sme biti null, prazan ni nevalidnog formata
     * @param nivoForme nivo forme trkaca, ne sme biti null
     * @throws java.lang.NullPointerException     ako je ime, prezime, email ili nivoForme null
     * @throws java.lang.IllegalArgumentException ako je ime, prezime ili email prazan, ili email nije validnog formata
     */
    public Trkac(String ime, String prezime, String email, NivoForme nivoForme) {
        setIme(ime);
        setPrezime(prezime);
        setEmail(email);
        setNivoForme(nivoForme);
    }

    /**
     * Dodaje evaluaciju trkacu i postavlja povratnu vezu evaluacije ka ovom trkacu.
     *
     * @param evaluacija evaluacija koja se dodaje, ne sme biti null
     * @throws java.lang.NullPointerException ako je evaluacija null
     */
    public void dodajEvaluaciju(EvaluacijaTrkaca evaluacija) {
        if (evaluacija == null) {
            throw new NullPointerException("Evaluacija ne sme biti null");
        }
        evaluacija.setTrkac(this);
        evaluacije.add(evaluacija);
    }

    /**
     * @return id trkaca, ili null ako jos nije sacuvan u bazi
     */
    public Long getIdTrkac() {
        return idTrkac;
    }

    /**
     * @param idTrkac novi identifikator trkaca
     */
    public void setIdTrkac(Long idTrkac) {
        this.idTrkac = idTrkac;
    }

    /**
     * @return ime trkaca
     */
    public String getIme() {
        return ime;
    }

    /**
     * Postavlja ime trkaca.
     *
     * @param ime ime, ne sme biti null ni prazno
     * @throws java.lang.NullPointerException     ako je ime null
     * @throws java.lang.IllegalArgumentException ako je ime prazan string
     */
    public void setIme(String ime) {
        if (ime == null) {
            throw new NullPointerException("Ime ne sme biti null");
        }
        if (ime.isBlank()) {
            throw new IllegalArgumentException("Ime ne sme biti prazno");
        }
        this.ime = ime;
    }

    /**
     * @return prezime trkaca
     */
    public String getPrezime() {
        return prezime;
    }

    /**
     * Postavlja prezime trkaca.
     *
     * @param prezime prezime, ne sme biti null ni prazno
     * @throws java.lang.NullPointerException     ako je prezime null
     * @throws java.lang.IllegalArgumentException ako je prezime prazan string
     */
    public void setPrezime(String prezime) {
        if (prezime == null) {
            throw new NullPointerException("Prezime ne sme biti null");
        }
        if (prezime.isBlank()) {
            throw new IllegalArgumentException("Prezime ne sme biti prazno");
        }
        this.prezime = prezime;
    }

    /**
     * @return email trkaca
     */
    public String getEmail() {
        return email;
    }

    /**
     * Postavlja email trkaca.
     *
     * @param email email, ne sme biti null, prazan ni nevalidnog formata (mora sadrzati "@")
     * @throws java.lang.NullPointerException     ako je email null
     * @throws java.lang.IllegalArgumentException ako je email prazan ili nema "@"
     */
    public void setEmail(String email) {
        if (email == null) {
            throw new NullPointerException("Email ne sme biti null");
        }
        if (email.isBlank()) {
            throw new IllegalArgumentException("Email ne sme biti prazan");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Email nije ispravnog formata");
        }
        this.email = email;
    }

    /**
     * @return nivo forme trkaca
     */
    public NivoForme getNivoForme() {
        return nivoForme;
    }

    /**
     * Postavlja nivo forme trkaca.
     *
     * @param nivoForme novi nivo forme, ne sme biti null
     * @throws java.lang.NullPointerException ako je nivoForme null
     */
    public void setNivoForme(NivoForme nivoForme) {
        if (nivoForme == null) {
            throw new NullPointerException("Nivo forme ne sme biti null");
        }
        this.nivoForme = nivoForme;
    }

    /**
     * @return lista evaluacija trkaca; inicijalizuje se zajedno sa trkacem na
     *         praznu listu, pa nikad nije null
     */
    public List<EvaluacijaTrkaca> getEvaluacije() {
        return evaluacije;
    }

    /**
     * Postavlja celu listu evaluacija (zamenjuje postojecu). Za dodavanje
     * pojedinacne evaluacije koristiti metodu dodajEvaluaciju.
     *
     * @param evaluacije nova lista, ne sme biti null
     * @throws java.lang.NullPointerException ako je lista null
     */
    public void setEvaluacije(List<EvaluacijaTrkaca> evaluacije) {
        if (evaluacije == null) {
            throw new NullPointerException("Lista evaluacija ne sme biti null");
        }
        this.evaluacije = evaluacije;
    }

    /**
     * Vraca tekstualnu reprezentaciju trkaca.
     */
    @Override
    public String toString() {
        return "Trkac{" +
                "idTrkac=" + idTrkac +
                ", ime='" + ime + '\'' +
                ", prezime='" + prezime + '\'' +
                ", email='" + email + '\'' +
                ", nivoForme=" + nivoForme +
                '}';
    }

    /**
     * Dva trkaca su jednaka ako imaju iste vrednosti svih polja (id, ime, prezime,
     * email, nivoForme). Lista evaluacija se ne poredi.
     *
     * @param o objekat sa kojim se poredi
     * @return true ako je o isti objekat ili instanca Trkac sa istim vrednostima polja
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
        Trkac trkac = (Trkac) o;
        return Objects.equals(idTrkac, trkac.idTrkac)
                && Objects.equals(ime, trkac.ime)
                && Objects.equals(prezime, trkac.prezime)
                && Objects.equals(email, trkac.email)
                && Objects.equals(nivoForme, trkac.nivoForme);
    }

    /**
     * Racuna hash kod na osnovu id-ja, imena, prezimena, email-a i nivoa forme.
     */
    @Override
    public int hashCode() {
        return Objects.hash(idTrkac, ime, prezime, email, nivoForme);
    }
}
